package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f23249a = new String[512];

    public String a(char[] cArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 = (i12 * 31) + cArr[i13];
        }
        int i14 = ((i12 >>> 20) ^ (i12 >>> 12)) ^ i12;
        int length = (i14 ^ ((i14 >>> 7) ^ (i14 >>> 4))) & (r2.length - 1);
        String str = this.f23249a[length];
        if (str != null && str.length() == i11) {
            for (int i15 = 0; i15 < i11; i15++) {
                if (cArr[i10 + i15] == str.charAt(i15)) {
                }
            }
            return str;
        }
        String str2 = new String(cArr, i10, i11);
        this.f23249a[length] = str2;
        return str2;
    }
}
