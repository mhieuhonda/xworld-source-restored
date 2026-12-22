# Pipeline Khôi phục (tái lập được)

Chuỗi lệnh chính xác đã chạy để khôi phục source từ XAPK — dùng lại khi cần khôi phục các build khác.

## Bước 1 — Tải & bóc tách

```bash
curl -sL -A "Mozilla/5.0" "https://www.mediafire.com/file/dqw1ccumgd3wef6/XWorld.xapk/file" -o page.html
grep -o 'https://download[^"]*' page.html | head -1   # direct-link
curl -L -A "Mozilla/5.0" "<direct-link>" -o XWorld.xapk
unzip XWorld.xapk -d xapk_extracted/                    # manifest.json + base.apk + config splits
```

## Bước 2 — Toolchain

```bash
curl -sL -o jadx.zip "https://github.com/skylot/jadx/releases/download/v1.5.4/jadx-1.5.4.zip"
unzip jadx.zip -d jadx-tool && chmod +x jadx-tool/bin/jadx
curl -sL -o apktool.jar "https://github.com/iBotPeaches/Apktool/releases/download/v2.12.1/apktool_2.12.1.jar"
```

## Bước 3 — Dịch ngược (chạy song song)

```bash
# Java source (8 dex → 24.770 file .java)
JAVA_OPTS="-Xmx2500m" jadx-tool/bin/jadx -j 2 --no-res \
  --output-dir jadx_out xapk_extracted/com.xworld.free.welfare.game.app.io.apk

# Resources + manifest
java -jar apktool.jar d -f -o apktool_out xapk_extracted/com.xworld.free.welfare.game.app.io.apk

# Native libs từ split APK
unzip -j config.armeabi_v7a.apk "lib/armeabi-v7a/*" -d native_libs/
```

## Bước 4 — Tái cấu trúc source tree

Script: `scripts/restructure_source.sh` — ghép `jadx_out/sources` → `app/src/main/java`, `apktool_out/{res,assets,AndroidManifest.xml}` → `app/src/main/`, native → `app/src/main/jniLibs/armeabi-v7a/`, solidity → `contracts/`.

## Bước 5 — Trích dependencies

Script: `scripts/extract_library_versions.sh` — đọc mọi `META-INF/*.version` trong APK → 108 thư viện version chính xác.

## Bước 6 — Phân tích native

Script: `scripts/analyze_native.sh` — `nm -D` xuất JNI symbols; kết quả `NATIVE_LIBS.md`.

## Điểm cần lưu ý khi lặp lại với build khác

- **jadx exit code 3** nghĩa là "xong但有 lỗi" (finished with errors) — vẫn xuất đủ source; kiểm tra số lỗi trong log.
- Chạy jadx song song apktool tiết kiệm ~40% thời gian.
- `-j 2` với RAM 4GB là an toàn; tăng lên nếu máy mạnh hơn.
- XAPK có `config.<abi>.apk` chứa native libs — đừng quên tách riêng.
- Solidity contracts (`.sol` + `.abi` + `.bin`) nằm nguyên trong `assets/solidity/` của base APK.
