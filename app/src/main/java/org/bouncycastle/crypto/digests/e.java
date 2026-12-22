package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements p, org.bouncycastle.util.l, b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f35200g = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};
    protected long H1;
    protected long H2;
    protected long H3;
    protected long H4;
    protected long H5;
    protected long H6;
    protected long H7;
    protected long H8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f35201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f35205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35206f;
    protected final CryptoServicePurpose purpose;

    public e() {
        this(CryptoServicePurpose.ANY);
    }

    public final long a(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    public final long b(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    public final long c(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    @Override // org.bouncycastle.util.l
    public abstract /* synthetic */ org.bouncycastle.util.l copy();

    public void copyIn(e eVar) {
        byte[] bArr = eVar.f35201a;
        System.arraycopy(bArr, 0, this.f35201a, 0, bArr.length);
        this.f35202b = eVar.f35202b;
        this.f35203c = eVar.f35203c;
        this.f35204d = eVar.f35204d;
        this.H1 = eVar.H1;
        this.H2 = eVar.H2;
        this.H3 = eVar.H3;
        this.H4 = eVar.H4;
        this.H5 = eVar.H5;
        this.H6 = eVar.H6;
        this.H7 = eVar.H7;
        this.H8 = eVar.H8;
        long[] jArr = eVar.f35205e;
        System.arraycopy(jArr, 0, this.f35205e, 0, jArr.length);
        this.f35206f = eVar.f35206f;
    }

    public abstract org.bouncycastle.crypto.g cryptoServiceProperties();

    public final long d(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i10);

    public final long e(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    public final long f(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    public void finish() {
        g();
        long j10 = this.f35203c << 3;
        long j11 = this.f35204d;
        byte b10 = -128;
        while (true) {
            update(b10);
            if (this.f35202b == 0) {
                processLength(j10, j11);
                processBlock();
                return;
            }
            b10 = 0;
        }
    }

    public final void g() {
        long j10 = this.f35203c;
        if (j10 > 2305843009213693951L) {
            this.f35204d += j10 >>> 61;
            this.f35203c = j10 & 2305843009213693951L;
        }
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.p
    public int getByteLength() {
        return 128;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public abstract /* synthetic */ int getDigestSize();

    @Override // org.bouncycastle.crypto.digests.b
    public abstract /* synthetic */ byte[] getEncodedState();

    public int getEncodedStateSize() {
        return (this.f35206f * 8) + 96;
    }

    public void populateState(byte[] bArr) {
        System.arraycopy(this.f35201a, 0, bArr, 0, this.f35202b);
        org.bouncycastle.util.n.intToBigEndian(this.f35202b, bArr, 8);
        org.bouncycastle.util.n.longToBigEndian(this.f35203c, bArr, 12);
        org.bouncycastle.util.n.longToBigEndian(this.f35204d, bArr, 20);
        org.bouncycastle.util.n.longToBigEndian(this.H1, bArr, 28);
        org.bouncycastle.util.n.longToBigEndian(this.H2, bArr, 36);
        org.bouncycastle.util.n.longToBigEndian(this.H3, bArr, 44);
        org.bouncycastle.util.n.longToBigEndian(this.H4, bArr, 52);
        org.bouncycastle.util.n.longToBigEndian(this.H5, bArr, 60);
        org.bouncycastle.util.n.longToBigEndian(this.H6, bArr, 68);
        org.bouncycastle.util.n.longToBigEndian(this.H7, bArr, 76);
        org.bouncycastle.util.n.longToBigEndian(this.H8, bArr, 84);
        org.bouncycastle.util.n.intToBigEndian(this.f35206f, bArr, 92);
        for (int i10 = 0; i10 < this.f35206f; i10++) {
            org.bouncycastle.util.n.longToBigEndian(this.f35205e[i10], bArr, (i10 * 8) + 96);
        }
    }

    public void processBlock() {
        g();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f35205e;
            long jD = d(jArr[i10 - 2]);
            long[] jArr2 = this.f35205e;
            jArr[i10] = jD + jArr2[i10 - 7] + c(jArr2[i10 - 15]) + this.f35205e[i10 - 16];
        }
        long j10 = this.H1;
        long j11 = this.H2;
        long j12 = this.H3;
        long j13 = this.H4;
        long j14 = this.H5;
        long j15 = j13;
        long j16 = this.H6;
        int i11 = 0;
        int i12 = 0;
        long j17 = j12;
        long j18 = this.H7;
        long j19 = this.H8;
        long jE = j10;
        long j20 = j14;
        long j21 = j11;
        while (i11 < 10) {
            long j22 = j16;
            long j23 = j20;
            long j24 = j18;
            long jF = f(j20) + a(j20, j22, j18);
            long[] jArr3 = f35200g;
            int i13 = i12 + 1;
            long j25 = j19 + jF + jArr3[i12] + this.f35205e[i12];
            long j26 = j15 + j25;
            long j27 = jE;
            long j28 = j21;
            long j29 = j17;
            long jE2 = j25 + e(jE) + b(j27, j28, j29);
            int i14 = i12 + 2;
            long jF2 = j24 + f(j26) + a(j26, j23, j22) + jArr3[i13] + this.f35205e[i13];
            long j30 = j29 + jF2;
            long jE3 = jF2 + e(jE2) + b(jE2, j27, j28);
            int i15 = i12 + 3;
            long jF3 = j22 + f(j30) + a(j30, j26, j23) + jArr3[i14] + this.f35205e[i14];
            long j31 = j28 + jF3;
            long jE4 = jF3 + e(jE3) + b(jE3, jE2, j27);
            int i16 = i12 + 4;
            long jF4 = j23 + f(j31) + a(j31, j30, j26) + jArr3[i15] + this.f35205e[i15];
            long j32 = j27 + jF4;
            long jE5 = jF4 + e(jE4) + b(jE4, jE3, jE2);
            int i17 = i12 + 5;
            long jF5 = j26 + f(j32) + a(j32, j31, j30) + jArr3[i16] + this.f35205e[i16];
            long j33 = jE2 + jF5;
            long jE6 = jF5 + e(jE5) + b(jE5, jE4, jE3);
            int i18 = i12 + 6;
            long jF6 = j30 + f(j33) + a(j33, j32, j31) + jArr3[i17] + this.f35205e[i17];
            long j34 = jE3 + jF6;
            long jE7 = jF6 + e(jE6) + b(jE6, jE5, jE4);
            int i19 = i12 + 7;
            long jF7 = j31 + f(j34) + a(j34, j33, j32) + jArr3[i18] + this.f35205e[i18];
            long j35 = jE4 + jF7;
            long jE8 = jF7 + e(jE7) + b(jE7, jE6, jE5);
            i12 += 8;
            long jF8 = j32 + f(j35) + a(j35, j34, j33) + jArr3[i19] + this.f35205e[i19];
            long j36 = jE5 + jF8;
            jE = jF8 + e(jE8) + b(jE8, jE7, jE6);
            i11++;
            j21 = jE8;
            j20 = j36;
            j17 = jE7;
            j19 = j33;
            j16 = j35;
            j18 = j34;
            j15 = jE6;
        }
        this.H1 += jE;
        this.H2 += j21;
        this.H3 += j17;
        this.H4 += j15;
        this.H5 += j20;
        this.H6 += j16;
        this.H7 += j18;
        this.H8 += j19;
        this.f35206f = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.f35205e[i20] = 0;
        }
    }

    public void processLength(long j10, long j11) {
        if (this.f35206f > 14) {
            processBlock();
        }
        long[] jArr = this.f35205e;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    public void processWord(byte[] bArr, int i10) {
        this.f35205e[this.f35206f] = org.bouncycastle.util.n.bigEndianToLong(bArr, i10);
        int i11 = this.f35206f + 1;
        this.f35206f = i11;
        if (i11 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        this.f35203c = 0L;
        this.f35204d = 0L;
        int i10 = 0;
        this.f35202b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f35201a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f35206f = 0;
        while (true) {
            long[] jArr = this.f35205e;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.bouncycastle.util.l
    public abstract /* synthetic */ void reset(org.bouncycastle.util.l lVar);

    public void restoreState(byte[] bArr) {
        int iBigEndianToInt = org.bouncycastle.util.n.bigEndianToInt(bArr, 8);
        this.f35202b = iBigEndianToInt;
        System.arraycopy(bArr, 0, this.f35201a, 0, iBigEndianToInt);
        this.f35203c = org.bouncycastle.util.n.bigEndianToLong(bArr, 12);
        this.f35204d = org.bouncycastle.util.n.bigEndianToLong(bArr, 20);
        this.H1 = org.bouncycastle.util.n.bigEndianToLong(bArr, 28);
        this.H2 = org.bouncycastle.util.n.bigEndianToLong(bArr, 36);
        this.H3 = org.bouncycastle.util.n.bigEndianToLong(bArr, 44);
        this.H4 = org.bouncycastle.util.n.bigEndianToLong(bArr, 52);
        this.H5 = org.bouncycastle.util.n.bigEndianToLong(bArr, 60);
        this.H6 = org.bouncycastle.util.n.bigEndianToLong(bArr, 68);
        this.H7 = org.bouncycastle.util.n.bigEndianToLong(bArr, 76);
        this.H8 = org.bouncycastle.util.n.bigEndianToLong(bArr, 84);
        this.f35206f = org.bouncycastle.util.n.bigEndianToInt(bArr, 92);
        for (int i10 = 0; i10 < this.f35206f; i10++) {
            this.f35205e[i10] = org.bouncycastle.util.n.bigEndianToLong(bArr, (i10 * 8) + 96);
        }
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte b10) {
        byte[] bArr = this.f35201a;
        int i10 = this.f35202b;
        int i11 = i10 + 1;
        this.f35202b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            processWord(bArr, 0);
            this.f35202b = 0;
        }
        this.f35203c++;
    }

    public e(CryptoServicePurpose cryptoServicePurpose) {
        this.f35201a = new byte[8];
        this.f35205e = new long[80];
        this.purpose = cryptoServicePurpose;
        this.f35202b = 0;
        reset();
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte[] bArr, int i10, int i11) {
        while (this.f35202b != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 >= this.f35201a.length) {
            processWord(bArr, i10);
            byte[] bArr2 = this.f35201a;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f35203c += (long) bArr2.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public e(e eVar) {
        this.f35201a = new byte[8];
        this.f35205e = new long[80];
        this.purpose = eVar.purpose;
        copyIn(eVar);
    }
}
