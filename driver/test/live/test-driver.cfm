<!---
  UniJDBC patched-driver verification page  (works on ColdFusion 10+ and Lucee 5+)

  WRITES TO UNIVERSE: steps 2-6 run UPDATEs. Test account and table only (see README.md).

  Usage:  drop into a web root and browse to it. Defaults below can be
          overridden in the URL:  test-driver.cfm?dsn=f80&tbl=JDBCTEST&id=002
          Add &datecol=TEST_DATE (a DATE column in the same table) to run step 7.

  Steps 6-8 cover the later fixes: rows wider than 127 bytes and a full-table scan
  (the scan is also the isolation check: without ;pinisolation=0 in the datasource
  connection string it aborts with "Unable to continue. Aborting!" on CF10, and on
  Lucee once the connection has been through a cftransaction), DATE columns, and
  repeated pool reuse.

  How to read it: output is flushed BEFORE each test runs. The pre-patch bug
  hangs the request inside the engine's result-drain loop after any UPDATE,
  and neither cfquery timeout nor requesttimeout can interrupt it (the
  driver's setQueryTimeout() is a no-op). So: if this page freezes, the last
  visible "RUNNING..." line is the operation that hung -- that IS the failure
  report. If the page finishes, every step prints PASS/FAIL with timings.
--->
<cfsetting requesttimeout="60" enablecfoutputonly="false">
<cfparam name="url.dsn" default="f80">
<cfparam name="url.tbl" default="JDBCTEST">
<cfparam name="url.id"  default="002">
<cfparam name="url.datecol" default="">

<cfset dsn = url.dsn>
<cfset tbl = url.tbl>
<cfset rid = url.id>
<cfset datecol = url.datecol>

<!--- a table name cannot be a bind parameter, so it is whitelisted; the id is always bound --->
<cfif NOT reFindNoCase("^[A-Z0-9._-]+$", tbl) OR NOT reFindNoCase("^[A-Z0-9._-]+$", rid)>
    <cfoutput><p>tbl/id may only contain letters, digits, dot, dash, underscore.</p></cfoutput>
    <cfabort>
</cfif>
<cfif len(datecol) AND NOT reFindNoCase("^[A-Z0-9._]+$", datecol)>
    <cfoutput><p>datecol may only contain letters, digits, dot, underscore.</p></cfoutput>
    <cfabort>
</cfif>

<cfset failures = arrayNew(1)>
<cfset pageStart = getTickCount()>

<style>
  body { font-family: monospace; margin: 2em; }
  .ok   { color: green; }
  .bad  { color: red; font-weight: bold; }
  .run  { color: rgb(136 136 136); }
  h1    { font-size: 1.3em; }
</style>

<cfoutput>
<h1>UniJDBC patched-driver verification</h1>
<p>datasource=<b>#dsn#</b> &nbsp; table=<b>#tbl#</b> &nbsp; id=<b>#rid#</b> &nbsp; engine=<b>#server.coldfusion.productName# #server.coldfusion.productVersion#</b></p>
<hr>
</cfoutput>

<!--- [0] which jar/bundle is actually loaded (best-effort; on Lucee the OSGi
      bundle may not be visible to createObject's classloader -- that is
      normal and NOT a failure) --->
<cfoutput><p class="run">[0] Driver class location (informational) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset drvClass = createObject("java", "com.rs.u2.jdbc.UniJDBCDriver").getClass()>
    <cfset drvLoc = drvClass.getProtectionDomain().getCodeSource().getLocation().toString()>
    <cfoutput><p class="ok">[0] Driver resolved from: #htmlEditFormat(drvLoc)#</p></cfoutput>
    <cftry>
        <!--- CF gives a file: URL here, Lucee a plain Windows path --->
        <cfif left(drvLoc, 5) eq "file:">
            <cfset drvFile = createObject("java", "java.io.File").init(drvClass.getProtectionDomain().getCodeSource().getLocation().toURI())>
        <cfelse>
            <cfset drvFile = createObject("java", "java.io.File").init(drvLoc)>
        </cfif>
        <cfset drvJar = createObject("java", "java.util.jar.JarFile").init(drvFile)>
        <cfset drvVer = drvJar.getManifest().getMainAttributes().getValue("Bundle-Version")>
        <cfset drvJar.close()>
        <cfif isDefined("drvVer")>
            <cfoutput><p class="ok">[0] Jar Bundle-Version: #htmlEditFormat(drvVer)#</p></cfoutput>
        <cfelse>
            <cfoutput><p class="ok">[0] Jar has no Bundle-Version header (a stock or hand-built jar)</p></cfoutput>
        </cfif>
        <cfcatch type="any">
            <cfoutput><p class="ok">[0] Could not read the jar manifest: #htmlEditFormat(cfcatch.message)#</p></cfoutput>
        </cfcatch>
    </cftry>
    <cfcatch type="any">
        <cfoutput><p class="ok">[0] createObject cannot see the driver class (normal on Lucee: the
        OSGi bundle is only visible to the datasource itself; check the version on the admin's Bundles page):
        #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [1] SELECT baseline (reads always worked, this proves connectivity) --->
<cfoutput><p class="run">[1] SELECT baseline ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset t = getTickCount()>
    <cfquery name="q1" datasource="#dsn#">
        SELECT ID, TEXT FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfif q1.recordCount eq 1>
        <cfoutput><p class="ok">[1] PASS - read ID=#htmlEditFormat(q1.ID)#, TEXT=#htmlEditFormat(q1.TEXT)# in #getTickCount()-t# ms</p></cfoutput>
    <cfelse>
        <cfset arrayAppend(failures, "[1] expected 1 row, got #q1.recordCount# (check tbl/id args)")>
        <cfoutput><p class="bad">[1] FAIL - #q1.recordCount# rows returned</p></cfoutput>
    </cfif>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[1] SELECT errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[1] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [2] THE test: plain (unparameterized) UPDATE via cfquery, i.e. the Statement path, not
      PreparedStatement. Pre-patch this line hung the request forever (engine drain loop never saw
      getUpdateCount() == -1). The values are fixed literals plus the whitelisted id. --->
<cfoutput><p class="run">[2] Plain UPDATE - the decade-old hang happens HERE if the old driver is loaded ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset t = getTickCount()>
    <cfquery datasource="#dsn#">
        UPDATE #tbl# SET TEXT = 'cfm-plain' WHERE ID = '#rid#'
    </cfquery>
    <cfoutput><p class="ok">[2] PASS - UPDATE returned in #getTickCount()-t# ms</p></cfoutput>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[2] UPDATE errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[2] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [3] Parameterized UPDATE (cfqueryparam = PreparedStatement path) --->
<cfoutput><p class="run">[3] Parameterized UPDATE (PreparedStatement path) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset t = getTickCount()>
    <cfquery datasource="#dsn#">
        UPDATE #tbl# SET TEXT = <cfqueryparam cfsqltype="cf_sql_varchar" value="cfm-param">
        WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfoutput><p class="ok">[3] PASS - parameterized UPDATE returned in #getTickCount()-t# ms</p></cfoutput>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[3] parameterized UPDATE errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[3] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [4] cftransaction commit: exercises setAutoCommit(false) -> UPDATE -> commit --->
<cfoutput><p class="run">[4] UPDATE inside cftransaction (commit) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset marker = "cfm-tx-" & getTickCount()>
    <cfset t = getTickCount()>
    <cftransaction>
        <cfquery datasource="#dsn#">
            UPDATE #tbl# SET TEXT = <cfqueryparam cfsqltype="cf_sql_varchar" value="#marker#">
            WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
        </cfquery>
    </cftransaction>
    <cfquery name="q4" datasource="#dsn#">
        SELECT TEXT FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfif q4.TEXT eq marker>
        <cfoutput><p class="ok">[4] PASS - committed value read back (#htmlEditFormat(marker)#) in #getTickCount()-t# ms</p></cfoutput>
    <cfelse>
        <cfset arrayAppend(failures, "[4] commit not visible: expected #marker#, read #q4.TEXT#")>
        <cfoutput><p class="bad">[4] FAIL - read back '#htmlEditFormat(q4.TEXT)#', expected '#htmlEditFormat(marker)#'</p></cfoutput>
    </cfif>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[4] cftransaction commit errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[4] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [5] cftransaction rollback: the uncommitted write must vanish --->
<cfoutput><p class="run">[5] UPDATE inside cftransaction (rollback) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfquery name="q5before" datasource="#dsn#">
        SELECT TEXT FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfset beforeVal = q5before.TEXT>
    <cfset t = getTickCount()>
    <cftransaction>
        <cfquery datasource="#dsn#">
            UPDATE #tbl# SET TEXT = <cfqueryparam cfsqltype="cf_sql_varchar" value="cfm-rollback-me">
            WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
        </cfquery>
        <cftransaction action="rollback"/>
    </cftransaction>
    <cfquery name="q5after" datasource="#dsn#">
        SELECT TEXT FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfif q5after.TEXT eq beforeVal AND q5after.TEXT neq "cfm-rollback-me">
        <cfoutput><p class="ok">[5] PASS - rollback undone, value still '#htmlEditFormat(beforeVal)#' in #getTickCount()-t# ms</p></cfoutput>
    <cfelse>
        <cfset arrayAppend(failures, "[5] rollback failed: before='#beforeVal#' after='#q5after.TEXT#'")>
        <cfoutput><p class="bad">[5] FAIL - before='#htmlEditFormat(beforeVal)#' after='#htmlEditFormat(q5after.TEXT)#'</p></cfoutput>
    </cfif>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[5] cftransaction rollback errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[5] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [6] Wide row + full-table scan. A row over 127 bytes crashed the fetch in the first rebuilt
      jars ("Index 128 out of bounds"). The unfiltered scan is also what aborts at READ_COMMITTED
      (server error 1502) unless ;pinisolation=0 is in the datasource connection string. It runs
      after steps 4 and 5 on purpose: Lucee moves a connection to READ_COMMITTED when a
      cftransaction ends. --->
<cfoutput><p class="run">[6] Wide row + full-table scan ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset wide = repeatString("0123456789", 9)>
    <cfquery name="q6before" datasource="#dsn#">
        SELECT TEXT FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfset t = getTickCount()>
    <cfquery datasource="#dsn#">
        UPDATE #tbl# SET TEXT = <cfqueryparam cfsqltype="cf_sql_varchar" value="#wide#">
        WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfset scanError = "">
    <cftry>
        <cfquery name="q6count" datasource="#dsn#">
            SELECT COUNT(*) FROM #tbl#
        </cfquery>
        <cfset expectedRows = q6count[listFirst(q6count.columnList)][1]>
        <cfquery name="q6scan" datasource="#dsn#">
            SELECT ID, TEXT, TEXT AS TEXT2 FROM #tbl#
        </cfquery>
        <cfset wideOk = false>
        <cfloop query="q6scan">
            <cfif trim(q6scan.ID) eq rid AND q6scan.TEXT eq wide AND q6scan.TEXT2 eq wide>
                <cfset wideOk = true>
            </cfif>
        </cfloop>
        <cfcatch type="any">
            <cfset scanError = cfcatch.message>
        </cfcatch>
    </cftry>
    <!--- put the old value back whatever happened --->
    <cfquery datasource="#dsn#">
        UPDATE #tbl# SET TEXT = <cfqueryparam cfsqltype="cf_sql_varchar" value="#q6before.TEXT#">
        WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfif len(scanError)>
        <cfset arrayAppend(failures, "[6] scan errored: #scanError#")>
        <cfoutput><p class="bad">[6] FAIL - #htmlEditFormat(scanError)#
        <cfif scanError contains "Unable to continue"> (the connection is running at READ_COMMITTED: add
        ;pinisolation=0 to the datasource connection string. CF10 sets that level on every connection, Lucee on
        every connection that has been through a cftransaction, such as steps 4 and 5 above)</cfif></p></cfoutput>
    <cfelseif q6scan.recordCount neq expectedRows>
        <cfset arrayAppend(failures, "[6] scan returned #q6scan.recordCount# of #expectedRows# rows")>
        <cfoutput><p class="bad">[6] FAIL - scan returned #q6scan.recordCount# of #expectedRows# rows</p></cfoutput>
    <cfelseif NOT wideOk>
        <cfset arrayAppend(failures, "[6] 90-character value did not come back intact")>
        <cfoutput><p class="bad">[6] FAIL - the 90-character value did not come back intact</p></cfoutput>
    <cfelse>
        <cfoutput><p class="ok">[6] PASS - #q6scan.recordCount# of #expectedRows# rows, wide values intact, in #getTickCount()-t# ms</p></cfoutput>
    </cfif>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[6] wide-row test errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[6] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>
<cfflush>

<!--- [7] DATE column. Lucee reads DATE columns with getDate(int, Calendar), which the vendor never
      implemented ("Can not convert to : Date object"). Optional: needs &datecol=<column>. --->
<cfif len(datecol)>
    <cfoutput><p class="run">[7] DATE column #htmlEditFormat(datecol)# ... RUNNING</p></cfoutput>
    <cfflush>
    <cftry>
        <cfset t = getTickCount()>
        <cfquery name="q7" datasource="#dsn#">
            SELECT #datecol# FROM #tbl#
        </cfquery>
        <cfset dateSeen = "">
        <cfset dateBad = "">
        <cfloop query="q7">
            <cfset dv = q7[datecol][q7.currentRow]>
            <cfif len(dv)>
                <cfif isDate(dv)>
                    <cfif NOT len(dateSeen)><cfset dateSeen = dateFormat(dv, "yyyy-mm-dd")></cfif>
                <cfelse>
                    <cfset dateBad = dv>
                </cfif>
            </cfif>
        </cfloop>
        <cfif len(dateBad)>
            <cfset arrayAppend(failures, "[7] value is not a date: #dateBad#")>
            <cfoutput><p class="bad">[7] FAIL - '#htmlEditFormat(dateBad)#' did not come back as a date</p></cfoutput>
        <cfelseif NOT len(dateSeen)>
            <cfoutput><p class="ok">[7] No non-empty value in #htmlEditFormat(datecol)# - the query ran, nothing to compare</p></cfoutput>
        <cfelse>
            <cfoutput><p class="ok">[7] PASS - #q7.recordCount# rows read, first date #dateSeen#, in #getTickCount()-t# ms</p></cfoutput>
        </cfif>
        <cfcatch type="any">
            <cfset arrayAppend(failures, "[7] DATE column errored: #cfcatch.message#")>
            <cfoutput><p class="bad">[7] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
        </cfcatch>
    </cftry>
<cfelse>
    <cfoutput><p class="run">[7] DATE column - SKIPPED (add &amp;datecol=&lt;column&gt; to the URL to run it)</p></cfoutput>
</cfif>
<cfflush>

<!--- [8] pool health: repeated queries prove connections go back clean and are reused --->
<cfoutput><p class="run">[8] Post-test SELECT x 5 (connections returned to pool healthy) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset t = getTickCount()>
    <cfloop from="1" to="5" index="n">
        <cfquery name="q8" datasource="#dsn#">
            SELECT ID FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
        </cfquery>
    </cfloop>
    <cfoutput><p class="ok">[8] PASS - pool connection healthy, 5 queries in #getTickCount()-t# ms</p></cfoutput>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[8] post-test SELECT errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[8] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
    </cfcatch>
</cftry>

<cfoutput>
<hr>
<cfif arrayLen(failures) eq 0>
    <h2 class="ok">ALL TESTS PASSED in #getTickCount()-pageStart# ms - the driver fixes are live.</h2>
<cfelse>
    <h2 class="bad">#arrayLen(failures)# FAILURE(S):</h2>
    <ul>
    <cfloop from="1" to="#arrayLen(failures)#" index="i">
        <li class="bad">#htmlEditFormat(failures[i])#</li>
    </cfloop>
    </ul>
</cfif>
<p class="run">Reminder: if this page never finished rendering, the last "RUNNING" line above
is the operation that hung - that means the old driver is still being loaded.</p>
</cfoutput>
