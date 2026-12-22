package org.spongycastle.crypto.digests;

import org.spongycastle.util.MemoableResetException;

/* JADX INFO: loaded from: classes7.dex */
public class l extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f36805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f36806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f36809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f36810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f36811p;

    public l(int i10) {
        if (i10 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i10 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        int i11 = i10 / 8;
        this.f36803h = i11;
        k(i11 * 8);
        reset();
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
        return org.spongycastle.util.i.bigEndianToInt(bArr, bArr.length - 4);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new l(this);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        i(this.H1, bArr, i10, this.f36803h);
        i(this.H2, bArr, i10 + 8, this.f36803h - 8);
        i(this.H3, bArr, i10 + 16, this.f36803h - 16);
        i(this.H4, bArr, i10 + 24, this.f36803h - 24);
        i(this.H5, bArr, i10 + 32, this.f36803h - 32);
        i(this.H6, bArr, i10 + 40, this.f36803h - 40);
        i(this.H7, bArr, i10 + 48, this.f36803h - 48);
        i(this.H8, bArr, i10 + 56, this.f36803h - 56);
        reset();
        return this.f36803h;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.f36803h * 8);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return this.f36803h;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        int encodedStateSize = getEncodedStateSize();
        byte[] bArr = new byte[encodedStateSize + 4];
        populateState(bArr);
        org.spongycastle.util.i.intToBigEndian(this.f36803h * 8, bArr, encodedStateSize);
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
        if (i10 > 100) {
            update((byte) ((i10 / 100) + 48));
            int i11 = i10 % 100;
            update((byte) ((i11 / 10) + 48));
            update((byte) ((i11 % 10) + 48));
        } else if (i10 > 10) {
            update((byte) ((i10 / 10) + 48));
            update((byte) ((i10 % 10) + 48));
        } else {
            update((byte) (i10 + 48));
        }
        finish();
        this.f36804i = this.H1;
        this.f36805j = this.H2;
        this.f36806k = this.H3;
        this.f36807l = this.H4;
        this.f36808m = this.H5;
        this.f36809n = this.H6;
        this.f36810o = this.H7;
        this.f36811p = this.H8;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.H1 = this.f36804i;
        this.H2 = this.f36805j;
        this.H3 = this.f36806k;
        this.H4 = this.f36807l;
        this.H5 = this.f36808m;
        this.H6 = this.f36809n;
        this.H7 = this.f36810o;
        this.H8 = this.f36811p;
    }

    public l(l lVar) {
        super(lVar);
        this.f36803h = lVar.f36803h;
        reset(lVar);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        l lVar = (l) hVar;
        if (this.f36803h == lVar.f36803h) {
            super.copyIn(lVar);
            this.f36804i = lVar.f36804i;
            this.f36805j = lVar.f36805j;
            this.f36806k = lVar.f36806k;
            this.f36807l = lVar.f36807l;
            this.f36808m = lVar.f36808m;
            this.f36809n = lVar.f36809n;
            this.f36810o = lVar.f36810o;
            this.f36811p = lVar.f36811p;
            return;
        }
        throw new MemoableResetException("digestLength inappropriate in other");
    }

    public l(byte[] bArr) {
        this(j(bArr));
        restoreState(bArr);
    }
}
