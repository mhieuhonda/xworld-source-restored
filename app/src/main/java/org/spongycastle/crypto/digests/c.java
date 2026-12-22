package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public class c implements org.spongycastle.crypto.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long[] f36759a = j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int[] f36760b = i();
    protected int bitsInQueue;
    protected byte[] dataQueue;
    protected int fixedOutputLength;
    protected int rate;
    protected boolean squeezing;
    protected long[] state;

    public c() {
        this(288);
    }

    public static boolean d(byte[] bArr) {
        byte b10 = bArr[0];
        boolean z10 = (b10 & 1) != 0;
        if ((b10 & 128) != 0) {
            bArr[0] = (byte) ((b10 << 1) ^ 113);
            return z10;
        }
        bArr[0] = (byte) (b10 << 1);
        return z10;
    }

    public static void e(long[] jArr) {
        for (int i10 = 0; i10 < 25; i10 += 5) {
            long j10 = jArr[i10];
            int i11 = i10 + 1;
            long j11 = jArr[i11];
            long j12 = ~j11;
            int i12 = i10 + 2;
            long j13 = jArr[i12];
            long j14 = (j12 & j13) ^ j10;
            long j15 = ~j13;
            int i13 = i10 + 3;
            long j16 = jArr[i13];
            long j17 = ~j16;
            int i14 = i10 + 4;
            long j18 = jArr[i14];
            long j19 = ((~j18) & j10) ^ j16;
            long j20 = ((~j10) & j11) ^ j18;
            jArr[i10] = j14;
            jArr[i11] = (j15 & j16) ^ j11;
            jArr[i12] = j13 ^ (j17 & j18);
            jArr[i13] = j19;
            jArr[i14] = j20;
        }
    }

    public static void h(long[] jArr, int i10) {
        jArr[0] = jArr[0] ^ f36759a[i10];
    }

    public static int[] i() {
        int[] iArr = new int[25];
        int i10 = 0;
        iArr[0] = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < 24) {
            int i13 = i10 + 1;
            iArr[(i11 % 5) + ((i12 % 5) * 5)] = (((i10 + 2) * i13) / 2) % 64;
            int i14 = i12 % 5;
            i12 = ((i11 * 2) + (i12 * 3)) % 5;
            i11 = i14;
            i10 = i13;
        }
        return iArr;
    }

    public static long[] j() {
        long[] jArr = new long[24];
        byte[] bArr = {1};
        for (int i10 = 0; i10 < 24; i10++) {
            jArr[i10] = 0;
            for (int i11 = 0; i11 < 7; i11++) {
                int i12 = (1 << i11) - 1;
                if (d(bArr)) {
                    jArr[i10] = jArr[i10] ^ (1 << i12);
                }
            }
        }
        return jArr;
    }

    public static long k(long j10, int i10) {
        return (j10 >>> (-i10)) | (j10 << i10);
    }

    public static void m(long[] jArr) {
        long j10 = jArr[1];
        jArr[1] = jArr[6];
        jArr[6] = jArr[9];
        jArr[9] = jArr[22];
        jArr[22] = jArr[14];
        jArr[14] = jArr[20];
        jArr[20] = jArr[2];
        jArr[2] = jArr[12];
        jArr[12] = jArr[13];
        jArr[13] = jArr[19];
        jArr[19] = jArr[23];
        jArr[23] = jArr[15];
        jArr[15] = jArr[4];
        jArr[4] = jArr[24];
        jArr[24] = jArr[21];
        jArr[21] = jArr[8];
        jArr[8] = jArr[16];
        jArr[16] = jArr[5];
        jArr[5] = jArr[3];
        jArr[3] = jArr[18];
        jArr[18] = jArr[17];
        jArr[17] = jArr[11];
        jArr[11] = jArr[7];
        jArr[7] = jArr[10];
        jArr[10] = j10;
    }

    public static void n(long[] jArr) {
        for (int i10 = 1; i10 < 25; i10++) {
            jArr[i10] = k(jArr[i10], f36760b[i10]);
        }
    }

    public static void o(long[] jArr) {
        long j10 = (((jArr[0] ^ jArr[5]) ^ jArr[10]) ^ jArr[15]) ^ jArr[20];
        long j11 = (((jArr[1] ^ jArr[6]) ^ jArr[11]) ^ jArr[16]) ^ jArr[21];
        long j12 = (((jArr[2] ^ jArr[7]) ^ jArr[12]) ^ jArr[17]) ^ jArr[22];
        long j13 = (((jArr[3] ^ jArr[8]) ^ jArr[13]) ^ jArr[18]) ^ jArr[23];
        long j14 = (((jArr[4] ^ jArr[9]) ^ jArr[14]) ^ jArr[19]) ^ jArr[24];
        long jK = k(j11, 1) ^ j14;
        jArr[0] = jArr[0] ^ jK;
        jArr[5] = jArr[5] ^ jK;
        jArr[10] = jArr[10] ^ jK;
        jArr[15] = jArr[15] ^ jK;
        jArr[20] = jArr[20] ^ jK;
        long jK2 = k(j12, 1) ^ j10;
        jArr[1] = jArr[1] ^ jK2;
        jArr[6] = jArr[6] ^ jK2;
        jArr[11] = jArr[11] ^ jK2;
        jArr[16] = jArr[16] ^ jK2;
        jArr[21] = jArr[21] ^ jK2;
        long jK3 = j11 ^ k(j13, 1);
        jArr[2] = jArr[2] ^ jK3;
        jArr[7] = jArr[7] ^ jK3;
        jArr[12] = jArr[12] ^ jK3;
        jArr[17] = jArr[17] ^ jK3;
        jArr[22] = jK3 ^ jArr[22];
        long jK4 = j12 ^ k(j14, 1);
        jArr[3] = jArr[3] ^ jK4;
        jArr[8] = jArr[8] ^ jK4;
        jArr[13] = jArr[13] ^ jK4;
        jArr[18] = jArr[18] ^ jK4;
        jArr[23] = jK4 ^ jArr[23];
        long jK5 = k(j10, 1) ^ j13;
        jArr[4] = jArr[4] ^ jK5;
        jArr[9] = jArr[9] ^ jK5;
        jArr[14] = jArr[14] ^ jK5;
        jArr[19] = jArr[19] ^ jK5;
        jArr[24] = jK5 ^ jArr[24];
    }

    public final void a(byte[] bArr, int i10) {
        int i11 = this.rate >> 6;
        for (int i12 = 0; i12 < i11; i12++) {
            long[] jArr = this.state;
            jArr[i12] = jArr[i12] ^ org.spongycastle.util.i.littleEndianToLong(bArr, i10);
            i10 += 8;
        }
        c();
    }

    public void absorb(byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = this.bitsInQueue;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i14 = i13 >> 3;
        int i15 = this.rate >> 3;
        int i16 = 0;
        while (i16 < i11) {
            if (i14 != 0 || i16 > (i12 = i11 - i15)) {
                int iMin = Math.min(i15 - i14, i11 - i16);
                System.arraycopy(bArr, i10 + i16, this.dataQueue, i14, iMin);
                i14 += iMin;
                i16 += iMin;
                if (i14 == i15) {
                    a(this.dataQueue, 0);
                    i14 = 0;
                }
            } else {
                do {
                    a(bArr, i10 + i16);
                    i16 += i15;
                } while (i16 <= i12);
            }
        }
        this.bitsInQueue = i14 << 3;
    }

    public void absorbBits(int i10, int i11) {
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i12 = this.bitsInQueue;
        if (i12 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        this.dataQueue[i12 >> 3] = (byte) (i10 & ((1 << i11) - 1));
        this.bitsInQueue = i12 + i11;
    }

    public final void b() {
        org.spongycastle.util.i.longToLittleEndian(this.state, 0, this.rate >> 6, this.dataQueue, 0);
    }

    public final void c() {
        for (int i10 = 0; i10 < 24; i10++) {
            o(this.state);
            n(this.state);
            m(this.state);
            e(this.state);
            h(this.state, i10);
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        squeeze(bArr, i10, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    public final void f(int i10) {
        if (i10 != 128 && i10 != 224 && i10 != 256 && i10 != 288 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        g(1600 - (i10 << 1));
    }

    public final void g(int i10) {
        if (i10 <= 0 || i10 >= 1600 || i10 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.rate = i10;
        int i11 = 0;
        while (true) {
            long[] jArr = this.state;
            if (i11 >= jArr.length) {
                org.spongycastle.util.a.fill(this.dataQueue, (byte) 0);
                this.bitsInQueue = 0;
                this.squeezing = false;
                this.fixedOutputLength = (1600 - i10) / 2;
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "Keccak-" + this.fixedOutputLength;
    }

    @Override // org.spongycastle.crypto.m
    public int getByteLength() {
        return this.rate / 8;
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return this.fixedOutputLength / 8;
    }

    public final void l() {
        byte[] bArr = this.dataQueue;
        int i10 = this.bitsInQueue;
        int i11 = i10 >> 3;
        bArr[i11] = (byte) (bArr[i11] | ((byte) (1 << (i10 & 7))));
        int i12 = i10 + 1;
        this.bitsInQueue = i12;
        if (i12 == this.rate) {
            a(bArr, 0);
            this.bitsInQueue = 0;
        }
        int i13 = this.bitsInQueue;
        int i14 = i13 >> 6;
        int i15 = i13 & 63;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            long[] jArr = this.state;
            jArr[i17] = jArr[i17] ^ org.spongycastle.util.i.littleEndianToLong(this.dataQueue, i16);
            i16 += 8;
        }
        if (i15 > 0) {
            long j10 = (1 << i15) - 1;
            long[] jArr2 = this.state;
            jArr2[i14] = jArr2[i14] ^ (j10 & org.spongycastle.util.i.littleEndianToLong(this.dataQueue, i16));
        }
        long[] jArr3 = this.state;
        int i18 = (this.rate - 1) >> 6;
        jArr3[i18] = jArr3[i18] ^ Long.MIN_VALUE;
        c();
        b();
        this.bitsInQueue = this.rate;
        this.squeezing = true;
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        f(this.fixedOutputLength);
    }

    public void squeeze(byte[] bArr, int i10, long j10) {
        if (!this.squeezing) {
            l();
        }
        long j11 = 0;
        if (j10 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j11 < j10) {
            if (this.bitsInQueue == 0) {
                c();
                b();
                this.bitsInQueue = this.rate;
            }
            int iMin = (int) Math.min(this.bitsInQueue, j10 - j11);
            System.arraycopy(this.dataQueue, (this.rate - this.bitsInQueue) / 8, bArr, ((int) (j11 / 8)) + i10, iMin / 8);
            this.bitsInQueue -= iMin;
            j11 += (long) iMin;
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte b10) {
        absorb(new byte[]{b10}, 0, 1);
    }

    public c(int i10) {
        this.state = new long[25];
        this.dataQueue = new byte[192];
        f(i10);
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte[] bArr, int i10, int i11) {
        absorb(bArr, i10, i11);
    }

    public int doFinal(byte[] bArr, int i10, byte b10, int i11) {
        if (i11 > 0) {
            absorbBits(b10, i11);
        }
        squeeze(bArr, i10, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    public c(c cVar) {
        long[] jArr = new long[25];
        this.state = jArr;
        this.dataQueue = new byte[192];
        long[] jArr2 = cVar.state;
        System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
        byte[] bArr = cVar.dataQueue;
        System.arraycopy(bArr, 0, this.dataQueue, 0, bArr.length);
        this.rate = cVar.rate;
        this.bitsInQueue = cVar.bitsInQueue;
        this.fixedOutputLength = cVar.fixedOutputLength;
        this.squeezing = cVar.squeezing;
    }
}
