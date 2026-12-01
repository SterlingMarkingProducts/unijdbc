component {
  this.name = "hawserExtensionTest";

  // Same shape as a production datasource: class + bundleName + bundleVersion pinned.
  // 127.0.0.1 on an unused port: proves Lucee resolves the driver bundle end to end
  // without contacting any UniVerse server.
  this.datasources["u2test"] = {
    class: "com.rs.u2.jdbc.UniJDBCDriver",
    bundleName: "com.rs.u2.jdbc",
    bundleVersion: "@VERSION@",
    connectionString: "jdbc:rs-u2://127.0.0.1:31499/NOSUCH;dbmstype=UNIVERSE;clientencoding=Cp1252;pinisolation=0",
    username: "nobody",
    password: "nothing"
  };
}
