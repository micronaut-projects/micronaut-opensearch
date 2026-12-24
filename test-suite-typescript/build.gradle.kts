plugins {
    `java-library`
    id("io.micronaut.build.internal.opensearch-base")
    id("io.micronaut.build.internal.typescript")
}

// The examples of the guide, in TypeScript.
dependencies {
    // The Java test helper (the @ContextConfigurer supplying the OpenSearch container properties) is processed by javac
    testAnnotationProcessor(platform(mn.micronaut.core.bom))
    testAnnotationProcessor(mn.micronaut.inject.java)

    testImplementation(platform(mn.micronaut.core.bom))
    testImplementation(platform(mnTest.micronaut.test.bom))
    testImplementation("io.micronaut:micronaut-context-typescript")

    testImplementation(projects.micronautOpensearchRestclient)
    // The AwsSdk2TransportOptionsBeanCreatedEventListener snippet of the guide
    testImplementation(projects.micronautOpensearchAmazon)
    testImplementation(mn.micronaut.jackson.databind)
    testImplementation(mn.micronaut.management)
    testImplementation(mn.micronaut.http.client)
    testImplementation(mn.micronaut.http.server.netty)
    testImplementation(mnTest.micronaut.test.junit5)

    testImplementation(projects.testSuiteOpensearchContainer)

    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(mnTest.junit.jupiter.engine)
    testRuntimeOnly(mnTest.junit.platform.launcher)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
