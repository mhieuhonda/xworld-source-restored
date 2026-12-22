# Danh sách thư viện (trích xuất từ META-INF của APK gốc)

> 108 thư viện AndroidX + SDK bên thứ ba, version chính xác theo file `META-INF/*.version` của bản build v3.2.042.
> Khai báo lại các dependency này trong `app/build.gradle` khi tái build để thay thế code thư viện đã obfuscate.

## AndroidX

| Group:Artifact | Version |
|---|---|
| androidx.activity:activity / activity-ktx / activity-compose | 1.10.1 |
| androidx.annotation:annotation-experimental | 1.4.1 |
| androidx.appcompat:appcompat / appcompat-resources | 1.7.1 |
| androidx.arch.core:core-runtime | 2.2.0 |
| androidx.asynclayoutinflater:asynclayoutinflater | 1.0.0 |
| androidx.autofill:autofill | 1.0.0 |
| androidx.browser:browser | 1.7.0 |
| androidx.camera:camera-* (camera2, core, lifecycle, mlkit-vision, video, view, featurecombinationquery) | 1.5.1 |
| androidx.cardview:cardview | 1.0.0 |
| androidx.compose.animation / animation-core | 1.6.0 |
| androidx.compose.foundation / foundation-layout | 1.6.0 |
| androidx.compose.material3:material3 | 1.2.0-rc01 |
| androidx.compose.material:material-icons-core / material-ripple | 1.6.0 |
| androidx.compose.runtime:runtime / runtime-saveable | 1.7.0 |
| androidx.compose.ui:ui (geometry, graphics, text, unit, util) | 1.6.0 |
| androidx.coordinatorlayout:coordinatorlayout | 1.2.0 |
| androidx.core:core / core-ktx / core-splashscreen / core-viewtree | 1.16.0 / 1.16.0 / 1.0.1 / 1.0.0 |
| androidx.credentials:credentials / credentials-play-services-auth | 1.5.0 / 1.5.0 |
| androidx.databinding | (codegen, library) 8.13.0 |
| androidx.exifinterface | 1.3.7 |
| androidx.fragment | 1.8.8 |
| androidx.interpolator | 1.0.0 |
| androidx.legacy:legacy-support-core-utils / v4 | 1.0.0 |
| androidx.lifecycle:lifecycle-* (common, compiler, livedata, livedata-core, process, runtime, runtime-compose, service, viewmodel, viewmodel-savedstate) | 2.9.x |
| androidx.loader:loader | 1.0.0 |
| androidx.localbroadcastmanager | 1.1.0 |
| androidx.media | 1.0.0 |
| androidx.palette:palette | 1.0.0 |
| androidx.preference:preference / preference-ktx | 1.2.1 |
| androidx.print | 1.0.0 |
| androidx.recyclerview | 1.3.2 |
| androidx.room:room-* (common, compiler, ktx, runtime) | 2.7.2 |
| androidx.savedstate | 1.2.0 |
| androidx.security:security-crypto / security-crypto-ktx | 1.1.0 |
| androidx.slidingpanelayout / slidingpanelayout | 1.2.0 |
| androidx.startup:startup-runtime | 1.2.0 |
| androidx.sqlite:sqlite / sqlite-framework | 2.5.2 |
| androidx.swiperefreshlayout | 1.1.0 |
| androidx.tracing:tracing / tracing-ktx | 1.2.0 |
| androidx.transition | 1.5.0 |
| androidx.vectordrawable / vectordrawable-animated | 1.2.0 |
| androidx.versionedparcelable | 1.2.0 |
| androidx.viewpager2 / viewpager | 1.1.0 / 1.0.0 |
| androidx.window / window-java | 1.3.1 |
| androidx.work:work-* (runtime, runtime-ktx) | 2.10.x |

## Firebase / Google

| Thư viện | Version |
|---|---|
| firebase-auth / firebase-auth-interop / firebase-auth-ktx | 23.x |
| firebase-crashlytics (+ktx) | 19.x |
| firebase-messaging / messaging-ktx | 24.x |
| firebase-analytics / analytics-connector / analytics-impl | 22.x |
| firebase-common / common-ktx | 12.x |
| firebase-components | 18.x |
| firebase-installations / installations-interop | 17.x |
| firebase-sessions | 2.x |
| firebase-datatransport | 18.x |
| google play services: ads-identifier, adservices, auth, auth-api-phone, base, basement, measurement(-sdk), mlkit-vision-common / face-detection, tasks, stats | theo file .version |
| recaptcha | theo file .version |
| play-core | 1.10.3 |
| credentials-play-services-auth | 1.5.0 |

## SDK bên thứ ba

| SDK | Version (từ META-INF / strings) |
|---|---|
| Facebook SDK | 17.0.1 |
| AppsFlyer | 6.16.1 |
| VK SDK (com.vk:id / ok.io) | 2.x |
| SensorsData Analytics | 0.3.5 (meta-data `com.sensorsdata.analytics.android.version`) |
| Tapjoy | 13.x |
| Fyber | theo strings |
| Adjoe SDK | theo strings |
| AlphaWallet (com.alphawallet) | embed full source trong dex |
| web3j | theo `web3j-version.properties` |
| ijkplayer (Bilibili) | JNI + java wrapper |
| Google MLKit face-detection (bundled) | assets models_bundled |
| Glide | 4.x (CustomCachingGlideModule) |
| OkHttp / Okio | 4.x |
| Retrofit / Gson | theo code |
| ZXing barcode | 4.x (journeyapps) |
| Kotlin coroutines + stdlib | Kotlin 2.2.0 / coroutines 1.9+ |
| JNA (jnidispatch) | 5.x |
| AutoSize (me.jessyan) | 1.2.x |
| Mojito (net.mikaelzero) | image viewer |
| SudAI (SudPlugin assets + libsud.so) | v5 SDK |

> Ghi chú: các bản ghi hoàn chỉnh với chuỗi version gốc nguyên văn nằm trong file `library_versions_raw.txt` (kèm repo). Một số dòng hiện giá trị task-property (ví dụ `arch.core`) do build gốc ghi task name thay vì số version — khai báo theo version công bố tương ứng của bộ AndroidX đó.
