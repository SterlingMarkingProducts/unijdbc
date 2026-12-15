<cfscript>
  // One PASS/FAIL line per check; Test-Extension.ps1 fails the run on any FAIL line.
  setting showdebugoutput=false;
  expected = "@VERSION@";
  extId = "269E0BEE-614F-40D4-8F2940613E5FFF01";
  out = [];
  function check(name, ok, detail = "") {
    arrayAppend(out, (ok ? "PASS " : "FAIL ") & name & (len(detail) ? " :: " & detail : ""));
  }

  exts = extensionList();
  q = queryExecute("select id, name, version from exts where id = :id or name = 'Universe'", { id: extId }, { dbtype: "query" });
  check("exactly one Universe extension installed", q.recordCount == 1, "found " & q.recordCount);
  if (q.recordCount) {
    check("extension version " & expected, q.version[1] == expected, q.name[1] & " " & q.version[1]);
  }

  try {
    drv = createObject("java", "com.rs.u2.jdbc.UniJDBCDriver", "com.rs.u2.jdbc", expected);
    cl = drv.getClass().getClassLoader();
    check("driver class loads from OSGi bundle com.rs.u2.jdbc " & expected, true, cl.toString());
    check("driver accepts jdbc:rs-u2 URLs", drv.acceptsURL("jdbc:rs-u2://h:1/A;dbmstype=UNIVERSE"));
    // Patched-only members: proves this is the Sterling build, not the stock Rocket jar
    check("patched class UniJDBCDateFormatter present", !isNull(cl.loadClass("com.rs.u2.jdbc.UniJDBCDateFormatter")));
    check("pinisolation patch present", !isNull(cl.loadClass("com.rs.u2.jdbc.UniJDBCConnectionCfg").getDeclaredField("pinIsolation")));
  } catch (any e) {
    check("driver class loads from OSGi bundle com.rs.u2.jdbc " & expected, false, e.message);
  }

  adminCfc = expandPath("{lucee-server}/context/admin/dbdriver/U2.cfc");
  check("admin datasource form U2.cfc deployed", fileExists(adminCfc), adminCfc);
  if (fileExists(adminCfc)) {
    cfcText = fileRead(adminCfc);
    for (f in ["clientencoding", "maxfetchbuff", "maxfetchcols", "pinisolation"]) {
      check("U2.cfc has the " & f & " field", reFindNoCase('name="' & f & '"', cfcText) && findNoCase(f & "={" & f & "}", cfcText));
    }
  }

  try {
    queryExecute("SELECT 1 FROM DUAL", {}, { datasource: "u2test" });
    check("datasource resolves driver", false, "unexpectedly connected to 127.0.0.1:31499");
  } catch (any e) {
    msg = e.message & " " & (structKeyExists(e, "detail") ? e.detail : "");
    // A connection failure raised by the U2 driver is the expected result.
    // Class/bundle resolution failures mean Lucee never reached the driver.
    resolved = !reFindNoCase("class.{0,40}not.{0,10}found|bundle|could not load|no suitable driver", msg);
    check("datasource resolves driver (expect U2 connect failure)", resolved, left(trim(msg), 300));
  }

  writeOutput(arrayToList(out, chr(10)));
</cfscript>
