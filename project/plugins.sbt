ThisBuild / resolvers += Resolver.sonatypeRepo("snapshots")

addSbtPlugin("ch.epfl.scala"     % "sbt-missinglink"        % "0.3.2")
addSbtPlugin("ch.epfl.scala"     % "sbt-bloop"              % "1.5.11")
addCompilerPlugin("com.olegpy"  %% "better-monadic-for"     % "0.3.1")
addSbtPlugin("io.spray"          % "sbt-revolver"           % "0.9.1")
addSbtPlugin("org.jmotor.sbt"    % "sbt-dependency-updates" % "1.2.2")
addSbtPlugin("com.thesamet"      % "sbt-protoc"             % "1.0.6")
addSbtPlugin("se.marcuslonnberg" % "sbt-docker"             % "1.8.2")
addSbtPlugin("com.eed3si9n"      % "sbt-assembly"           % "1.0.0")
addSbtPlugin("org.scalameta"     % "sbt-scalafmt"           % "2.5.1")
addSbtPlugin("ch.epfl.scala"     % "sbt-scalafix"           % "0.11.1")

libraryDependencies ++= Seq(
  "com.thesamet.scalapb"          %% "compilerplugin"           % "0.11.13",
  "com.thesamet.scalapb.grpcweb"  %% "scalapb-grpcweb-code-gen" % "0.6.6",
  "com.thesamet.scalapb.zio-grpc" %% "zio-grpc-codegen"         % "0.5.3"
)

// For Scala.js:
addSbtPlugin("org.scala-js"       % "sbt-scalajs"              % "1.14.0")
addSbtPlugin("org.portable-scala" % "sbt-scalajs-crossproject" % "1.3.2")
addSbtPlugin("ch.epfl.scala"      % "sbt-scalajs-bundler"      % "0.21.1")
