plugins {
    id("com.android.application")
}

android {
    namespace = "ma.tp14.soapclient"
    compileSdk = 35
    defaultConfig {
        applicationId = "ma.tp14.soapclient"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    packaging { resources { pickFirsts += setOf("**/publicsuffixes.gz", "META-INF/**") } }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.google.code.ksoap2-android:ksoap2-android-assembly:3.6.4:jar-with-dependencies") { isTransitive = false }
}
