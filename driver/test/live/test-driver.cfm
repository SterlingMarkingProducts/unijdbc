<!---
  UniJDBC patched-driver verification page  (works on ColdFusion 10+ and Lucee 5+)

  WRITES TO UNIVERSE: steps 2-5 run UPDATEs. Test account and table only (see README.md).

  Usage:  drop into a web root and browse to it. Defaults below can be
          overridden in the URL:  test-driver.cfm?dsn=f80&tbl=JDBCTEST&id=002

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

<cfset dsn = url.dsn>
<cfset tbl = url.tbl>
<cfset rid = url.id>

<!--- a table name cannot be a bind parameter, so it is whitelisted; the id is always bound --->
<cfif NOT reFindNoCase("^[A-Z0-9._-]+$", tbl) OR NOT reFindNoCase("^[A-Z0-9._-]+$", rid)>
    <cfoutput><p>tbl/id may only contain letters, digits, dot, dash, underscore.</p></cfoutput>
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
    <cfcatch type="any">
        <cfoutput><p class="ok">[0] createObject cannot see the driver class (normal on Lucee: the
        OSGi bundle is only visible to the datasource itself): #htmlEditFormat(cfcatch.message)#</p></cfoutput>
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

<!--- [6] pool health: one more query proves the connection went back clean --->
<cfoutput><p class="run">[6] Post-test SELECT (connection returned to pool healthy) ... RUNNING</p></cfoutput>
<cfflush>
<cftry>
    <cfset t = getTickCount()>
    <cfquery name="q6" datasource="#dsn#">
        SELECT ID FROM #tbl# WHERE ID = <cfqueryparam cfsqltype="cf_sql_varchar" value="#rid#">
    </cfquery>
    <cfoutput><p class="ok">[6] PASS - pool connection healthy, #getTickCount()-t# ms</p></cfoutput>
    <cfcatch type="any">
        <cfset arrayAppend(failures, "[6] post-test SELECT errored: #cfcatch.message#")>
        <cfoutput><p class="bad">[6] FAIL - #htmlEditFormat(cfcatch.message)#</p></cfoutput>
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
