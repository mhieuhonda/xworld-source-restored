package org.spongycastle.crypto.engines;

import il.g0;
import il.s;
import il.u;
import il.v;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.h;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.spongycastle.crypto.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f36812e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f36813f = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f36814g = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f36815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecureRandom f36816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36818d;

    @Override // org.spongycastle.crypto.a
    public int getInputBlockSize() {
        return this.f36817c ? (this.f36818d - 1) / 8 : ((this.f36818d + 7) / 8) * 2;
    }

    @Override // org.spongycastle.crypto.a
    public int getOutputBlockSize() {
        return this.f36817c ? ((this.f36818d + 7) / 8) * 2 : (this.f36818d - 1) / 8;
    }

    @Override // org.spongycastle.crypto.a
    public void init(boolean z10, h hVar) {
        if (hVar instanceof g0) {
            g0 g0Var = (g0) hVar;
            this.f36815a = (s) g0Var.getParameters();
            this.f36816b = g0Var.getRandom();
        } else {
            this.f36815a = (s) hVar;
            this.f36816b = new SecureRandom();
        }
        this.f36817c = z10;
        this.f36818d = this.f36815a.getParameters().getP().bitLength();
        if (z10) {
            if (!(this.f36815a instanceof v)) {
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
            }
        } else if (!(this.f36815a instanceof u)) {
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
        }
    }

    @Override // org.spongycastle.crypto.a
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        if (this.f36815a == null) {
            throw new IllegalStateException("ElGamal engine not initialised");
        }
        if (i11 > (this.f36817c ? (this.f36818d + 6) / 8 : getInputBlockSize())) {
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        }
        BigInteger p10 = this.f36815a.getParameters().getP();
        if (this.f36815a instanceof u) {
            int i12 = i11 / 2;
            byte[] bArr2 = new byte[i12];
            byte[] bArr3 = new byte[i12];
            System.arraycopy(bArr, i10, bArr2, 0, i12);
            System.arraycopy(bArr, i10 + i12, bArr3, 0, i12);
            return org.spongycastle.util.b.asUnsignedByteArray(new BigInteger(1, bArr2).modPow(p10.subtract(f36813f).subtract(((u) this.f36815a).getX()), p10).multiply(new BigInteger(1, bArr3)).mod(p10));
        }
        if (i10 != 0 || i11 != bArr.length) {
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr, i10, bArr4, 0, i11);
            bArr = bArr4;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(p10) >= 0) {
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        }
        v vVar = (v) this.f36815a;
        int iBitLength = p10.bitLength();
        BigInteger bigInteger2 = new BigInteger(iBitLength, this.f36816b);
        while (true) {
            if (!bigInteger2.equals(f36812e) && bigInteger2.compareTo(p10.subtract(f36814g)) <= 0) {
                break;
            }
            bigInteger2 = new BigInteger(iBitLength, this.f36816b);
        }
        BigInteger bigIntegerModPow = this.f36815a.getParameters().getG().modPow(bigInteger2, p10);
        BigInteger bigIntegerMod = bigInteger.multiply(vVar.getY().modPow(bigInteger2, p10)).mod(p10);
        byte[] byteArray = bigIntegerModPow.toByteArray();
        byte[] byteArray2 = bigIntegerMod.toByteArray();
        int outputBlockSize = getOutputBlockSize();
        byte[] bArr5 = new byte[outputBlockSize];
        int i13 = outputBlockSize / 2;
        if (byteArray.length > i13) {
            System.arraycopy(byteArray, 1, bArr5, i13 - (byteArray.length - 1), byteArray.length - 1);
        } else {
            System.arraycopy(byteArray, 0, bArr5, i13 - byteArray.length, byteArray.length);
        }
        if (byteArray2.length > i13) {
            System.arraycopy(byteArray2, 1, bArr5, outputBlockSize - (byteArray2.length - 1), byteArray2.length - 1);
            return bArr5;
        }
        System.arraycopy(byteArray2, 0, bArr5, outputBlockSize - byteArray2.length, byteArray2.length);
        return bArr5;
    }
}
