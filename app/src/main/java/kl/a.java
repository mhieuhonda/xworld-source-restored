package kl;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import il.c0;
import org.msgpack.core.c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f30197i = org.spongycastle.util.encoders.d.decode("000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jl.c f30198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f30202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f30203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f30204g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30205h;

    public a(org.spongycastle.crypto.e eVar, int i10, int i11, jl.c cVar, byte[] bArr, byte[] bArr2) {
        this.f30205h = false;
        this.f30198a = cVar;
        this.f30199b = i10;
        this.f30201d = i11;
        this.f30200c = (eVar.getBlockSize() * 8) + i10;
        this.f30205h = h(eVar);
        if (i11 > 256) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (g(eVar, i10) < i11) {
            throw new IllegalArgumentException("Requested security strength is not supported by block cipher and key size");
        }
        if (cVar.entropySize() < i11) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        b(f(), bArr2, bArr);
    }

    public final byte[] a(byte[] bArr, int i10) {
        throw null;
    }

    public final void b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        a(org.spongycastle.util.a.concatenate(bArr, bArr2, bArr3), this.f30200c);
        throw null;
    }

    public final void c(byte[] bArr) {
        d(a(org.spongycastle.util.a.concatenate(f(), bArr), this.f30200c), this.f30202e, this.f30203f);
        this.f30204g = 1L;
    }

    public final void d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr.length];
        throw null;
    }

    public byte[] e(byte[] bArr) {
        if (!this.f30205h) {
            return bArr;
        }
        byte[] bArr2 = new byte[24];
        i(bArr, 0, bArr2, 0);
        i(bArr, 7, bArr2, 8);
        i(bArr, 14, bArr2, 16);
        return bArr2;
    }

    public final byte[] f() {
        byte[] entropy = this.f30198a.getEntropy();
        if (entropy.length >= (this.f30201d + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final int g(org.spongycastle.crypto.e eVar, int i10) {
        if (h(eVar) && i10 == 168) {
            return 112;
        }
        if (eVar.getAlgorithmName().equals(BouncyCastleKeyManagementRepository.AES)) {
            return i10;
        }
        return -1;
    }

    @Override // kl.d
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        if (this.f30205h) {
            if (this.f30204g > IjkMediaMeta.AV_CH_WIDE_LEFT) {
                return -1;
            }
            if (e.d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (this.f30204g > 140737488355328L) {
                return -1;
            }
            if (e.d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10) {
            c(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            d(a(bArr2, this.f30200c), this.f30202e, this.f30203f);
        } else {
            byte[] bArr3 = new byte[this.f30200c];
        }
        byte[] bArr4 = new byte[this.f30203f.length];
        new c0(e(this.f30202e));
        throw null;
    }

    @Override // kl.d
    public int getBlockSize() {
        return this.f30203f.length * 8;
    }

    public final boolean h(org.spongycastle.crypto.e eVar) {
        return eVar.getAlgorithmName().equals("DESede") || eVar.getAlgorithmName().equals("TDEA");
    }

    public final void i(byte[] bArr, int i10, byte[] bArr2, int i11) {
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

    @Override // kl.d
    public void reseed(byte[] bArr) {
        c(bArr);
    }
}
