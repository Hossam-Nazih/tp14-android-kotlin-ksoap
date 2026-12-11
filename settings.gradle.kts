pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositories {
        google(); mavenCentral()
        maven("https://oss.sonatype.org/content/repositories/ksoap2-android-releases/")
    }
}
rootProject.name = "SoapClientKsoap"
include(":app")
