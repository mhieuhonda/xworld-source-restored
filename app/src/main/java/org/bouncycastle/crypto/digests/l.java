package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.util.MemoableResetException;

/* JADX INFO: loaded from: classes7.dex */
public class l extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f35234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f35235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f35236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f35237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f35238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f35239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f35240p;

    public l(int i10) {
        this(i10, CryptoServicePurpose.ANY);
    }

    public static void h(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(4, i12);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i11 + iMin] = (byte) (i10 >>> ((3 - iMin) * 8));
            }
        }
    }

    public static void i(long j10, byte[] bArr, int i10, int i11) {
        if (i11 > 0) {
            h((int) (j10 >>> 32), bArr, i10, i11);
            if (i11 > 4) {
                h((int) (j10 & 4294967295L), bArr, i10 + 4, i11 - 4);
            }
        }
    }

    public static int j(byte[] bArr) {
        return org.bouncycastle.util.n.bigEndianToInt(bArr, bArr.length - 5);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new l(this);
    }

    @Override // org.bouncycastle.crypto.digests.e
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.a(this, getDigestSize() * 8, this.purpose);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        finish();
        i(this.H1, bArr, i10, this.f35232h);
        i(this.H2, bArr, i10 + 8, this.f35232h - 8);
        i(this.H3, bArr, i10 + 16, this.f35232h - 16);
        i(this.H4, bArr, i10 + 24, this.f35232h - 24);
        i(this.H5, bArr, i10 + 32, this.f35232h - 32);
        i(this.H6, bArr, i10 + 40, this.f35232h - 40);
        i(this.H7, bArr, i10 + 48, this.f35232h - 48);
        i(this.H8, bArr, i10 + 56, this.f35232h - 56);
        reset();
        return this.f35232h;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.f35232h * 8);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return this.f35232h;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.digests.b
    public byte[] getEncodedState() {
        int encodedStateSize = getEncodedStateSize();
        byte[] bArr = new byte[encodedStateSize + 5];
        populateState(bArr);
        org.bouncycastle.util.n.intToBigEndian(this.f35232h * 8, bArr, encodedStateSize);
        bArr[encodedStateSize + 4] = (byte) this.purpose.ordinal();
        return bArr;
    }

    public final void k(int i10) {
        this.H1 = -3482333909917012819L;
        this.H2 = 2216346199247487646L;
        this.H3 = -7364697282686394994L;
        this.H4 = 65953792586715988L;
        this.H5 = -816286391624063116L;
        this.H6 = 4512832404995164602L;
        this.H7 = -5033199132376557362L;
        this.H8 = -124578254951840548L;
        update((byte) 83);
        update((byte) 72);
        update((byte) 65);
        update((byte) 45);
        update((byte) 53);
        update((byte) 49);
        update((byte) 50);
        update((byte) 47);
        if (i10 <= 100) {
            if (i10 > 10) {
            }
            update((byte) (i10 + 48));
            finish();
            this.f35233i = this.H1;
            this.f35234j = this.H2;
            this.f35235k = this.H3;
            this.f35236l = this.H4;
            this.f35237m = this.H5;
            this.f35238n = this.H6;
            this.f35239o = this.H7;
            this.f35240p = this.H8;
        }
        update((byte) ((i10 / 100) + 48));
        i10 %= 100;
        update((byte) ((i10 / 10) + 48));
        i10 %= 10;
        update((byte) (i10 + 48));
        finish();
        this.f35233i = this.H1;
        this.f35234j = this.H2;
        this.f35235k = this.H3;
        this.f35236l = this.H4;
        this.f35237m = this.H5;
        this.f35238n = this.H6;
        this.f35239o = this.H7;
        this.f35240p = this.H8;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        super.reset();
        this.H1 = this.f35233i;
        this.H2 = this.f35234j;
        this.H3 = this.f35235k;
        this.H4 = this.f35236l;
        this.H5 = this.f35237m;
        this.H6 = this.f35238n;
        this.H7 = this.f35239o;
        this.H8 = this.f35240p;
    }

    public l(int i10, CryptoServicePurpose cryptoServicePurpose) {
        if (i10 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i10 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        this.f35232h = i10 / 8;
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        k(this.f35232h * 8);
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        l lVar2 = (l) lVar;
        if (this.f35232h != lVar2.f35232h) {
            throw new MemoableResetException("digestLength inappropriate in other");
        }
        super.copyIn(lVar2);
        this.f35233i = lVar2.f35233i;
        this.f35234j = lVar2.f35234j;
        this.f35235k = lVar2.f35235k;
        this.f35236l = lVar2.f35236l;
        this.f35237m = lVar2.f35237m;
        this.f35238n = lVar2.f35238n;
        this.f35239o = lVar2.f35239o;
        this.f35240p = lVar2.f35240p;
    }

    public l(l lVar) {
        super(lVar);
        this.f35232h = lVar.f35232h;
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset(lVar);
    }

    public l(byte[] bArr) {
        this(j(bArr), CryptoServicePurpose.values()[bArr[bArr.length - 1]]);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        restoreState(bArr);
    }
}
