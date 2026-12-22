package cg;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.r;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f16737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final byte[] f16752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16754r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16755s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16756t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16757u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f16758v;

    public b() {
        this.f16738b = new byte[1];
        this.f16752p = new byte[16];
        this.f16753q = 0;
        this.f16737a = null;
    }

    public static final long a(int i10, int i11) {
        return (((long) i10) & 4294967295L) * ((long) i11);
    }

    public final void b() {
        int i10 = this.f16753q;
        if (i10 < 16) {
            this.f16752p[i10] = 1;
            for (int i11 = i10 + 1; i11 < 16; i11++) {
                this.f16752p[i11] = 0;
            }
        }
        long jLittleEndianToInt = n.littleEndianToInt(this.f16752p, 0);
        long j10 = jLittleEndianToInt & 4294967295L;
        long jLittleEndianToInt2 = ((long) n.littleEndianToInt(this.f16752p, 4)) & 4294967295L;
        long jLittleEndianToInt3 = ((long) n.littleEndianToInt(this.f16752p, 8)) & 4294967295L;
        long jLittleEndianToInt4 = 4294967295L & ((long) n.littleEndianToInt(this.f16752p, 12));
        int i12 = (int) (((long) this.f16754r) + (jLittleEndianToInt & 67108863));
        this.f16754r = i12;
        this.f16755s = (int) (((long) this.f16755s) + ((((jLittleEndianToInt2 << 32) | j10) >>> 26) & 67108863));
        this.f16756t = (int) (((long) this.f16756t) + (((jLittleEndianToInt2 | (jLittleEndianToInt3 << 32)) >>> 20) & 67108863));
        this.f16757u = (int) (((long) this.f16757u) + ((((jLittleEndianToInt4 << 32) | jLittleEndianToInt3) >>> 14) & 67108863));
        int i13 = (int) (((long) this.f16758v) + (jLittleEndianToInt4 >>> 8));
        this.f16758v = i13;
        if (this.f16753q == 16) {
            this.f16758v = i13 + 16777216;
        }
        long jA = a(i12, this.f16739c) + a(this.f16755s, this.f16747k) + a(this.f16756t, this.f16746j) + a(this.f16757u, this.f16745i) + a(this.f16758v, this.f16744h);
        long jA2 = a(this.f16754r, this.f16740d) + a(this.f16755s, this.f16739c) + a(this.f16756t, this.f16747k) + a(this.f16757u, this.f16746j) + a(this.f16758v, this.f16745i);
        long jA3 = a(this.f16754r, this.f16741e) + a(this.f16755s, this.f16740d) + a(this.f16756t, this.f16739c) + a(this.f16757u, this.f16747k) + a(this.f16758v, this.f16746j);
        long jA4 = a(this.f16754r, this.f16742f) + a(this.f16755s, this.f16741e) + a(this.f16756t, this.f16740d) + a(this.f16757u, this.f16739c) + a(this.f16758v, this.f16747k);
        long jA5 = a(this.f16754r, this.f16743g) + a(this.f16755s, this.f16742f) + a(this.f16756t, this.f16741e) + a(this.f16757u, this.f16740d) + a(this.f16758v, this.f16739c);
        long j11 = jA2 + (jA >>> 26);
        long j12 = jA3 + (j11 >>> 26);
        this.f16756t = ((int) j12) & 67108863;
        long j13 = jA4 + (j12 >>> 26);
        this.f16757u = ((int) j13) & 67108863;
        long j14 = jA5 + (j13 >>> 26);
        this.f16758v = ((int) j14) & 67108863;
        int i14 = (((int) jA) & 67108863) + (((int) (j14 >>> 26)) * 5);
        this.f16755s = (((int) j11) & 67108863) + (i14 >>> 26);
        this.f16754r = i14 & 67108863;
    }

    public final void c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
        }
        int i10 = 16;
        if (this.f16737a != null && (bArr2 == null || bArr2.length != 16)) {
            throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
        }
        int iLittleEndianToInt = n.littleEndianToInt(bArr, 0);
        int iLittleEndianToInt2 = n.littleEndianToInt(bArr, 4);
        int iLittleEndianToInt3 = n.littleEndianToInt(bArr, 8);
        int iLittleEndianToInt4 = n.littleEndianToInt(bArr, 12);
        this.f16739c = 67108863 & iLittleEndianToInt;
        int i11 = ((iLittleEndianToInt >>> 26) | (iLittleEndianToInt2 << 6)) & 67108611;
        this.f16740d = i11;
        int i12 = ((iLittleEndianToInt2 >>> 20) | (iLittleEndianToInt3 << 12)) & 67092735;
        this.f16741e = i12;
        int i13 = ((iLittleEndianToInt3 >>> 14) | (iLittleEndianToInt4 << 18)) & 66076671;
        this.f16742f = i13;
        int i14 = (iLittleEndianToInt4 >>> 8) & 1048575;
        this.f16743g = i14;
        this.f16744h = i11 * 5;
        this.f16745i = i12 * 5;
        this.f16746j = i13 * 5;
        this.f16747k = i14 * 5;
        d dVar = this.f16737a;
        if (dVar != null) {
            byte[] bArr3 = new byte[16];
            dVar.init(true, new l0(bArr, 16, 16));
            this.f16737a.processBlock(bArr2, 0, bArr3, 0);
            i10 = 0;
            bArr = bArr3;
        }
        this.f16748l = n.littleEndianToInt(bArr, i10);
        this.f16749m = n.littleEndianToInt(bArr, i10 + 4);
        this.f16750n = n.littleEndianToInt(bArr, i10 + 8);
        this.f16751o = n.littleEndianToInt(bArr, i10 + 12);
    }

    @Override // org.bouncycastle.crypto.r
    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException {
        if (i10 + 16 > bArr.length) {
            throw new OutputLengthException("Output buffer is too short.");
        }
        if (this.f16753q > 0) {
            b();
        }
        int i11 = this.f16755s;
        int i12 = this.f16754r;
        int i13 = i11 + (i12 >>> 26);
        int i14 = this.f16756t + (i13 >>> 26);
        int i15 = this.f16757u + (i14 >>> 26);
        int i16 = i14 & 67108863;
        int i17 = this.f16758v + (i15 >>> 26);
        int i18 = i15 & 67108863;
        int i19 = (i12 & 67108863) + ((i17 >>> 26) * 5);
        int i20 = i17 & 67108863;
        int i21 = (i13 & 67108863) + (i19 >>> 26);
        int i22 = i19 & 67108863;
        int i23 = i22 + 5;
        int i24 = (i23 >>> 26) + i21;
        int i25 = (i24 >>> 26) + i16;
        int i26 = (i25 >>> 26) + i18;
        int i27 = 67108863 & i26;
        int i28 = ((i26 >>> 26) + i20) - androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL;
        int i29 = (i28 >>> 31) - 1;
        int i30 = ~i29;
        int i31 = (i22 & i30) | (i23 & 67108863 & i29);
        this.f16754r = i31;
        int i32 = (i21 & i30) | (i24 & 67108863 & i29);
        this.f16755s = i32;
        int i33 = (i16 & i30) | (i25 & 67108863 & i29);
        this.f16756t = i33;
        int i34 = (i27 & i29) | (i18 & i30);
        this.f16757u = i34;
        int i35 = (i20 & i30) | (i28 & i29);
        this.f16758v = i35;
        long j10 = (((long) (i31 | (i32 << 26))) & 4294967295L) + (((long) this.f16748l) & 4294967295L);
        long j11 = (((long) ((i32 >>> 6) | (i33 << 20))) & 4294967295L) + (((long) this.f16749m) & 4294967295L);
        long j12 = (((long) ((i33 >>> 12) | (i34 << 14))) & 4294967295L) + (((long) this.f16750n) & 4294967295L);
        long j13 = (((long) ((i34 >>> 18) | (i35 << 8))) & 4294967295L) + (4294967295L & ((long) this.f16751o));
        n.intToLittleEndian((int) j10, bArr, i10);
        long j14 = j11 + (j10 >>> 32);
        n.intToLittleEndian((int) j14, bArr, i10 + 4);
        long j15 = j12 + (j14 >>> 32);
        n.intToLittleEndian((int) j15, bArr, i10 + 8);
        n.intToLittleEndian((int) (j13 + (j15 >>> 32)), bArr, i10 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.r
    public String getAlgorithmName() {
        if (this.f16737a == null) {
            return "Poly1305";
        }
        return "Poly1305-" + this.f16737a.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.r
    public int getMacSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.r
    public void init(f fVar) throws IllegalArgumentException {
        byte[] iv;
        if (this.f16737a == null) {
            iv = null;
        } else {
            if (!(fVar instanceof p0)) {
                throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
            }
            p0 p0Var = (p0) fVar;
            iv = p0Var.getIV();
            fVar = p0Var.getParameters();
        }
        if (!(fVar instanceof l0)) {
            throw new IllegalArgumentException("Poly1305 requires a key.");
        }
        c(((l0) fVar).getKey(), iv);
        reset();
    }

    @Override // org.bouncycastle.crypto.r
    public void reset() {
        this.f16753q = 0;
        this.f16758v = 0;
        this.f16757u = 0;
        this.f16756t = 0;
        this.f16755s = 0;
        this.f16754r = 0;
    }

    @Override // org.bouncycastle.crypto.r
    public void update(byte b10) throws IllegalStateException {
        byte[] bArr = this.f16738b;
        bArr[0] = b10;
        update(bArr, 0, 1);
    }

    public b(d dVar) {
        this.f16738b = new byte[1];
        this.f16752p = new byte[16];
        this.f16753q = 0;
        if (dVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("Poly1305 requires a 128 bit block cipher.");
        }
        this.f16737a = dVar;
    }

    @Override // org.bouncycastle.crypto.r
    public void update(byte[] bArr, int i10, int i11) throws IllegalStateException, DataLengthException {
        int i12 = 0;
        while (i11 > i12) {
            if (this.f16753q == 16) {
                b();
                this.f16753q = 0;
            }
            int iMin = Math.min(i11 - i12, 16 - this.f16753q);
            System.arraycopy(bArr, i12 + i10, this.f16752p, this.f16753q, iMin);
            i12 += iMin;
            this.f16753q += iMin;
        }
    }
}
