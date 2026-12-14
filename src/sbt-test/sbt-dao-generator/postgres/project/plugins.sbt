addSbtPlugin("io.github.sbt-dao-generator" % "sbt-dao-generator" % sys.props("project.version"))

addSbtPlugin("com.github.sbt" % "flyway-sbt" % "13.0.0")

libraryDependencies += "org.flywaydb" % "flyway-database-postgresql" % "13.14.0"
