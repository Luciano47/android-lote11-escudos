plugins { id("com.android.application") }
android {
    namespace = "com.luciano.escudos11"
    compileSdk = 34
    defaultConfig { applicationId = "com.luciano.escudos11"; minSdk = 24; targetSdk = 34; versionCode = 1; versionName = "1.0" }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
