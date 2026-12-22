package gg;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import eg.l0;
import org.msgpack.core.c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f25253j = org.bouncycastle.util.encoders.d.decodeStrict("000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fg.c f25254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.crypto.d f25255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f25260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25261h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25262i;

    public a(org.bouncycastle.crypto.d dVar, int i10, int i11, fg.c cVar, byte[] bArr, byte[] bArr2) {
        this.f25262i = false;
        this.f25254a = cVar;
        this.f25255b = dVar;
        this.f25256c = i10;
        this.f25258e = i11;
        this.f25257d = (dVar.getBlockSize() * 8) + i10;
        this.f25262i = k(dVar);
        if (i11 > 256) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (j(dVar, i10) < i11) {
            throw new IllegalArgumentException("Requested security strength is not supported by block cipher and key size");
        }
        if (cVar.entropySize() < i11) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        c(i(), bArr2, bArr);
    }

    public final void a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int blockSize = this.f25255b.getBlockSize();
        byte[] bArr5 = new byte[blockSize];
        int length = bArr4.length / blockSize;
        byte[] bArr6 = new byte[blockSize];
        this.f25255b.init(true, new l0(h(bArr2)));
        this.f25255b.processBlock(bArr3, 0, bArr5, 0);
        for (int i10 = 0; i10 < length; i10++) {
            org.bouncycastle.util.c.xor(blockSize, bArr5, 0, bArr4, i10 * blockSize, bArr6, 0);
            this.f25255b.processBlock(bArr6, 0, bArr5, 0);
        }
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
    }

    public final byte[] b(byte[] bArr, int i10) {
        int blockSize = this.f25255b.getBlockSize();
        int length = bArr.length;
        int i11 = i10 / 8;
        byte[] bArr2 = new byte[((((length + 9) + blockSize) - 1) / blockSize) * blockSize];
        g(bArr2, length, 0);
        g(bArr2, i11, 4);
        System.arraycopy(bArr, 0, bArr2, 8, length);
        bArr2[length + 8] = -128;
        int i12 = this.f25256c;
        int i13 = (i12 / 8) + blockSize;
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = new byte[blockSize];
        byte[] bArr5 = new byte[blockSize];
        int i14 = i12 / 8;
        byte[] bArr6 = new byte[i14];
        System.arraycopy(f25253j, 0, bArr6, 0, i14);
        int i15 = 0;
        while (true) {
            int i16 = i15 * blockSize;
            if (i16 * 8 >= this.f25256c + (blockSize * 8)) {
                break;
            }
            g(bArr5, i15, 0);
            a(bArr4, bArr6, bArr5, bArr2);
            int i17 = i13 - i16;
            if (i17 > blockSize) {
                i17 = blockSize;
            }
            System.arraycopy(bArr4, 0, bArr3, i16, i17);
            i15++;
        }
        byte[] bArr7 = new byte[blockSize];
        System.arraycopy(bArr3, 0, bArr6, 0, i14);
        System.arraycopy(bArr3, i14, bArr7, 0, blockSize);
        byte[] bArr8 = new byte[i11];
        this.f25255b.init(true, new l0(h(bArr6)));
        int i18 = 0;
        while (true) {
            int i19 = i18 * blockSize;
            if (i19 >= i11) {
                return bArr8;
            }
            this.f25255b.processBlock(bArr7, 0, bArr7, 0);
            int i20 = i11 - i19;
            if (i20 > blockSize) {
                i20 = blockSize;
            }
            System.arraycopy(bArr7, 0, bArr8, i19, i20);
            i18++;
        }
    }

    public final void c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrB = b(org.bouncycastle.util.a.concatenate(bArr, bArr2, bArr3), this.f25257d);
        int blockSize = this.f25255b.getBlockSize();
        byte[] bArr4 = new byte[(this.f25256c + 7) / 8];
        this.f25259f = bArr4;
        byte[] bArr5 = new byte[blockSize];
        this.f25260g = bArr5;
        e(bArrB, bArr4, bArr5);
        this.f25261h = 1L;
    }

    public final void d(byte[] bArr) {
        e(b(org.bouncycastle.util.a.concatenate(i(), bArr), this.f25257d), this.f25259f, this.f25260g);
        this.f25261h = 1L;
    }

    public final void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int length = bArr.length;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[this.f25255b.getBlockSize()];
        int blockSize = this.f25255b.getBlockSize();
        this.f25255b.init(true, new l0(h(bArr2)));
        int i10 = 0;
        while (true) {
            int i11 = i10 * blockSize;
            if (i11 >= bArr.length) {
                org.bouncycastle.util.c.xorTo(bArr.length, bArr, bArr4);
                System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
                System.arraycopy(bArr4, bArr2.length, bArr3, 0, bArr3.length);
                return;
            } else {
                f(bArr3);
                this.f25255b.processBlock(bArr3, 0, bArr5, 0);
                int i12 = length - i11;
                if (i12 > blockSize) {
                    i12 = blockSize;
                }
                System.arraycopy(bArr5, 0, bArr4, i11, i12);
                i10++;
            }
        }
    }

    public final void f(byte[] bArr) {
        int i10 = 1;
        for (int i11 = 1; i11 <= bArr.length; i11++) {
            int i12 = (bArr[bArr.length - i11] & 255) + i10;
            i10 = i12 > 255 ? 1 : 0;
            bArr[bArr.length - i11] = (byte) i12;
        }
    }

    public final void g(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    @Override // gg.d
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        byte[] bArrB;
        boolean z11 = this.f25262i;
        long j10 = this.f25261h;
        if (z11) {
            if (j10 > IjkMediaMeta.AV_CH_WIDE_LEFT) {
                return -1;
            }
            if (e.d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (j10 > 140737488355328L) {
                return -1;
            }
            if (e.d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10) {
            d(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            bArrB = b(bArr2, this.f25257d);
            e(bArrB, this.f25259f, this.f25260g);
        } else {
            bArrB = new byte[this.f25257d / 8];
        }
        int length = this.f25260g.length;
        byte[] bArr3 = new byte[length];
        this.f25255b.init(true, new l0(h(this.f25259f)));
        for (int i10 = 0; i10 <= bArr.length / length; i10++) {
            int i11 = i10 * length;
            int length2 = bArr.length - i11 > length ? length : bArr.length - (this.f25260g.length * i10);
            if (length2 != 0) {
                f(this.f25260g);
                this.f25255b.processBlock(this.f25260g, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i11, length2);
            }
        }
        e(bArrB, this.f25259f, this.f25260g);
        this.f25261h++;
        return bArr.length * 8;
    }

    @Override // gg.d
    public int getBlockSize() {
        return this.f25260g.length * 8;
    }

    public byte[] h(byte[] bArr) {
        if (!this.f25262i) {
            return bArr;
        }
        byte[] bArr2 = new byte[24];
        l(bArr, 0, bArr2, 0);
        l(bArr, 7, bArr2, 8);
        l(bArr, 14, bArr2, 16);
        return bArr2;
    }

    public final byte[] i() {
        byte[] entropy = this.f25254a.getEntropy();
        if (entropy.length >= (this.f25258e + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final int j(org.bouncycastle.crypto.d dVar, int i10) {
        if (k(dVar) && i10 == 168) {
            return 112;
        }
        if (dVar.getAlgorithmName().equals(BouncyCastleKeyManagementRepository.AES)) {
            return i10;
        }
        return -1;
    }

    public final boolean k(org.bouncycastle.crypto.d dVar) {
        return dVar.getAlgorithmName().equals("DESede") || dVar.getAlgorithmName().equals("TDEA");
    }

    public final void l(byte[] bArr, int i10, byte[] bArr2, int i11) {
        bArr2[i11] = (byte) (bArr[i10] & 254);
        int i12 = i10 + 1;
        bArr2[i11 + 1] = (byte) ((bArr[i10] << 7) | ((bArr[i12] & 252) >>> 1));
        int i13 = bArr[i12] << 6;
        int i14 = i10 + 2;
        bArr2[i11 + 2] = (byte) (i13 | ((bArr[i14] & 248) >>> 2));
        int i15 = bArr[i14] << 5;
        int i16 = i10 + 3;
        bArr2[i11 + 3] = (byte) (i15 | ((bArr[i16] & 240) >>> 3));
        int i17 = bArr[i16] << 4;
        int i18 = i10 + 4;
        bArr2[i11 + 4] = (byte) (i17 | ((bArr[i18] & c.a.NEGFIXINT_PREFIX) >>> 4));
        int i19 = bArr[i18] << 3;
        int i20 = i10 + 5;
        bArr2[i11 + 5] = (byte) (i19 | ((bArr[i20] & c.a.NIL) >>> 5));
        int i21 = i10 + 6;
        bArr2[i11 + 6] = (byte) ((bArr[i20] << 2) | ((bArr[i21] & 128) >>> 6));
        int i22 = i11 + 7;
        bArr2[i22] = (byte) (bArr[i21] << 1);
        while (i11 <= i22) {
            byte b10 = bArr2[i11];
            bArr2[i11] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
            i11++;
        }
    }

    @Override // gg.d
    public void reseed(byte[] bArr) {
        d(bArr);
    }
}
