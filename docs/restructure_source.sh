#!/bin/bash
# Tái cấu trúc source code Android Studio chuẩn từ kết quả dịch ngược
# Cấu trúc: XWorld-restored/
#   app/ (module chính) - java source từ jadx + resources từ apktool
#   gradle config, manifest, native libs, solidity contracts

set -e
WORK=/home/z/my-project/work
SRC=$WORK/jadx_out/sources
RES=$WORK/apktool_out
OUT=$WORK/XWorld-restored

rm -rf "$OUT"
mkdir -p "$OUT/app/src/main"

# 1. Java source (từ jadx)
cp -r "$SRC" "$OUT/app/src/main/java"

# 2. Resources (từ apktool: res/, assets/, AndroidManifest)
cp -r "$RES/res" "$OUT/app/src/main/res"
cp -r "$RES/assets" "$OUT/app/src/main/assets"
cp "$RES/AndroidManifest.xml" "$OUT/app/src/main/AndroidManifest.xml"

# 3. Native libraries (từ split APK armeabi_v7a)
mkdir -p "$OUT/app/src/main/jniLibs/armeabi-v7a"
cp -r "$WORK/native_libs/"*.so "$OUT/app/src/main/jniLibs/armeabi-v7a/"

# 4. Solidity contracts (web3 sources có sẵn trong APK)
mkdir -p "$OUT/contracts"
cp -r "$RES/solidity"/* "$OUT/contracts/" 2>/dev/null || true

# 5. apktool.yml + unknown (metadata build)
cp "$RES/apktool.yml" "$OUT/" 2>/dev/null || true
[ -d "$RES/unknown" ] && cp -r "$RES/unknown" "$OUT/app/src/main/unknown" 2>/dev/null || true

echo "=== DONE ==="
du -sh "$OUT"
find "$OUT" -maxdepth 4 -type d | head -30
