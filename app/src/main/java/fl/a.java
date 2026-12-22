package fl;

import com.google.common.base.Ascii;
import il.g0;
import il.i0;
import java.math.BigInteger;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.h;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.spongycastle.crypto.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f24895f = BigInteger.valueOf(16);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f24896g = BigInteger.valueOf(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static byte[] f24897h = {Ascii.SO, 3, 5, 8, 9, 4, 2, Ascii.SI, 0, Ascii.CR, Ascii.VT, 6, 7, 10, Ascii.FF, 1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static byte[] f24898i = {8, Ascii.SI, 6, 1, 5, 2, Ascii.VT, Ascii.FF, 3, 4, Ascii.CR, 10, Ascii.SO, 9, 0, 7};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.crypto.a f24899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24902d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f24903e;

    public a(org.spongycastle.crypto.a aVar) {
        this.f24899a = aVar;
    }

    public static byte[] a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    private byte[] b(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArrProcessBlock = this.f24899a.processBlock(bArr, i10, i11);
        int i12 = (this.f24901c + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, bArrProcessBlock);
        BigInteger bigInteger2 = f24895f;
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = f24896g;
        if (!bigIntegerMod.equals(bigInteger3)) {
            if (!this.f24903e.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                throw new InvalidCipherTextException("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
            bigInteger = this.f24903e.subtract(bigInteger);
        }
        byte[] bArrA = a(bigInteger);
        if ((bArrA[bArrA.length - 1] & Ascii.SI) != 6) {
            throw new InvalidCipherTextException("invalid forcing byte in block");
        }
        bArrA[bArrA.length - 1] = (byte) (((bArrA[bArrA.length - 1] & 255) >>> 4) | (f24898i[(bArrA[bArrA.length - 2] & 255) >> 4] << 4));
        byte[] bArr2 = f24897h;
        byte b10 = bArrA[1];
        byte b11 = (byte) (bArr2[b10 & Ascii.SI] | (bArr2[(b10 & 255) >>> 4] << 4));
        bArrA[0] = b11;
        int i13 = 1;
        int i14 = 0;
        boolean z10 = false;
        for (int length = bArrA.length - 1; length >= bArrA.length - (i12 * 2); length -= 2) {
            byte[] bArr3 = f24897h;
            byte b12 = bArrA[length];
            int i15 = bArr3[b12 & Ascii.SI] | (bArr3[(b12 & 255) >>> 4] << 4);
            int i16 = length - 1;
            byte b13 = bArrA[i16];
            if (((b13 ^ i15) & 255) != 0) {
                if (z10) {
                    throw new InvalidCipherTextException("invalid tsums in block");
                }
                i13 = (b13 ^ i15) & 255;
                z10 = true;
                i14 = i16;
            }
        }
        bArrA[i14] = 0;
        int length2 = (bArrA.length - i14) / 2;
        byte[] bArr4 = new byte[length2];
        for (int i17 = 0; i17 < length2; i17++) {
            bArr4[i17] = bArrA[(i17 * 2) + i14 + 1];
        }
        this.f24902d = i13 - 1;
        return bArr4;
    }

    private byte[] c(byte[] bArr, int i10, int i11) {
        int i12 = this.f24901c;
        int i13 = (i12 + 7) / 8;
        byte[] bArr2 = new byte[i13];
        int i14 = 1;
        int i15 = this.f24902d + 1;
        int i16 = (i12 + 13) / 16;
        int i17 = 0;
        while (i17 < i16) {
            if (i17 > i16 - i11) {
                int i18 = i16 - i17;
                System.arraycopy(bArr, (i10 + i11) - i18, bArr2, i13 - i16, i18);
            } else {
                System.arraycopy(bArr, i10, bArr2, i13 - (i17 + i11), i11);
            }
            i17 += i11;
        }
        for (int i19 = i13 - (i16 * 2); i19 != i13; i19 += 2) {
            byte b10 = bArr2[(i13 - i16) + (i19 / 2)];
            byte[] bArr3 = f24897h;
            bArr2[i19] = (byte) (bArr3[b10 & Ascii.SI] | (bArr3[(b10 & 255) >>> 4] << 4));
            bArr2[i19 + 1] = b10;
        }
        int i20 = i13 - (i11 * 2);
        bArr2[i20] = (byte) (bArr2[i20] ^ i15);
        int i21 = i13 - 1;
        bArr2[i21] = (byte) ((bArr2[i21] << 4) | 6);
        int i22 = 8 - ((this.f24901c - 1) % 8);
        if (i22 != 8) {
            byte b11 = (byte) (bArr2[0] & (255 >>> i22));
            bArr2[0] = b11;
            bArr2[0] = (byte) ((128 >>> i22) | b11);
            i14 = 0;
        } else {
            bArr2[0] = 0;
            bArr2[1] = (byte) (bArr2[1] | 128);
        }
        return this.f24899a.processBlock(bArr2, i14, i13 - i14);
    }

    @Override // org.spongycastle.crypto.a
    public int getInputBlockSize() {
        int inputBlockSize = this.f24899a.getInputBlockSize();
        return this.f24900b ? (inputBlockSize + 1) / 2 : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.a
    public int getOutputBlockSize() {
        int outputBlockSize = this.f24899a.getOutputBlockSize();
        return this.f24900b ? outputBlockSize : (outputBlockSize + 1) / 2;
    }

    public int getPadBits() {
        return this.f24902d;
    }

    public org.spongycastle.crypto.a getUnderlyingCipher() {
        return this.f24899a;
    }

    @Override // org.spongycastle.crypto.a
    public void init(boolean z10, h hVar) {
        i0 i0Var = hVar instanceof g0 ? (i0) ((g0) hVar).getParameters() : (i0) hVar;
        this.f24899a.init(z10, hVar);
        BigInteger modulus = i0Var.getModulus();
        this.f24903e = modulus;
        this.f24901c = modulus.bitLength();
        this.f24900b = z10;
    }

    @Override // org.spongycastle.crypto.a
    public byte[] processBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f24900b ? c(bArr, i10, i11) : b(bArr, i10, i11);
    }

    public void setPadBits(int i10) {
        if (i10 > 7) {
            throw new IllegalArgumentException("padBits > 7");
        }
        this.f24902d = i10;
    }
}
