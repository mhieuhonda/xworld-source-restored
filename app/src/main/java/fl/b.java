package fl;

import il.g0;
import java.security.SecureRandom;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.l;

/* JADX INFO: loaded from: classes7.dex */
public class b implements org.spongycastle.crypto.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f24905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.crypto.a f24906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SecureRandom f24907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24908e;

    public b(org.spongycastle.crypto.a aVar) {
        this(aVar, org.spongycastle.crypto.util.a.createSHA1(), null);
    }

    public final void a(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
    }

    public final byte[] b(byte[] bArr, int i10, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        int digestSize = this.f24905b.getDigestSize();
        byte[] bArr3 = new byte[digestSize];
        byte[] bArr4 = new byte[4];
        this.f24905b.reset();
        int i13 = 0;
        while (i13 < i12 / digestSize) {
            a(i13, bArr4);
            this.f24905b.update(bArr, i10, i11);
            this.f24905b.update(bArr4, 0, 4);
            this.f24905b.doFinal(bArr3, 0);
            System.arraycopy(bArr3, 0, bArr2, i13 * digestSize, digestSize);
            i13++;
        }
        int i14 = digestSize * i13;
        if (i14 < i12) {
            a(i13, bArr4);
            this.f24905b.update(bArr, i10, i11);
            this.f24905b.update(bArr4, 0, 4);
            this.f24905b.doFinal(bArr3, 0);
            System.arraycopy(bArr3, 0, bArr2, i14, i12 - i14);
        }
        return bArr2;
    }

    public byte[] decodeBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArrProcessBlock = this.f24906c.processBlock(bArr, i10, i11);
        int outputBlockSize = this.f24906c.getOutputBlockSize();
        byte[] bArr4 = new byte[outputBlockSize];
        System.arraycopy(bArrProcessBlock, 0, bArr4, outputBlockSize - bArrProcessBlock.length, bArrProcessBlock.length);
        byte[] bArr5 = this.f24904a;
        boolean z10 = outputBlockSize < (bArr5.length * 2) + 1;
        byte[] bArrB = b(bArr4, bArr5.length, outputBlockSize - bArr5.length, bArr5.length);
        int i12 = 0;
        while (true) {
            bArr2 = this.f24904a;
            if (i12 == bArr2.length) {
                break;
            }
            bArr4[i12] = (byte) (bArr4[i12] ^ bArrB[i12]);
            i12++;
        }
        byte[] bArrB2 = b(bArr4, 0, bArr2.length, outputBlockSize - bArr2.length);
        for (int length = this.f24904a.length; length != outputBlockSize; length++) {
            bArr4[length] = (byte) (bArr4[length] ^ bArrB2[length - this.f24904a.length]);
        }
        int i13 = 0;
        boolean z11 = false;
        while (true) {
            bArr3 = this.f24904a;
            if (i13 == bArr3.length) {
                break;
            }
            if (bArr3[i13] != bArr4[bArr3.length + i13]) {
                z11 = true;
            }
            i13++;
        }
        int i14 = outputBlockSize;
        for (int length2 = bArr3.length * 2; length2 != outputBlockSize; length2++) {
            if ((bArr4[length2] != 0) & (i14 == outputBlockSize)) {
                i14 = length2;
            }
        }
        boolean z12 = i14 > outputBlockSize + (-1);
        boolean z13 = bArr4[i14] != 1;
        int i15 = i14 + 1;
        if ((z12 | z13) || (z10 | z11)) {
            org.spongycastle.util.a.fill(bArr4, (byte) 0);
            throw new InvalidCipherTextException("data wrong");
        }
        int i16 = outputBlockSize - i15;
        byte[] bArr6 = new byte[i16];
        System.arraycopy(bArr4, i15, bArr6, 0, i16);
        return bArr6;
    }

    public byte[] encodeBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (i11 > getInputBlockSize()) {
            throw new DataLengthException("input data too long");
        }
        int inputBlockSize = getInputBlockSize() + 1 + (this.f24904a.length * 2);
        byte[] bArr2 = new byte[inputBlockSize];
        int i12 = inputBlockSize - i11;
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        bArr2[i12 - 1] = 1;
        byte[] bArr3 = this.f24904a;
        System.arraycopy(bArr3, 0, bArr2, bArr3.length, bArr3.length);
        int length = this.f24904a.length;
        byte[] bArr4 = new byte[length];
        this.f24907d.nextBytes(bArr4);
        byte[] bArrB = b(bArr4, 0, length, inputBlockSize - this.f24904a.length);
        for (int length2 = this.f24904a.length; length2 != inputBlockSize; length2++) {
            bArr2[length2] = (byte) (bArr2[length2] ^ bArrB[length2 - this.f24904a.length]);
        }
        System.arraycopy(bArr4, 0, bArr2, 0, this.f24904a.length);
        byte[] bArr5 = this.f24904a;
        byte[] bArrB2 = b(bArr2, bArr5.length, inputBlockSize - bArr5.length, bArr5.length);
        for (int i13 = 0; i13 != this.f24904a.length; i13++) {
            bArr2[i13] = (byte) (bArr2[i13] ^ bArrB2[i13]);
        }
        return this.f24906c.processBlock(bArr2, 0, inputBlockSize);
    }

    @Override // org.spongycastle.crypto.a
    public int getInputBlockSize() {
        int inputBlockSize = this.f24906c.getInputBlockSize();
        return this.f24908e ? (inputBlockSize - 1) - (this.f24904a.length * 2) : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.a
    public int getOutputBlockSize() {
        int outputBlockSize = this.f24906c.getOutputBlockSize();
        return this.f24908e ? outputBlockSize : (outputBlockSize - 1) - (this.f24904a.length * 2);
    }

    public org.spongycastle.crypto.a getUnderlyingCipher() {
        return this.f24906c;
    }

    @Override // org.spongycastle.crypto.a
    public void init(boolean z10, h hVar) {
        if (hVar instanceof g0) {
            this.f24907d = ((g0) hVar).getRandom();
        } else {
            this.f24907d = new SecureRandom();
        }
        this.f24906c.init(z10, hVar);
        this.f24908e = z10;
    }

    @Override // org.spongycastle.crypto.a
    public byte[] processBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f24908e ? encodeBlock(bArr, i10, i11) : decodeBlock(bArr, i10, i11);
    }

    public b(org.spongycastle.crypto.a aVar, l lVar) {
        this(aVar, lVar, null);
    }

    public b(org.spongycastle.crypto.a aVar, l lVar, byte[] bArr) {
        this(aVar, lVar, lVar, bArr);
    }

    public b(org.spongycastle.crypto.a aVar, l lVar, l lVar2, byte[] bArr) {
        this.f24906c = aVar;
        this.f24905b = lVar2;
        this.f24904a = new byte[lVar.getDigestSize()];
        lVar.reset();
        if (bArr != null) {
            lVar.update(bArr, 0, bArr.length);
        }
        lVar.doFinal(this.f24904a, 0);
    }
}
