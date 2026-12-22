package dg;

import eg.p0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.z;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class d extends z implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.bouncycastle.crypto.d f24214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f24216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f24217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f24218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24219g;

    public d(org.bouncycastle.crypto.d dVar) {
        super(dVar);
        this.f24214b = dVar;
        int blockSize = dVar.getBlockSize();
        this.f24215c = blockSize;
        this.f24216d = new byte[blockSize];
        this.f24217e = new byte[blockSize];
        this.f24218f = new byte[blockSize];
        this.f24219g = 0;
    }

    public static b newInstance(org.bouncycastle.crypto.d dVar) {
        return new d(dVar);
    }

    public final void a(long j10) {
        int i10 = 5;
        if (j10 >= 0) {
            long j11 = (((long) this.f24219g) + j10) / ((long) this.f24215c);
            long j12 = j11;
            if (j11 > 255) {
                while (i10 >= 1) {
                    long j13 = 1 << (i10 * 8);
                    while (j12 >= j13) {
                        g(i10);
                        j12 -= j13;
                    }
                    i10--;
                }
            }
            f((int) j12);
            this.f24219g = (int) ((j10 + ((long) this.f24219g)) - (((long) this.f24215c) * j11));
            return;
        }
        long j14 = ((-j10) - ((long) this.f24219g)) / ((long) this.f24215c);
        long j15 = j14;
        if (j14 > 255) {
            while (i10 >= 1) {
                long j16 = 1 << (i10 * 8);
                while (j15 > j16) {
                    d(i10);
                    j15 -= j16;
                }
                i10--;
            }
        }
        for (long j17 = 0; j17 != j15; j17++) {
            d(0);
        }
        int i11 = (int) (((long) this.f24219g) + j10 + (((long) this.f24215c) * j14));
        if (i11 >= 0) {
            this.f24219g = 0;
        } else {
            d(0);
            this.f24219g = this.f24215c + i11;
        }
    }

    public final void b() {
        byte[] bArr = this.f24216d;
        if (bArr.length < this.f24215c) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                if (this.f24217e[length] != this.f24216d[length]) {
                    throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                }
            }
        }
    }

    public final void c() {
        byte[] bArr = this.f24216d;
        if (bArr.length < this.f24215c && this.f24217e[bArr.length - 1] != bArr[bArr.length - 1]) {
            throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
        }
    }

    @Override // org.bouncycastle.crypto.z
    public byte calculateByte(byte b10) throws IllegalStateException, DataLengthException {
        int i10 = this.f24219g;
        if (i10 == 0) {
            c();
            this.f24214b.processBlock(this.f24217e, 0, this.f24218f, 0);
            byte[] bArr = this.f24218f;
            int i11 = this.f24219g;
            this.f24219g = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.f24218f;
        int i12 = i10 + 1;
        this.f24219g = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.f24217e.length) {
            this.f24219g = 0;
            e();
        }
        return b11;
    }

    public final void d(int i10) {
        byte b10;
        int length = this.f24217e.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            b10 = (byte) (r1[length] - 1);
            this.f24217e[length] = b10;
        } while (b10 == -1);
    }

    public final void e() {
        byte b10;
        int length = this.f24217e.length;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.f24217e;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
    }

    public final void f(int i10) {
        byte[] bArr = this.f24217e;
        byte b10 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i10);
        if (b10 == 0 || bArr[bArr.length - 1] >= b10) {
            return;
        }
        g(1);
    }

    public final void g(int i10) {
        byte b10;
        int length = this.f24217e.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.f24217e;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public String getAlgorithmName() {
        return this.f24214b.getAlgorithmName() + "/SIC";
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public int getBlockSize() {
        return this.f24214b.getBlockSize();
    }

    @Override // dg.b, org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long getPosition() {
        byte[] bArr = this.f24217e;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i10 = length - 1;
        while (i10 >= 1) {
            byte[] bArr3 = this.f24216d;
            int i11 = i10 < bArr3.length ? (bArr2[i10] & 255) - (bArr3[i10] & 255) : bArr2[i10] & 255;
            if (i11 < 0) {
                int i12 = i10 - 1;
                bArr2[i12] = (byte) (bArr2[i12] - 1);
                i11 += 256;
            }
            bArr2[i10] = (byte) i11;
            i10--;
        }
        return (n.bigEndianToLong(bArr2, length - 8) * ((long) this.f24215c)) + ((long) this.f24219g);
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void init(boolean z10, f fVar) throws IllegalArgumentException {
        if (!(fVar instanceof p0)) {
            throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
        }
        p0 p0Var = (p0) fVar;
        byte[] bArrClone = org.bouncycastle.util.a.clone(p0Var.getIV());
        this.f24216d = bArrClone;
        int i10 = this.f24215c;
        if (i10 < bArrClone.length) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.f24215c + " bytes.");
        }
        int i11 = 8 > i10 / 2 ? i10 / 2 : 8;
        if (i10 - bArrClone.length <= i11) {
            if (p0Var.getParameters() != null) {
                this.f24214b.init(true, p0Var.getParameters());
            }
            reset();
        } else {
            throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.f24215c - i11) + " bytes.");
        }
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        d dVar;
        if (this.f24219g != 0) {
            dVar = this;
            dVar.processBytes(bArr, i10, this.f24215c, bArr2, i11);
        } else {
            dVar = this;
            int i12 = dVar.f24215c;
            if (i10 + i12 > bArr.length) {
                throw new DataLengthException("input buffer too small");
            }
            if (i11 + i12 > bArr2.length) {
                throw new OutputLengthException("output buffer too short");
            }
            dVar.f24214b.processBlock(dVar.f24217e, 0, dVar.f24218f, 0);
            for (int i13 = 0; i13 < dVar.f24215c; i13++) {
                bArr2[i11 + i13] = (byte) (bArr[i10 + i13] ^ dVar.f24218f[i13]);
            }
            e();
        }
        return dVar.f24215c;
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.a0
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        byte b10;
        if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        }
        if (i12 + i11 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.f24219g;
            if (i14 == 0) {
                c();
                this.f24214b.processBlock(this.f24217e, 0, this.f24218f, 0);
                byte b11 = bArr[i10 + i13];
                byte[] bArr3 = this.f24218f;
                int i15 = this.f24219g;
                this.f24219g = i15 + 1;
                b10 = (byte) (b11 ^ bArr3[i15]);
            } else {
                byte b12 = bArr[i10 + i13];
                byte[] bArr4 = this.f24218f;
                int i16 = i14 + 1;
                this.f24219g = i16;
                b10 = (byte) (bArr4[i14] ^ b12);
                if (i16 == this.f24217e.length) {
                    this.f24219g = 0;
                    e();
                }
            }
            bArr2[i12 + i13] = b10;
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.z, org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void reset() {
        org.bouncycastle.util.a.fill(this.f24217e, (byte) 0);
        byte[] bArr = this.f24216d;
        System.arraycopy(bArr, 0, this.f24217e, 0, bArr.length);
        this.f24214b.reset();
        this.f24219g = 0;
    }

    @Override // dg.b, org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long seekTo(long j10) {
        reset();
        return skip(j10);
    }

    @Override // dg.b, org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long skip(long j10) {
        a(j10);
        b();
        this.f24214b.processBlock(this.f24217e, 0, this.f24218f, 0);
        return j10;
    }
}
