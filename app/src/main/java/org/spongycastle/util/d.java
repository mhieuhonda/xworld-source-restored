package org.spongycastle.util;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static char[] f37225b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f37226a;

    public d(byte[] bArr) {
        this.f37226a = calculateFingerprint(bArr);
    }

    public static byte[] calculateFingerprint(byte[] bArr) {
        org.spongycastle.crypto.digests.l lVar = new org.spongycastle.crypto.digests.l(160);
        lVar.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[lVar.getDigestSize()];
        lVar.doFinal(bArr2, 0);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return a.areEqual(((d) obj).f37226a, this.f37226a);
        }
        return false;
    }

    public byte[] getFingerprint() {
        return a.clone(this.f37226a);
    }

    public int hashCode() {
        return a.hashCode(this.f37226a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 != this.f37226a.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(f37225b[(this.f37226a[i10] >>> 4) & 15]);
            stringBuffer.append(f37225b[this.f37226a[i10] & Ascii.SI]);
        }
        return stringBuffer.toString();
    }
}
