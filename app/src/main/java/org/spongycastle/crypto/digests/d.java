package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d implements org.spongycastle.crypto.m, org.spongycastle.util.h, a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f36761g = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};
    protected long H1;
    protected long H2;
    protected long H3;
    protected long H4;
    protected long H5;
    protected long H6;
    protected long H7;
    protected long H8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f36764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f36765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f36766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36767f;

    public d() {
        this.f36762a = new byte[8];
        this.f36766e = new long[80];
        this.f36763b = 0;
        reset();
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

    @Override // org.spongycastle.util.h
    public abstract /* synthetic */ org.spongycastle.util.h copy();

    public void copyIn(d dVar) {
        byte[] bArr = dVar.f36762a;
        System.arraycopy(bArr, 0, this.f36762a, 0, bArr.length);
        this.f36763b = dVar.f36763b;
        this.f36764c = dVar.f36764c;
        this.f36765d = dVar.f36765d;
        this.H1 = dVar.H1;
        this.H2 = dVar.H2;
        this.H3 = dVar.H3;
        this.H4 = dVar.H4;
        this.H5 = dVar.H5;
        this.H6 = dVar.H6;
        this.H7 = dVar.H7;
        this.H8 = dVar.H8;
        long[] jArr = dVar.f36766e;
        System.arraycopy(jArr, 0, this.f36766e, 0, jArr.length);
        this.f36767f = dVar.f36767f;
    }

    public final long d(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i10);

    public final long e(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    public final long f(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    public void finish() {
        g();
        long j10 = this.f36764c << 3;
        long j11 = this.f36765d;
        update((byte) -128);
        while (this.f36763b != 0) {
            update((byte) 0);
        }
        processLength(j10, j11);
        processBlock();
    }

    public final void g() {
        long j10 = this.f36764c;
        if (j10 > 2305843009213693951L) {
            this.f36765d += j10 >>> 61;
            this.f36764c = j10 & 2305843009213693951L;
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.spongycastle.crypto.m
    public int getByteLength() {
        return 128;
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public abstract /* synthetic */ int getDigestSize();

    @Override // org.spongycastle.crypto.digests.a
    public abstract /* synthetic */ byte[] getEncodedState();

    public int getEncodedStateSize() {
        return (this.f36767f * 8) + 96;
    }

    public void populateState(byte[] bArr) {
        System.arraycopy(this.f36762a, 0, bArr, 0, this.f36763b);
        org.spongycastle.util.i.intToBigEndian(this.f36763b, bArr, 8);
        org.spongycastle.util.i.longToBigEndian(this.f36764c, bArr, 12);
        org.spongycastle.util.i.longToBigEndian(this.f36765d, bArr, 20);
        org.spongycastle.util.i.longToBigEndian(this.H1, bArr, 28);
        org.spongycastle.util.i.longToBigEndian(this.H2, bArr, 36);
        org.spongycastle.util.i.longToBigEndian(this.H3, bArr, 44);
        org.spongycastle.util.i.longToBigEndian(this.H4, bArr, 52);
        org.spongycastle.util.i.longToBigEndian(this.H5, bArr, 60);
        org.spongycastle.util.i.longToBigEndian(this.H6, bArr, 68);
        org.spongycastle.util.i.longToBigEndian(this.H7, bArr, 76);
        org.spongycastle.util.i.longToBigEndian(this.H8, bArr, 84);
        org.spongycastle.util.i.intToBigEndian(this.f36767f, bArr, 92);
        for (int i10 = 0; i10 < this.f36767f; i10++) {
            org.spongycastle.util.i.longToBigEndian(this.f36766e[i10], bArr, (i10 * 8) + 96);
        }
    }

    public void processBlock() {
        g();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f36766e;
            long jD = d(jArr[i10 - 2]);
            long[] jArr2 = this.f36766e;
            jArr[i10] = jD + jArr2[i10 - 7] + c(jArr2[i10 - 15]) + this.f36766e[i10 - 16];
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
            long[] jArr3 = f36761g;
            int i13 = i12 + 1;
            long j25 = j19 + jF + jArr3[i12] + this.f36766e[i12];
            long j26 = j15 + j25;
            long j27 = jE;
            long j28 = j21;
            long j29 = j17;
            long jE2 = j25 + e(jE) + b(j27, j28, j29);
            int i14 = i12 + 2;
            long jF2 = j24 + f(j26) + a(j26, j23, j22) + jArr3[i13] + this.f36766e[i13];
            long j30 = j29 + jF2;
            long jE3 = jF2 + e(jE2) + b(jE2, j27, j28);
            int i15 = i12 + 3;
            long jF3 = j22 + f(j30) + a(j30, j26, j23) + jArr3[i14] + this.f36766e[i14];
            long j31 = j28 + jF3;
            long jE4 = jF3 + e(jE3) + b(jE3, jE2, j27);
            int i16 = i12 + 4;
            long jF4 = j23 + f(j31) + a(j31, j30, j26) + jArr3[i15] + this.f36766e[i15];
            long j32 = j27 + jF4;
            long jE5 = jF4 + e(jE4) + b(jE4, jE3, jE2);
            int i17 = i12 + 5;
            long jF5 = j26 + f(j32) + a(j32, j31, j30) + jArr3[i16] + this.f36766e[i16];
            long j33 = jE2 + jF5;
            long jE6 = jF5 + e(jE5) + b(jE5, jE4, jE3);
            int i18 = i12 + 6;
            long jF6 = j30 + f(j33) + a(j33, j32, j31) + jArr3[i17] + this.f36766e[i17];
            long j34 = jE3 + jF6;
            long jE7 = jF6 + e(jE6) + b(jE6, jE5, jE4);
            int i19 = i12 + 7;
            long jF7 = j31 + f(j34) + a(j34, j33, j32) + jArr3[i18] + this.f36766e[i18];
            long j35 = jE4 + jF7;
            long jE8 = jF7 + e(jE7) + b(jE7, jE6, jE5);
            i12 += 8;
            long jF8 = j32 + f(j35) + a(j35, j34, j33) + jArr3[i19] + this.f36766e[i19];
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
        this.f36767f = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.f36766e[i20] = 0;
        }
    }

    public void processLength(long j10, long j11) {
        if (this.f36767f > 14) {
            processBlock();
        }
        long[] jArr = this.f36766e;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    public void processWord(byte[] bArr, int i10) {
        this.f36766e[this.f36767f] = org.spongycastle.util.i.bigEndianToLong(bArr, i10);
        int i11 = this.f36767f + 1;
        this.f36767f = i11;
        if (i11 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        this.f36764c = 0L;
        this.f36765d = 0L;
        int i10 = 0;
        this.f36763b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f36762a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f36767f = 0;
        while (true) {
            long[] jArr = this.f36766e;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.spongycastle.util.h
    public abstract /* synthetic */ void reset(org.spongycastle.util.h hVar);

    public void restoreState(byte[] bArr) {
        int iBigEndianToInt = org.spongycastle.util.i.bigEndianToInt(bArr, 8);
        this.f36763b = iBigEndianToInt;
        System.arraycopy(bArr, 0, this.f36762a, 0, iBigEndianToInt);
        this.f36764c = org.spongycastle.util.i.bigEndianToLong(bArr, 12);
        this.f36765d = org.spongycastle.util.i.bigEndianToLong(bArr, 20);
        this.H1 = org.spongycastle.util.i.bigEndianToLong(bArr, 28);
        this.H2 = org.spongycastle.util.i.bigEndianToLong(bArr, 36);
        this.H3 = org.spongycastle.util.i.bigEndianToLong(bArr, 44);
        this.H4 = org.spongycastle.util.i.bigEndianToLong(bArr, 52);
        this.H5 = org.spongycastle.util.i.bigEndianToLong(bArr, 60);
        this.H6 = org.spongycastle.util.i.bigEndianToLong(bArr, 68);
        this.H7 = org.spongycastle.util.i.bigEndianToLong(bArr, 76);
        this.H8 = org.spongycastle.util.i.bigEndianToLong(bArr, 84);
        this.f36767f = org.spongycastle.util.i.bigEndianToInt(bArr, 92);
        for (int i10 = 0; i10 < this.f36767f; i10++) {
            this.f36766e[i10] = org.spongycastle.util.i.bigEndianToLong(bArr, (i10 * 8) + 96);
        }
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte b10) {
        byte[] bArr = this.f36762a;
        int i10 = this.f36763b;
        int i11 = i10 + 1;
        this.f36763b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            processWord(bArr, 0);
            this.f36763b = 0;
        }
        this.f36764c++;
    }

    public d(d dVar) {
        this.f36762a = new byte[8];
        this.f36766e = new long[80];
        copyIn(dVar);
    }

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void update(byte[] bArr, int i10, int i11) {
        while (this.f36763b != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > this.f36762a.length) {
            processWord(bArr, i10);
            byte[] bArr2 = this.f36762a;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f36764c += (long) bArr2.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
