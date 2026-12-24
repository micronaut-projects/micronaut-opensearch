pluginManagement {
    repositories {
        maven {
            name = providers.gradleProperty("mavenCentralMirrorName").get()
            url = uri(providers.gradleProperty("mavenCentralMirrorUrl").get())
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("io.micronaut.build.shared.settings") version "8.4.0"
}

rootProject.name = "opensearch-parent"

include("opensearch")
include("opensearch-restclient")
include("opensearch-httpclient5")
include("opensearch-amazon")
include("opensearch-bom")
include("test-suite-httpclient5")
include("test-suite")
include("test-suite-groovy")
include("test-suite-kotlin")
include("test-suite-python")
include("test-suite-scala")
include("test-suite-typescript")
include("test-suite-opensearch-container")

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

configure<io.micronaut.build.MicronautBuildSettingsExtension> {
    useStandardizedProjectNames.set(true)
    importMicronautCatalog()
    importMicronautCatalog("micronaut-aws")
    importMicronautCatalog("micronaut-kotlin")
    importMicronautCatalog("micronaut-serde")
    importMicronautCatalog("micronaut-validation")
    // until Micronaut Core 5.4.0 is released
    requiresDevelopmentVersion("micronaut-core", "claude/typescript-spike-tsc-api")
}

dependencyResolutionManagement {
    repositories {
        maven {
            name = providers.gradleProperty("mavenCentralMirrorName").get()
            url = uri(providers.gradleProperty("mavenCentralMirrorUrl").get())
        }
        mavenCentral()
    }
}
