plugins {
    scala
}

val scalaVersion = libs.versions.scala.get()

dependencies {
    // The compiler plugin does the work of the annotation processor. It is published once per full Scala version.
    scalaCompilerPlugins("io.micronaut.scala:micronaut-inject-scala_$scalaVersion:${libs.versions.micronaut.scala.get()}")

    testImplementation(libs.scala3.library)
    testImplementation(libs.awaitility)

    testImplementation(mn.micronaut.http.client)
    testImplementation(mn.micronaut.http.server.netty)
    testImplementation(mn.micronaut.jackson.databind)
    testImplementation(mn.micronaut.management)

    testImplementation(mnTest.micronaut.test.junit5)

    testImplementation(platform(mnTest.boms.junit))
    testImplementation(projects.micronautOpensearchRestclient)
    // The AwsSdk2TransportOptionsBeanCreatedEventListener snippet of the guide
    testImplementation(projects.micronautOpensearchAmazon)
    testImplementation(projects.testSuiteOpensearchContainer)

    testRuntimeOnly(libs.micronaut.runtime.scala)
    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(mnTest.junit.platform.launcher)
}

tasks.withType<ScalaCompile>().configureEach {
    // Without this Gradle asks for Java 8 bytecode, which Scala 3.9 rejects
    scalaCompileOptions.additionalParameters.add("-release:25")
    scalaCompileOptions.forkOptions.jvmArgs!!.add("--add-modules=java.compiler")
}

tasks.test {
    useJUnitPlatform()
}
