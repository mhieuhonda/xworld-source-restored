# Native Libraries (14 .so — tách từ config.armeabi_v7a.apk)

| Library | Kích thước | Vai trò | JNI bindings |
|---|---|---|---|
| libsud.so | 15,3 MB | SudAI game plugin runtime | JNI_OnLoad động (RegisterNatives) |
| libface_detector_v2_jni.so | 5,4 MB | MLKit face detection v2 | `Java_com_google_android_gms_vision_face_FaceDetectorV2Jni_*` (6 symbols) |
| libijkffmpeg.so | 4,8 MB | FFmpeg (video decode/encode) | qua libijkplayer |
| libsqlcipher.so | 4,0 MB | SQLite mã hóa (DB at-rest encryption) | qua wrapper Java SQLCipher |
| libuniffi_yttrium.so | 3,8 MB | UniFFI Rust component | JNI_OnLoad |
| libijkplayer.so | 0,3 MB | ijkplayer video player (Bilibili) | JNI_OnLoad |
| libijksdl.so | 0,2 MB | SDL media layer cho ijkplayer | SDL_AMediaCodec* |
| libprotect.so | 0,7 MB | Anti-tamper / protection | JNI_OnLoad |
| libencrypt.so | 0,6 MB | Encryption helper first-party | `Java_com_xb_nativelib_encrypt_EncryptHelper_stringFromJNI` + JNI_OnLoad (đa số hàm RegisterNatives động) |
| libimage_processing_util_jni.so | 24 KB | CameraX image processing | `Java_androidx_camera_core_*` |
| libjnidispatch.so | 116 KB | JNA runtime | JNA standard |
| libpl_droidsonroids_gif.so | 47 KB | Animated GIF (android-gif-drawable) | `Java_pl_droidsonroids_gif_*` |
| libsurface_util_jni.so | 3,5 KB | Surface util | JNI_OnLoad |
| libdatastore_shared_counter.so | 4,4 KB | DataStore shared counter | `Java_androidx_datastore_core_NativeSharedCounter_*` |

## Lưu ý tái build

- **Critical — libencrypt.so / libprotect.so / libsud.so** dùng `RegisterNatives` động (JNI_OnLoad): tên hàm JNI không hiển thị trong bảng symbol — không thể khôi phục source C/C++ từ binary đã compile. Giữ nguyên `.so` trong `app/src/main/jniLibs/armeabi-v7a/` và khai báo System.loadLibrary tương ứng phía Java.
- Build gốc chỉ ship **armeabi-v7a** (32-bit). Nếu mở rộng sang arm64-v8a cần rebuild các native module từ source C/C++ gốc (đã mất kèm ransomware) hoặc acquire binary tương ứng từ vendor SDK.
- `libface_detector_v2_jni.so` là GMS Vision face-detection bundled — kèm model AI trong `assets/models_bundled/`.
- Các strings build cho biết toolchain: clang 18.0.1 (libencrypt), NDK r450784 clang 14.0.7 (datastore), GCC 4.9 (ijk*).
