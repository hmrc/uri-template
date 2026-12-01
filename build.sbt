import sbt.Keys.*
import sbt.*
import scoverage.ScoverageKeys.coverageEnabled

val libName = "uri-template"

val scala3 = "3.3.7"
val scala2_13 = "2.13.18"

ThisBuild / scalaVersion       := scala3
ThisBuild / crossScalaVersions := Seq(scala2_13, scala3)

lazy val uriTemplating = (project in file("."))
  .settings(
    name := libName,
    majorVersion := 1,
    libraryDependencies ++= Seq(
      "org.scalatest"          %% "scalatest"                % "3.2.20" % Test,
      "com.vladsch.flexmark"   %  "flexmark-all"             % "0.64.8" % Test,
      "org.scala-lang.modules" %% "scala-parser-combinators" % "2.5.0"
    ),
    scalacOptions := Seq("-release:8", "-encoding", "UTF-8")
  )
coverageExcludedPackages := "<empty>;uk.gov.hmrc.BuildInfo;uritemplate.*"

