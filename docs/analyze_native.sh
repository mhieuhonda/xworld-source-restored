#!/bin/bash
# Phân tích native libraries: exported symbols + build info
OUT=/home/z/my-project/work/native_analysis.txt
> "$OUT"
for so in /home/z/my-project/work/native_libs/*.so; do
  name=$(basename "$so")
  {
    echo "===== $name ====="
    echo "--- exported JNI symbols (Java_*) ---"
    nm -D --defined-only "$so" 2>/dev/null | grep -E 'Java_|JNI_OnLoad' | head -20
    echo "--- build comment ---"
    readelf -p .comment "$so" 2>/dev/null | grep -v '^$' | head -4
    echo ""
  } >> "$OUT"
done
echo "Done. Analysis in $OUT"
head -60 "$OUT"
