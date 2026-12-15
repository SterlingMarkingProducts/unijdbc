<cfcomponent extends="types.Driver" implements="types.IDatasource">
	<cfset this.dsn="jdbc:rs-u2://{host}:{port}/{database};dbmstype=UNIVERSE;user={username};password={password};clientencoding={clientencoding};maxfetchbuff={maxfetchbuff};maxfetchcols={maxfetchcols};pinisolation={pinisolation}">
	<cfset this.className="com.rs.u2.jdbc.UniJDBCDriver">

	<cfset this.type.port=this.TYPE_FREE>
	<cfset this.value.host="localhost">
	<cfset this.value.port=31438>
	<!--- clientencoding: the driver's UniJDBCConnectionCfg reads this URL property
	      and passes it to setClientEncoding(); an empty value (";clientencoding=")
	      is parsed and then ignored by the driver, so the placeholder is safe to
	      leave in the dsn template even when the field is blank.
	      maxfetchbuff / maxfetchcols: the UCI fetch limits, sent to the server when
	      the connection opens. A result row longer than maxfetchbuff bytes fails with
	      "UniVerse/SQL: Row length exceeds buffer size" (UCI error 930122). The
	      defaults below are the driver's own (8192 bytes, 400 column values). The
	      stock driver threw NumberFormatException on a blank value; HAWSER's
	      UniJDBCConnectionCfg now keeps the default instead, but the fields stay
	      required so the URL always states the limits.
	      pinisolation: holds the session at one isolation level and makes the driver
	      ignore setTransactionIsolation(). Lucee needs it: when a cftransaction ends it
	      resets the connection to READ_COMMITTED (it reads the driver's level 0 as
	      "unknown"), and full-table scans on that pooled connection then abort with
	      "Unable to continue. Aborting!" (server error 1502). A blank value is ignored
	      by the driver, which leaves the level to the engine. --->
	<cfset fields=array(
		field(displayName="Client Encoding",
			name="clientencoding",
			defaultValue="",
			required=false,
			description="Java charset used to decode/encode column data, e.g. Cp1252 or UTF-8. Leave empty to use the JVM default encoding."),
		field(displayName="Max Fetch Buffer",
			name="maxfetchbuff",
			defaultValue="8192",
			required=true,
			description="Bytes the server may put in one fetch buffer (UCI MAXFETCHBUFF). A result row longer than this fails with ""Row length exceeds buffer size"". Driver default 8192; raise it (e.g. 32000) for long records."),
		field(displayName="Max Fetch Columns",
			name="maxfetchcols",
			defaultValue="400",
			required=true,
			description="Column values the server may put in one fetch buffer (UCI MAXFETCHCOLS). Each value of a multivalued column counts. Driver default 400; raise it (e.g. 1000) for very wide results."),
		field(displayName="Pin Isolation",
			name="pinisolation",
			defaultValue="0",
			required=false,
			description="Holds every connection at this JDBC isolation level: 0 (none, UniVerse's own default), 1, 2, 4 or 8. Keep 0 unless you need read locks: without a pin, Lucee switches a connection to READ_COMMITTED after its first cftransaction and full-table SELECTs then fail with ""Unable to continue. Aborting!"". While pinned, cftransaction isolation attributes are ignored. Leave empty to let Lucee choose.")
	)>
	
	<cffunction name="getName" returntype="string" output="no"
		hint="returns display name of the driver">
		<cfreturn "Universe">
	</cffunction>
	
	<cffunction name="getDescription" returntype="string" output="no"
		hint="returns description for the driver">
		<cfreturn "JDBC Driver for the U2 Universe Database.">
	</cffunction>
	
	<cffunction name="getFields" returntype="array" output="no"
		hint="returns array of fields">
		<cfreturn fields>
	</cffunction>
	
	<cffunction name="getUsername" returntype="string" output="no"
		hint="return Username">
		<cfreturn data.username>
	</cffunction>
	
	<cffunction name="getPassword" returntype="string" output="no"
		hint="return Password">
		<cfreturn data.password>
	</cffunction>
	
	
</cfcomponent>