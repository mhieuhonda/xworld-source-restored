package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements p, org.bouncycastle.util.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35198c;
    protected final CryptoServicePurpose purpose;

    public c() {
        this(CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.util.l
    public abstract /* synthetic */ org.bouncycastle.util.l copy();

    public void copyIn(c cVar) {
        byte[] bArr = cVar.f35196a;
        System.arraycopy(bArr, 0, this.f35196a, 0, bArr.length);
        this.f35197b = cVar.f35197b;
        this.f35198c = cVar.f35198c;
    }

    public abstract org.bouncycastle.crypto.g cryptoServiceProperties();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i10);

    public void finish() {
        long j10 = this.f35198c << 3;
        byte b10 = -128;
        while (true) {
            update(b10);
            if (this.f35197b == 0) {
                processLength(j10);
                processBlock();
                return;
            }
            b10 = 0;
        }
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.p
    public int getByteLength() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ int getDigestSize();

    public void populateState(byte[] bArr) {
        System.arraycopy(this.f35196a, 0, bArr, 0, this.f35197b);
        org.bouncycastle.util.n.intToBigEndian(this.f35197b, bArr, 4);
        org.bouncycastle.util.n.longToBigEndian(this.f35198c, bArr, 8);
    }

    public abstract void processBlock();

    public abstract void processLength(long j10);

    public abstract void processWord(byte[] bArr, int i10);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        this.f35198c = 0L;
        this.f35197b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f35196a;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.bouncycastle.util.l
    public abstract /* synthetic */ void reset(org.bouncycastle.util.l lVar);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte b10) {
        byte[] bArr = this.f35196a;
        int i10 = this.f35197b;
        int i11 = i10 + 1;
        this.f35197b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            processWord(bArr, 0);
            this.f35197b = 0;
        }
        this.f35198c++;
    }

    public c(CryptoServicePurpose cryptoServicePurpose) {
        this.f35196a = new byte[4];
        this.purpose = cryptoServicePurpose;
        this.f35197b = 0;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.f35197b != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.f35196a;
                int i14 = this.f35197b;
                int i15 = i14 + 1;
                this.f35197b = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i10];
                if (i15 == 4) {
                    processWord(bArr2, 0);
                    this.f35197b = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = iMax - 3;
        while (i12 < i17) {
            processWord(bArr, i10 + i12);
            i12 += 4;
        }
        while (i12 < iMax) {
            byte[] bArr3 = this.f35196a;
            int i18 = this.f35197b;
            this.f35197b = i18 + 1;
            bArr3[i18] = bArr[i12 + i10];
            i12++;
        }
        this.f35198c += (long) iMax;
    }

    public c(c cVar) {
        this.f35196a = new byte[4];
        this.purpose = cVar.purpose;
        copyIn(cVar);
    }

    public c(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.f35196a = bArr2;
        this.purpose = CryptoServicePurpose.values()[bArr[bArr.length - 1]];
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f35197b = org.bouncycastle.util.n.bigEndianToInt(bArr, 4);
        this.f35198c = org.bouncycastle.util.n.bigEndianToLong(bArr, 8);
    }
}
