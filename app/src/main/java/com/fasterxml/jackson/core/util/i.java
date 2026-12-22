package com.fasterxml.jackson.core.util;

import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f18006l = new char[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public char[] f18008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f18011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char[] f18014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f18016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public char[] f18017k;

    public i(a aVar) {
        this.f18007a = aVar;
    }

    public static i fromInitial(char[] cArr) {
        return new i(null, cArr);
    }

    public final char[] a(int i10) {
        a aVar = this.f18007a;
        return aVar != null ? aVar.allocCharBuffer(2, i10) : new char[Math.max(i10, 500)];
    }

    public void append(char c10) {
        if (this.f18009c >= 0) {
            f(16);
        }
        this.f18016j = null;
        this.f18017k = null;
        char[] cArr = this.f18014h;
        if (this.f18015i >= cArr.length) {
            d(1);
            cArr = this.f18014h;
        }
        int i10 = this.f18015i;
        this.f18015i = i10 + 1;
        cArr[i10] = c10;
    }

    public final char[] b(int i10) {
        return new char[i10];
    }

    public final void c() {
        this.f18012f = false;
        this.f18011e.clear();
        this.f18013g = 0;
        this.f18015i = 0;
    }

    public char[] contentsAsArray() {
        char[] cArr = this.f18017k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrE = e();
        this.f18017k = cArrE;
        return cArrE;
    }

    public BigDecimal contentsAsDecimal() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f18017k;
        if (cArr3 != null) {
            return com.fasterxml.jackson.core.io.g.parseBigDecimal(cArr3);
        }
        int i10 = this.f18009c;
        return (i10 < 0 || (cArr2 = this.f18008b) == null) ? (this.f18013g != 0 || (cArr = this.f18014h) == null) ? com.fasterxml.jackson.core.io.g.parseBigDecimal(contentsAsArray()) : com.fasterxml.jackson.core.io.g.parseBigDecimal(cArr, 0, this.f18015i) : com.fasterxml.jackson.core.io.g.parseBigDecimal(cArr2, i10, this.f18010d);
    }

    public double contentsAsDouble() throws NumberFormatException {
        return com.fasterxml.jackson.core.io.g.parseDouble(contentsAsString());
    }

    public int contentsAsInt(boolean z10) {
        char[] cArr;
        int i10 = this.f18009c;
        return (i10 < 0 || (cArr = this.f18008b) == null) ? z10 ? -com.fasterxml.jackson.core.io.g.parseInt(this.f18014h, 1, this.f18015i - 1) : com.fasterxml.jackson.core.io.g.parseInt(this.f18014h, 0, this.f18015i) : z10 ? -com.fasterxml.jackson.core.io.g.parseInt(cArr, i10 + 1, this.f18010d - 1) : com.fasterxml.jackson.core.io.g.parseInt(cArr, i10, this.f18010d);
    }

    public long contentsAsLong(boolean z10) {
        char[] cArr;
        int i10 = this.f18009c;
        return (i10 < 0 || (cArr = this.f18008b) == null) ? z10 ? -com.fasterxml.jackson.core.io.g.parseLong(this.f18014h, 1, this.f18015i - 1) : com.fasterxml.jackson.core.io.g.parseLong(this.f18014h, 0, this.f18015i) : z10 ? -com.fasterxml.jackson.core.io.g.parseLong(cArr, i10 + 1, this.f18010d - 1) : com.fasterxml.jackson.core.io.g.parseLong(cArr, i10, this.f18010d);
    }

    public String contentsAsString() {
        if (this.f18016j == null) {
            char[] cArr = this.f18017k;
            if (cArr != null) {
                this.f18016j = new String(cArr);
            } else {
                int i10 = this.f18009c;
                if (i10 >= 0) {
                    int i11 = this.f18010d;
                    if (i11 < 1) {
                        this.f18016j = "";
                        return "";
                    }
                    this.f18016j = new String(this.f18008b, i10, i11);
                } else {
                    int i12 = this.f18013g;
                    int i13 = this.f18015i;
                    if (i12 == 0) {
                        this.f18016j = i13 != 0 ? new String(this.f18014h, 0, i13) : "";
                    } else {
                        StringBuilder sb2 = new StringBuilder(i12 + i13);
                        ArrayList arrayList = this.f18011e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                char[] cArr2 = (char[]) this.f18011e.get(i14);
                                sb2.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb2.append(this.f18014h, 0, this.f18015i);
                        this.f18016j = sb2.toString();
                    }
                }
            }
        }
        return this.f18016j;
    }

    public int contentsToWriter(Writer writer) throws IOException {
        int i10;
        char[] cArr = this.f18017k;
        if (cArr != null) {
            writer.write(cArr);
            return this.f18017k.length;
        }
        String str = this.f18016j;
        if (str != null) {
            writer.write(str);
            return this.f18016j.length();
        }
        int i11 = this.f18009c;
        if (i11 >= 0) {
            int i12 = this.f18010d;
            if (i12 > 0) {
                writer.write(this.f18008b, i11, i12);
            }
            return i12;
        }
        ArrayList arrayList = this.f18011e;
        if (arrayList != null) {
            int size = arrayList.size();
            i10 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                char[] cArr2 = (char[]) this.f18011e.get(i13);
                int length = cArr2.length;
                writer.write(cArr2, 0, length);
                i10 += length;
            }
        } else {
            i10 = 0;
        }
        int i14 = this.f18015i;
        if (i14 <= 0) {
            return i10;
        }
        writer.write(this.f18014h, 0, i14);
        return i10 + i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[PHI: r0
      0x0026: PHI (r0v8 int) = (r0v6 int), (r0v7 int) binds: [B:6:0x0024, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r3) {
        /*
            r2 = this;
            java.util.ArrayList r3 = r2.f18011e
            if (r3 != 0) goto Lb
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f18011e = r3
        Lb:
            char[] r3 = r2.f18014h
            r0 = 1
            r2.f18012f = r0
            java.util.ArrayList r0 = r2.f18011e
            r0.add(r3)
            int r0 = r2.f18013g
            int r1 = r3.length
            int r0 = r0 + r1
            r2.f18013g = r0
            r0 = 0
            r2.f18015i = r0
            int r3 = r3.length
            int r0 = r3 >> 1
            int r3 = r3 + r0
            r0 = 500(0x1f4, float:7.0E-43)
            if (r3 >= r0) goto L28
        L26:
            r3 = r0
            goto L2d
        L28:
            r0 = 65536(0x10000, float:9.1835E-41)
            if (r3 <= r0) goto L2d
            goto L26
        L2d:
            char[] r3 = r2.b(r3)
            r2.f18014h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.util.i.d(int):void");
    }

    public final char[] e() {
        int i10;
        String str = this.f18016j;
        if (str != null) {
            return str.toCharArray();
        }
        int i11 = this.f18009c;
        if (i11 >= 0) {
            int i12 = this.f18010d;
            return i12 < 1 ? f18006l : i11 == 0 ? Arrays.copyOf(this.f18008b, i12) : Arrays.copyOfRange(this.f18008b, i11, i12 + i11);
        }
        int size = size();
        if (size < 1) {
            return f18006l;
        }
        char[] cArrB = b(size);
        ArrayList arrayList = this.f18011e;
        if (arrayList != null) {
            int size2 = arrayList.size();
            i10 = 0;
            for (int i13 = 0; i13 < size2; i13++) {
                char[] cArr = (char[]) this.f18011e.get(i13);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrB, i10, length);
                i10 += length;
            }
        } else {
            i10 = 0;
        }
        System.arraycopy(this.f18014h, 0, cArrB, i10, this.f18015i);
        return cArrB;
    }

    public char[] emptyAndGetCurrentSegment() {
        this.f18009c = -1;
        this.f18015i = 0;
        this.f18010d = 0;
        this.f18008b = null;
        this.f18016j = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        }
        char[] cArr = this.f18014h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrA = a(0);
        this.f18014h = cArrA;
        return cArrA;
    }

    public void ensureNotShared() {
        if (this.f18009c >= 0) {
            f(16);
        }
    }

    public char[] expandCurrentSegment() {
        char[] cArr = this.f18014h;
        int length = cArr.length;
        int i10 = (length >> 1) + length;
        if (i10 > 65536) {
            i10 = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
        this.f18014h = cArrCopyOf;
        return cArrCopyOf;
    }

    public final void f(int i10) {
        int i11 = this.f18010d;
        this.f18010d = 0;
        char[] cArr = this.f18008b;
        this.f18008b = null;
        int i12 = this.f18009c;
        this.f18009c = -1;
        int i13 = i10 + i11;
        char[] cArr2 = this.f18014h;
        if (cArr2 == null || i13 > cArr2.length) {
            this.f18014h = a(i13);
        }
        if (i11 > 0) {
            System.arraycopy(cArr, i12, this.f18014h, 0, i11);
        }
        this.f18013g = 0;
        this.f18015i = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[PHI: r1
      0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] finishCurrentSegment() {
        /*
            r2 = this;
            java.util.ArrayList r0 = r2.f18011e
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f18011e = r0
        Lb:
            r0 = 1
            r2.f18012f = r0
            java.util.ArrayList r0 = r2.f18011e
            char[] r1 = r2.f18014h
            r0.add(r1)
            char[] r0 = r2.f18014h
            int r0 = r0.length
            int r1 = r2.f18013g
            int r1 = r1 + r0
            r2.f18013g = r1
            r1 = 0
            r2.f18015i = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L29
        L27:
            r0 = r1
            goto L2e
        L29:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 <= r1) goto L2e
            goto L27
        L2e:
            char[] r0 = r2.b(r0)
            r2.f18014h = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.util.i.finishCurrentSegment():char[]");
    }

    public char[] getBufferWithoutReset() {
        return this.f18014h;
    }

    public char[] getCurrentSegment() {
        if (this.f18009c >= 0) {
            f(1);
        } else {
            char[] cArr = this.f18014h;
            if (cArr == null) {
                this.f18014h = a(0);
            } else if (this.f18015i >= cArr.length) {
                d(1);
            }
        }
        return this.f18014h;
    }

    public int getCurrentSegmentSize() {
        return this.f18015i;
    }

    public char[] getTextBuffer() {
        if (this.f18009c >= 0) {
            return this.f18008b;
        }
        char[] cArr = this.f18017k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f18016j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f18017k = charArray;
            return charArray;
        }
        if (this.f18012f) {
            return contentsAsArray();
        }
        char[] cArr2 = this.f18014h;
        return cArr2 == null ? f18006l : cArr2;
    }

    public int getTextOffset() {
        int i10 = this.f18009c;
        if (i10 >= 0) {
            return i10;
        }
        return 0;
    }

    public boolean hasTextAsCharacters() {
        return this.f18009c >= 0 || this.f18017k != null || this.f18016j == null;
    }

    public void releaseBuffers() {
        char[] cArr;
        this.f18009c = -1;
        this.f18015i = 0;
        this.f18010d = 0;
        this.f18008b = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        }
        a aVar = this.f18007a;
        if (aVar == null || (cArr = this.f18014h) == null) {
            return;
        }
        this.f18014h = null;
        aVar.releaseCharBuffer(2, cArr);
    }

    public void resetWith(char c10) {
        this.f18009c = -1;
        this.f18010d = 0;
        this.f18016j = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        } else if (this.f18014h == null) {
            this.f18014h = a(1);
        }
        this.f18014h[0] = c10;
        this.f18013g = 1;
        this.f18015i = 1;
    }

    public void resetWithCopy(char[] cArr, int i10, int i11) {
        this.f18008b = null;
        this.f18009c = -1;
        this.f18010d = 0;
        this.f18016j = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        } else if (this.f18014h == null) {
            this.f18014h = a(i11);
        }
        this.f18013g = 0;
        this.f18015i = 0;
        append(cArr, i10, i11);
    }

    public void resetWithEmpty() {
        this.f18009c = -1;
        this.f18015i = 0;
        this.f18010d = 0;
        this.f18008b = null;
        this.f18016j = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        }
    }

    public void resetWithShared(char[] cArr, int i10, int i11) {
        this.f18016j = null;
        this.f18017k = null;
        this.f18008b = cArr;
        this.f18009c = i10;
        this.f18010d = i11;
        if (this.f18012f) {
            c();
        }
    }

    public void resetWithString(String str) {
        this.f18008b = null;
        this.f18009c = -1;
        this.f18010d = 0;
        this.f18016j = str;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        }
        this.f18015i = 0;
    }

    public String setCurrentAndReturn(int i10) {
        this.f18015i = i10;
        if (this.f18013g > 0) {
            return contentsAsString();
        }
        String str = i10 == 0 ? "" : new String(this.f18014h, 0, i10);
        this.f18016j = str;
        return str;
    }

    public void setCurrentLength(int i10) {
        this.f18015i = i10;
    }

    public int size() {
        if (this.f18009c >= 0) {
            return this.f18010d;
        }
        char[] cArr = this.f18017k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f18016j;
        return str != null ? str.length() : this.f18013g + this.f18015i;
    }

    public String toString() {
        return contentsAsString();
    }

    public i(a aVar, char[] cArr) {
        this.f18007a = aVar;
        this.f18014h = cArr;
        this.f18015i = cArr.length;
        this.f18009c = -1;
    }

    public char[] expandCurrentSegment(int i10) {
        char[] cArr = this.f18014h;
        if (cArr.length >= i10) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
        this.f18014h = cArrCopyOf;
        return cArrCopyOf;
    }

    public void append(char[] cArr, int i10, int i11) {
        if (this.f18009c >= 0) {
            f(i11);
        }
        this.f18016j = null;
        this.f18017k = null;
        char[] cArr2 = this.f18014h;
        int length = cArr2.length;
        int i12 = this.f18015i;
        int i13 = length - i12;
        if (i13 >= i11) {
            System.arraycopy(cArr, i10, cArr2, i12, i11);
            this.f18015i += i11;
            return;
        }
        if (i13 > 0) {
            System.arraycopy(cArr, i10, cArr2, i12, i13);
            i10 += i13;
            i11 -= i13;
        }
        do {
            d(i11);
            int iMin = Math.min(this.f18014h.length, i11);
            System.arraycopy(cArr, i10, this.f18014h, 0, iMin);
            this.f18015i += iMin;
            i10 += iMin;
            i11 -= iMin;
        } while (i11 > 0);
    }

    public void resetWithCopy(String str, int i10, int i11) {
        this.f18008b = null;
        this.f18009c = -1;
        this.f18010d = 0;
        this.f18016j = null;
        this.f18017k = null;
        if (this.f18012f) {
            c();
        } else if (this.f18014h == null) {
            this.f18014h = a(i11);
        }
        this.f18013g = 0;
        this.f18015i = 0;
        append(str, i10, i11);
    }

    public void append(String str, int i10, int i11) {
        if (this.f18009c >= 0) {
            f(i11);
        }
        this.f18016j = null;
        this.f18017k = null;
        char[] cArr = this.f18014h;
        int length = cArr.length;
        int i12 = this.f18015i;
        int i13 = length - i12;
        if (i13 >= i11) {
            str.getChars(i10, i10 + i11, cArr, i12);
            this.f18015i += i11;
            return;
        }
        if (i13 > 0) {
            int i14 = i10 + i13;
            str.getChars(i10, i14, cArr, i12);
            i11 -= i13;
            i10 = i14;
        }
        while (true) {
            d(i11);
            int iMin = Math.min(this.f18014h.length, i11);
            int i15 = i10 + iMin;
            str.getChars(i10, i15, this.f18014h, 0);
            this.f18015i += iMin;
            i11 -= iMin;
            if (i11 <= 0) {
                return;
            } else {
                i10 = i15;
            }
        }
    }
}
