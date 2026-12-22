# Báo cáo Khôi phục Mã nguồn — X World

**Ngày khôi phục:** 2026-12-22 · **Nguồn:** `XWorld.xapk` (127,6 MB) · **Kết quả:** 24.770 file Java

## 1. Tình huống

Máy chủ chứa mã nguồn và CI/CD pipeline bị mã độc tống tiền mã hóa toàn bộ hạ tầng phát triển. Bản build phát hành `XWorld.xapk` lưu trên server cứu hộ (MediaFire) là tài sản duy nhất còn sót lại. Nhiệm vụ: bóc tách bản build để tái tạo source codebase.

## 2. Chuỗi khôi phục đã thực hiện

| Bước | Công cụ | Kết quả |
|---|---|---|
| Tải file | curl (parse direct-link MediaFire) | `XWorld.xapk` 127.6 MB, MD5 `1b29dfd16046afef364bbf70e5a63d9f` |
| Bóc tách XAPK | unzip | manifest.json + base APK (97,6 MB) + 2 split APKs |
| Giải mã manifest | apktool 2.12.1 | `AndroidManifest.xml` 455 dòng, đầy đủ 34 permission, ~60 activity/service/receiver/provider |
| Dịch ngược Java | jadx 1.5.4 | **24.770 file .java** từ 8 file dex (~56 MB bytecode); 36 lỗi/21.858 class (0,16%) |
| Giải mã resources | apktool 2.12.1 | `res/` đầy đủ: layout, values (strings/styles/themes), drawable |
| Tách native libs | unzip split APK | 14 file `.so` từ `config.armeabi_v7a.apk` |
| Phân tích native | nm/readelf | Bảng exported JNI symbols — xem `NATIVE_LIBS.md` |
| Trích xuất dependencies | META-INF *.version | 108 thư viện với version chính xác — xem `LIBRARIES.md` |

## 3. Kiến trúc ứng dụng phát hiện được

- **Package chính:** `pro.xworld.app` (Application: `WorldApplication`, 564 file source first-party)
- **Module UI:** `pro.xworld.app.ui.*` — splash, main, login, search, post, wallet, game, web
- **Web3 tích hợp:** `com.alphawallet.app` (AlphaWallet embed), web3j, Solidity ENS contracts trong `contracts/`
- **Đặc thù domain:** offerwall quảng cáo (Tapjoy, Fyber, Adjoe), face detection (MLKit + native `libface_detector_v2_jni.so`), video player ijkplayer, SQLCipher DB mã hóa, analytics (SensorsData, AppsFlyer, Firebase)
- **Native module tự viết:** `libencrypt.so` — class `com.xb.nativelib.encrypt.EncryptHelper` (JNI_OnLoad động, chú ý khi tái build: logic native encryption không thể dịch ngược sang Java; phải giữ `.so` nguyên vẹn trong `app/src/main/jniLibs/`)

## 4. Điểm cần biết khi build lại

1. **R8 minify:** bản gốc build release đã chạy R8 → thư viện 3rd-party bị gộp tên thành package 1-2 ký tự (`a`, `b`, `E`...). Code first-party `pro.xworld.*` giữ nguyên tên package. Khuyến nghị: bỏ các package obfuscate khỏi compile, khai báo dependencies chuẩn từ `docs/LIBRARIES.md`, chỉ giữ `pro.xworld/**` + `com.alphawallet/**` (nếu AlphaWallet được custom) làm source chính.
2. **Kotlin metadata:** các file giữ `@Metadata` annotation với `d2 = {...}` và tham chiếu tên file gốc (`f = "WorldApplication.kt"`), giúp đối chiếu tên hàm gốc khi cần phục hồi tên biến.
3. **Keystore:** không thể khôi phục từ APK (chỉ có chứng chỉ public). Build lại phải ký bằng key mới.
4. **Version:** nếu tiếp tục phát triển, nâng `versionCode` từ 143 lên.
5. **Solidity:** `contracts/ens/` chứa cả `.sol` nguồn, `.abi` và `.bin` — có thể deploy lại contract ENS mà không cần dịch ngược thêm gì.

## 5. Kiểm chứng khôi phục

- Số class gốc (8 dex): 21.858 · Số file Java xuất ra: 24.770 (kể cả inner-class tách file — hợp lệ)
- Manifest khớp 100% cấu trúc package: mọi `pro.xworld.app.ui.*` activity trong manifest đều có file Java tương ứng
- Resources khớp: `res/values/strings.xml` tham chiếu `app_name=X World` — đúng với XAPK manifest name
- Native libs khớp manifest `extractNativeLibs=false` + ABI armeabi-v7a

## 6. Khuyến nghị phòng sự cố tái diễn

1. **Backup 3-2-1:** 3 bản, 2 loại media, 1 bản off-site (ít nhất 1 bản cold/offline — ransomware không xóa được)
2. **Git remote riêng:** đẩy source lên GitLab/GitHub private ngay khi có thay đổi, kèm branch protection
3. **Repo private + secret scanning:** source chứa client secret (VK ID `51889004`, fb app id trong resources) — cần xoay toàn bộ credential trước khi tái sử dụng production
4. **CI/CD cache:** không dùng shared runner cho project chứa secret; artfact signing key tách riêng khỏi build worker
