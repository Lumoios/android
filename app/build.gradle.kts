plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android { namespace="ru.meslumo.app"; compileSdk=35
 defaultConfig { applicationId="ru.meslumo.app"; minSdk=26; targetSdk=35; versionCode=2; versionName="2.0.0"; buildConfigField("String","SERVER_URL","\"https://mes-lumo.ru\"") }
 buildFeatures { compose=true; buildConfig=true }
 composeOptions { kotlinCompilerExtensionVersion="1.5.14" }
 compileOptions { sourceCompatibility=JavaVersion.VERSION_17; targetCompatibility=JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget="17" }
}
dependencies { implementation(platform("androidx.compose:compose-bom:2024.06.00")); implementation("androidx.activity:activity-compose:1.9.0"); implementation("androidx.compose.material3:material3"); implementation("androidx.compose.foundation:foundation"); implementation("com.squareup.okhttp3:okhttp:4.12.0"); implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1") }
dependencies { implementation("io.noties.markwon:core:4.6.2"); implementation("io.noties.markwon:ext-tables:4.6.2"); implementation("io.noties.markwon:ext-strikethrough:4.6.2"); implementation("io.noties.markwon:ext-latex:4.6.2") }
