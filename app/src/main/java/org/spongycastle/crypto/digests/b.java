package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements org.spongycastle.crypto.m, org.spongycastle.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f36758c;

    public b() {
        this.f36756a = new byte[4];
        this.f36757b = 0;
    }

    @Override // org.spongycastle.util.h
    public abstract /* synthetic */ org.spongycastle.util.h copy();

    public void copyIn(b bVar) {
        byte[] bArr = bVar.f36756a;
        System.arraycopy(bArr, 0, this.f36756a, 0, bArr.length);
        this.f36757b = bVar.f36757b;
        this.f36758c = bVar.f36758c;
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i10);

    public void finish() {
        long j10 = this.f36758c << 3;
        update((byte) -128);
        while (this.f36757b != 0) {
            update((byte) 0);
        }
        processLength(j10);
        processBlock();
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.spongycastle.crypto.m
    public int getByteLength() {
        return 64;
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ int getDigestSize();

    public void populateState(byte[] bArr) {
        System.arraycopy(this.f36756a, 0, bArr, 0, this.f36757b);
        org.spongycastle.util.i.intToBigEndian(this.f36757b, bArr, 4);
        org.spongycastle.util.i.longToBigEndian(this.f36758c, bArr, 8);
    }

    public abstract void processBlock();

    public abstract void processLength(long j10);

    public abstract void processWord(byte[] bArr, int i10);

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        this.f36758c = 0L;
        this.f36757b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f36756a;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.spongycastle.util.h
    public abstract /* synthetic */ void reset(org.spongycastle.util.h hVar);

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte b10) {
        byte[] bArr = this.f36756a;
        int i10 = this.f36757b;
        int i11 = i10 + 1;
        this.f36757b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            processWord(bArr, 0);
            this.f36757b = 0;
        }
        this.f36758c++;
    }

    public b(b bVar) {
        this.f36756a = new byte[4];
        copyIn(bVar);
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.f36757b != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.f36756a;
                int i14 = this.f36757b;
                int i15 = i14 + 1;
                this.f36757b = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i10];
                if (i15 == 4) {
                    processWord(bArr2, 0);
                    this.f36757b = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = ((iMax - i12) & (-4)) + i12;
        while (i12 < i17) {
            processWord(bArr, i10 + i12);
            i12 += 4;
        }
        while (i12 < iMax) {
            byte[] bArr3 = this.f36756a;
            int i18 = this.f36757b;
            this.f36757b = i18 + 1;
            bArr3[i18] = bArr[i12 + i10];
            i12++;
        }
        this.f36758c += (long) iMax;
    }

    public b(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.f36756a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f36757b = org.spongycastle.util.i.bigEndianToInt(bArr, 4);
        this.f36758c = org.spongycastle.util.i.bigEndianToLong(bArr, 8);
    }
}
