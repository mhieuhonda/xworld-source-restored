#!/bin/bash
# Trích xuất danh sách thư viện + version chính xác từ META-INF/*.version trong APK
# (đây là cách đáng tin cậy nhất để tái tạo dependency list)
APK=/home/z/my-project/work/xapk_extracted/com.xworld.free.welfare.game.app.io.apk
OUT=/home/z/my-project/work/library_versions.txt

> "$OUT"
mkdir -p /tmp/metainf && rm -rf /tmp/metainf/* 2>/dev/null

# Liệt kê mọi file .version + .properties trong META-INF
unzip -o -q -j "$APK" 'META-INF/*' -d /tmp/metainf 2>/dev/null

for f in /tmp/metainf/*.version /tmp/metainf/*.properties; do
  [ -f "$f" ] || continue
  name=$(basename "$f")
  ver=$(cat "$f" | tr -d '[:space:]')
  echo "$name = $ver" >> "$OUT"
done

sort "$OUT" -o "$OUT"
echo "Extracted $(wc -l < "$OUT") libraries"
echo "=== Sample (first 30) ==="
head -30 "$OUT"
