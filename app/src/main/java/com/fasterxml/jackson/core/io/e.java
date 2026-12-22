package com.fasterxml.jackson.core.io;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f17918a = b.copyHexChars();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17919b = b.copyHexBytes();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f17920c = new e();

    public static int d(int i10, int i11) {
        if (i11 >= 56320 && i11 <= 57343) {
            return ((i10 - com.fasterxml.jackson.core.base.a.SURR1_FIRST) << 10) + 65536 + (i11 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    public static void e(int i10) {
        throw new IllegalArgumentException(k.illegalSurrogateDesc(i10));
    }

    public static int f(int i10) {
        return Math.min(Math.max(24, i10 + 6 + (i10 >> 1)), 32000);
    }

    public static int g(int i10) {
        return Math.min(Math.max(16, i10 + Math.min((i10 >> 3) + 6, 1000)), 32000);
    }

    public static e getInstance() {
        return f17920c;
    }

    public final int a(int i10, int i11, com.fasterxml.jackson.core.util.c cVar, int i12) {
        cVar.setCurrentSegmentLength(i12);
        cVar.append(92);
        if (i11 < 0) {
            cVar.append(117);
            if (i10 > 255) {
                byte[] bArr = f17919b;
                cVar.append(bArr[i10 >> 12]);
                cVar.append(bArr[(i10 >> 8) & 15]);
                i10 &= 255;
            } else {
                cVar.append(48);
                cVar.append(48);
            }
            byte[] bArr2 = f17919b;
            cVar.append(bArr2[i10 >> 4]);
            cVar.append(bArr2[i10 & 15]);
        } else {
            cVar.append((byte) i11);
        }
        return cVar.getCurrentSegmentLength();
    }

    public final int b(int i10, char[] cArr) {
        cArr[1] = (char) i10;
        return 2;
    }

    public final int c(int i10, char[] cArr) {
        cArr[1] = kotlinx.serialization.json.internal.b.UNICODE_ESC;
        char[] cArr2 = f17918a;
        cArr[4] = cArr2[i10 >> 4];
        cArr[5] = cArr2[i10 & 15];
        return 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] encodeAsUTF8(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.e.encodeAsUTF8(java.lang.String):byte[]");
    }

    public final char[] h() {
        return new char[]{'\\', 0, '0', '0', 0, 0};
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        r9 = r7 + 1;
        r7 = r13.charAt(r7);
        r10 = r2[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r10 >= 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r7 = c(r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r7 = b(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        r10 = r8 + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r10 <= r1.length) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        r10 = r1.length - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r10 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r5 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r5 = com.fasterxml.jackson.core.util.i.fromInitial(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r1 = r5.finishCurrentSegment();
        r7 = r7 - r10;
        java.lang.System.arraycopy(r6, r10, r1, 0, r7);
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r7);
        r8 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r6 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r6 = h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] quoteAsString(java.lang.String r13) {
        /*
            r12 = this;
            int r0 = r13.length()
            int r1 = g(r0)
            char[] r1 = new char[r1]
            int[] r2 = com.fasterxml.jackson.core.io.b.get7BitOutputEscapes()
            int r3 = r2.length
            r4 = 0
            r5 = 0
            r7 = r4
            r8 = r7
            r6 = r5
        L14:
            if (r7 >= r0) goto L75
        L16:
            char r9 = r13.charAt(r7)
            if (r9 >= r3) goto L5b
            r10 = r2[r9]
            if (r10 == 0) goto L5b
            if (r6 != 0) goto L26
            char[] r6 = r12.h()
        L26:
            int r9 = r7 + 1
            char r7 = r13.charAt(r7)
            r10 = r2[r7]
            if (r10 >= 0) goto L35
            int r7 = r12.c(r7, r6)
            goto L39
        L35:
            int r7 = r12.b(r10, r6)
        L39:
            int r10 = r8 + r7
            int r11 = r1.length
            if (r10 <= r11) goto L55
            int r10 = r1.length
            int r10 = r10 - r8
            if (r10 <= 0) goto L45
            java.lang.System.arraycopy(r6, r4, r1, r8, r10)
        L45:
            if (r5 != 0) goto L4b
            com.fasterxml.jackson.core.util.i r5 = com.fasterxml.jackson.core.util.i.fromInitial(r1)
        L4b:
            char[] r1 = r5.finishCurrentSegment()
            int r7 = r7 - r10
            java.lang.System.arraycopy(r6, r10, r1, r4, r7)
            r8 = r7
            goto L59
        L55:
            java.lang.System.arraycopy(r6, r4, r1, r8, r7)
            r8 = r10
        L59:
            r7 = r9
            goto L14
        L5b:
            int r10 = r1.length
            if (r8 < r10) goto L69
            if (r5 != 0) goto L64
            com.fasterxml.jackson.core.util.i r5 = com.fasterxml.jackson.core.util.i.fromInitial(r1)
        L64:
            char[] r1 = r5.finishCurrentSegment()
            r8 = r4
        L69:
            int r10 = r8 + 1
            r1[r8] = r9
            int r7 = r7 + 1
            if (r7 < r0) goto L73
            r8 = r10
            goto L75
        L73:
            r8 = r10
            goto L16
        L75:
            if (r5 != 0) goto L7c
            char[] r13 = java.util.Arrays.copyOfRange(r1, r4, r8)
            return r13
        L7c:
            r5.setCurrentLength(r8)
            char[] r13 = r5.contentsAsArray()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.e.quoteAsString(java.lang.String):char[]");
    }

    public byte[] quoteAsUTF8(String str) {
        int i10;
        int i11;
        int i12;
        int length = str.length();
        byte[] bArrFinishCurrentSegment = new byte[f(length)];
        com.fasterxml.jackson.core.util.c cVarFromInitial = null;
        int i13 = 0;
        int iA = 0;
        loop0: while (true) {
            if (i13 >= length) {
                break;
            }
            int[] iArr = b.get7BitOutputEscapes();
            while (true) {
                char cCharAt = str.charAt(i13);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (iA >= bArrFinishCurrentSegment.length) {
                    if (cVarFromInitial == null) {
                        cVarFromInitial = com.fasterxml.jackson.core.util.c.fromInitial(bArrFinishCurrentSegment, iA);
                    }
                    bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                    iA = 0;
                }
                int i14 = iA + 1;
                bArrFinishCurrentSegment[iA] = (byte) cCharAt;
                i13++;
                if (i13 >= length) {
                    iA = i14;
                    break loop0;
                }
                iA = i14;
            }
            if (cVarFromInitial == null) {
                cVarFromInitial = com.fasterxml.jackson.core.util.c.fromInitial(bArrFinishCurrentSegment, iA);
            }
            if (iA >= bArrFinishCurrentSegment.length) {
                bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                iA = 0;
            }
            int i15 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 <= 127) {
                iA = a(cCharAt2, iArr[cCharAt2], cVarFromInitial, iA);
                bArrFinishCurrentSegment = cVarFromInitial.getCurrentSegment();
            } else {
                if (cCharAt2 <= 2047) {
                    i12 = iA + 1;
                    bArrFinishCurrentSegment[iA] = (byte) ((cCharAt2 >> 6) | 192);
                    i11 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i16 = iA + 1;
                        bArrFinishCurrentSegment[iA] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i16 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                            i16 = 0;
                        }
                        bArrFinishCurrentSegment[i16] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i10 = i16 + 1;
                        i11 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            e(cCharAt2);
                        }
                        if (i15 >= length) {
                            e(cCharAt2);
                        }
                        int i17 = i13 + 2;
                        int iD = d(cCharAt2, str.charAt(i15));
                        if (iD > 1114111) {
                            e(iD);
                        }
                        int i18 = iA + 1;
                        bArrFinishCurrentSegment[iA] = (byte) ((iD >> 18) | 240);
                        if (i18 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                            i18 = 0;
                        }
                        int i19 = i18 + 1;
                        bArrFinishCurrentSegment[i18] = (byte) (((iD >> 12) & 63) | 128);
                        if (i19 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                            i19 = 0;
                        }
                        int i20 = i19 + 1;
                        bArrFinishCurrentSegment[i19] = (byte) (((iD >> 6) & 63) | 128);
                        i11 = (iD & 63) | 128;
                        i10 = i20;
                        i15 = i17;
                    }
                    i12 = i10;
                }
                if (i12 >= bArrFinishCurrentSegment.length) {
                    bArrFinishCurrentSegment = cVarFromInitial.finishCurrentSegment();
                    i12 = 0;
                }
                bArrFinishCurrentSegment[i12] = (byte) i11;
                iA = i12 + 1;
            }
            i13 = i15;
        }
        return cVarFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, iA) : cVarFromInitial.completeAndCoalesce(iA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r6 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r6 = h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        r9 = r7 + 1;
        r7 = r13.charAt(r7);
        r10 = r2[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r10 >= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r7 = c(r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r7 = b(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        r10 = r8 + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r10 <= r1.length) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        r10 = r1.length - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r10 <= 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r4 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        r4 = com.fasterxml.jackson.core.util.i.fromInitial(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        r1 = r4.finishCurrentSegment();
        r7 = r7 - r10;
        java.lang.System.arraycopy(r6, r10, r1, 0, r7);
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r7);
        r8 = r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] quoteAsString(java.lang.CharSequence r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof java.lang.String
            if (r0 == 0) goto Lb
            java.lang.String r13 = (java.lang.String) r13
            char[] r13 = r12.quoteAsString(r13)
            return r13
        Lb:
            int r0 = r13.length()
            int r1 = g(r0)
            char[] r1 = new char[r1]
            int[] r2 = com.fasterxml.jackson.core.io.b.get7BitOutputEscapes()
            int r3 = r2.length
            r4 = 0
            r5 = 0
            r6 = r4
            r7 = r5
            r8 = r7
        L1f:
            if (r7 >= r0) goto L80
        L21:
            char r9 = r13.charAt(r7)
            if (r9 >= r3) goto L66
            r10 = r2[r9]
            if (r10 == 0) goto L66
            if (r6 != 0) goto L31
            char[] r6 = r12.h()
        L31:
            int r9 = r7 + 1
            char r7 = r13.charAt(r7)
            r10 = r2[r7]
            if (r10 >= 0) goto L40
            int r7 = r12.c(r7, r6)
            goto L44
        L40:
            int r7 = r12.b(r10, r6)
        L44:
            int r10 = r8 + r7
            int r11 = r1.length
            if (r10 <= r11) goto L60
            int r10 = r1.length
            int r10 = r10 - r8
            if (r10 <= 0) goto L50
            java.lang.System.arraycopy(r6, r5, r1, r8, r10)
        L50:
            if (r4 != 0) goto L56
            com.fasterxml.jackson.core.util.i r4 = com.fasterxml.jackson.core.util.i.fromInitial(r1)
        L56:
            char[] r1 = r4.finishCurrentSegment()
            int r7 = r7 - r10
            java.lang.System.arraycopy(r6, r10, r1, r5, r7)
            r8 = r7
            goto L64
        L60:
            java.lang.System.arraycopy(r6, r5, r1, r8, r7)
            r8 = r10
        L64:
            r7 = r9
            goto L1f
        L66:
            int r10 = r1.length
            if (r8 < r10) goto L74
            if (r4 != 0) goto L6f
            com.fasterxml.jackson.core.util.i r4 = com.fasterxml.jackson.core.util.i.fromInitial(r1)
        L6f:
            char[] r1 = r4.finishCurrentSegment()
            r8 = r5
        L74:
            int r10 = r8 + 1
            r1[r8] = r9
            int r7 = r7 + 1
            if (r7 < r0) goto L7e
            r8 = r10
            goto L80
        L7e:
            r8 = r10
            goto L21
        L80:
            if (r4 != 0) goto L87
            char[] r13 = java.util.Arrays.copyOfRange(r1, r5, r8)
            return r13
        L87:
            r4.setCurrentLength(r8)
            char[] r13 = r4.contentsAsArray()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.e.quoteAsString(java.lang.CharSequence):char[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] encodeAsUTF8(java.lang.CharSequence r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.e.encodeAsUTF8(java.lang.CharSequence):byte[]");
    }

    public void quoteAsString(CharSequence charSequence, StringBuilder sb2) {
        int iB;
        int[] iArr = b.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        char[] cArrH = null;
        int i10 = 0;
        while (i10 < length2) {
            do {
                char cCharAt = charSequence.charAt(i10);
                if (cCharAt < length && iArr[cCharAt] != 0) {
                    if (cArrH == null) {
                        cArrH = h();
                    }
                    int i11 = i10 + 1;
                    char cCharAt2 = charSequence.charAt(i10);
                    int i12 = iArr[cCharAt2];
                    if (i12 < 0) {
                        iB = c(cCharAt2, cArrH);
                    } else {
                        iB = b(i12, cArrH);
                    }
                    sb2.append(cArrH, 0, iB);
                    i10 = i11;
                } else {
                    sb2.append(cCharAt);
                    i10++;
                }
            } while (i10 < length2);
            return;
        }
    }
}
