plugins { id("com.android.application") }

android {
    namespace = "com.example.callyourmother"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.example.callyourmother"
        minSdk = 24   // Android 7.0
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}
