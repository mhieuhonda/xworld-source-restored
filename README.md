# X World — Source Khôi Phục (Restored)

> Khôi phục từ bản build phát hành `XWorld.xapk` v3.2.042 (versionCode 143) — package `com.xworld.free.welfare.game.app.io`.
> Quy trình khôi phục đầy đủ: xem [docs/RECOVERY_REPORT.md](docs/RECOVERY_REPORT.md).

## Cấu trúc project (Android Studio)

```
XWorld-restored/
├── app/                          # Module ứng dụng chính
│   ├── build.gradle              # Config build sinh tự động từ manifest gốc
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml   # Manifest giải mã nguyên bản (apktool)
│       ├── java/                 # ~24.770 file .java (jadx, 8 dex)
│       │   ├── pro/xworld/...    # Code first-party (app + usagewindow)
│       │   ├── com/alphawallet/  # Web3 wallet tích hợp
│       │   └── (a/, b/, ... )    # Thư viện 3rd-party bị R8 obfuscate
│       ├── res/                  # Resources giải mã đầy đủ (layout, values, drawable...)
│       ├── assets/               # Assets nguyên bản (SudPlugin, models AI, fonts...)
│       └── jniLibs/armeabi-v7a/  # 14 native library (.so) tách từ split APK
├── contracts/                    # Solidity ENS contracts (nguồn .sol + ABI + bin)
├── docs/                         # Báo cáo khôi phục + danh sách thư viện
├── build.gradle / settings.gradle / gradle.properties
└── README.md
```

## Thông số build (trích từ APK gốc)

| Tham số | Giá trị |
|---|---|
| applicationId | `com.xworld.free.welfare.game.app.io` |
| versionName / versionCode | `3.2.042` / `143` |
| minSdk / targetSdk / compileSdk | 23 / 36 / 36 |
| ABI | `armeabi-v7a` (split APK) |
| Density split | `mdpi` |
| Số dex | 8 (multidex) |

## Cách dùng

1. Mở thư mục này bằng Android Studio → project Gradle sẽ được nhận diện (wrapper properties đi kèm).
2. Khai báo lại dependencies theo danh sách version chính xác trong [docs/LIBRARIES.md](docs/LIBRARIES.md) (108 thư viện đã trích từ META-INF).
3. Code first-party nằm tại `app/src/main/java/pro/xworld/` — các package 1-2 ký tự (`a/`, `b/`, `E/`...) là thư viện bên thứ ba sau R8 minify, giữ nguyên làm tài liệu tham chiếu.

## Lưu ý quan trọng

- **Tên biến cục bộ**: R8 đã minify — các biến không giữ được tên gốc trong code đã dịch; tên class/method public và logic là chính xác.
- **R.java**: các file `R*.java` trong `pro/xworld/app` do jadx sinh, khi build lại sẽ được AAPT tự tạo — không cần giữ.
- **Ký số**: keystore gốc không có trong APK — bản build lại phải ký key mới (package đã đổi key sẽ không update đè lên bản cũ).
- Quy trình khôi phục tái tạo được: xem [docs/RECOVERY_PIPELINE.md](docs/RECOVERY_PIPELINE.md).

## Module `host/` — bản APK test nội bộ (XWorld New v0.1)

Build được, tái dùng toàn bộ assets H5 gốc từ `app/src/main/assets` (giao diện giữ nguyên 100%).

**CI/CD**: mỗi lần phát hành release, workflow `.github/workflows/release-apk.yml` tự build APK, ký và đính kèm vào release.

### Công cụ cho nhân viên test (nhấn-giữ màn hình ~1 giây để mở panel)

**Build Helper** — 9 luồng tự động, không cần thao tác gì:

| Luồng | Nội dung |
|---|---|
| `daily_checkin` | Check-in hàng ngày |
| `daily_missions` | Tự nhận thưởng từng nhiệm vụ hằng ngày đã hoàn thành |
| `newbie_step` | Tự chạy hết chuỗi nhiệm vụ newbie (reclaim + next) |
| `newbie_missions` | Nhận thưởng newbie mission |
| `daily_duration` | Nhận thời gian online hằng ngày |
| `cpl_claim` | Claim nhiệm vụ offer CPL |
| `lucky_receive` | Nhận lucky drop đang chờ |
| `pet_vigor` | Hồi sinh lực pet |
| `pet_luckydrop` | Nhận lucky drop pet |

Nút **ONE-KEY** chạy liên tiếp toàn bộ 9 luồng. Yêu cầu đăng nhập trước (Build Helper dùng session đăng nhập hiện tại, header `User-Id`/`User-Secret-Key`, gọi API chính thức `product.3games.io`).

**Trợ lý CrashX** — tự đặt cược đầu vòng, tự rút trước ~5s so với điểm nổ ước lượng (tham số chỉnh được).

**Chống crash** — tự khôi phục WebView khi renderer (GPU) chết thay vì để app chết.
