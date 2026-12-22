package org.bouncycastle.util;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static char[] f36320b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36321a;

    public g(byte[] bArr) {
        this(bArr, 160);
    }

    public static byte[] calculateFingerprint(byte[] bArr) {
        return calculateFingerprint(bArr, 160);
    }

    public static byte[] calculateFingerprintSHA512_160(byte[] bArr) {
        org.bouncycastle.crypto.digests.l lVar = new org.bouncycastle.crypto.digests.l(160);
        lVar.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[lVar.getDigestSize()];
        lVar.doFinal(bArr2, 0);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return a.areEqual(((g) obj).f36321a, this.f36321a);
        }
        return false;
    }

    public byte[] getFingerprint() {
        return a.clone(this.f36321a);
    }

    public int hashCode() {
        return a.hashCode(this.f36321a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 != this.f36321a.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(f36320b[(this.f36321a[i10] >>> 4) & 15]);
            stringBuffer.append(f36320b[this.f36321a[i10] & Ascii.SI]);
        }
        return stringBuffer.toString();
    }

    public g(byte[] bArr, int i10) {
        this.f36321a = calculateFingerprint(bArr, i10);
    }

    public static byte[] calculateFingerprint(byte[] bArr, int i10) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        org.bouncycastle.crypto.digests.m mVar = new org.bouncycastle.crypto.digests.m(256);
        mVar.update(bArr, 0, bArr.length);
        int i11 = i10 / 8;
        byte[] bArr2 = new byte[i11];
        mVar.doFinal(bArr2, 0, i11);
        return bArr2;
    }

    public g(byte[] bArr, boolean z10) {
        if (z10) {
            this.f36321a = calculateFingerprintSHA512_160(bArr);
        } else {
            this.f36321a = calculateFingerprint(bArr);
        }
    }
}
