package org.web3j.crypto;

import com.alphawallet.token.entity.EthereumMessage;
import eg.p;
import java.math.BigInteger;
import java.security.SignatureException;
import java.util.Arrays;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.math.ec.custom.sec.e0;
import org.bouncycastle.math.ec.k;

/* JADX INFO: loaded from: classes7.dex */
public class g {
    public static final org.bouncycastle.asn1.x9.g CURVE_PARAMS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f37288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f37289b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f37290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f37291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f37292c;

        public a(byte b10, byte[] bArr, byte[] bArr2) {
            this(new byte[]{b10}, bArr, bArr2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (Arrays.equals(this.f37290a, aVar.f37290a) && Arrays.equals(this.f37291b, aVar.f37291b)) {
                return Arrays.equals(this.f37292c, aVar.f37292c);
            }
            return false;
        }

        public byte[] getR() {
            return this.f37291b;
        }

        public byte[] getS() {
            return this.f37292c;
        }

        public byte[] getV() {
            return this.f37290a;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.f37290a) * 31) + Arrays.hashCode(this.f37291b)) * 31) + Arrays.hashCode(this.f37292c);
        }

        public a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.f37290a = bArr;
            this.f37291b = bArr2;
            this.f37292c = bArr3;
        }
    }

    static {
        org.bouncycastle.asn1.x9.g byName = ag.a.getByName("secp256k1");
        CURVE_PARAMS = byName;
        f37288a = new p(byName.getCurve(), byName.getG(), byName.getN(), byName.getH());
        f37289b = byName.getN().shiftRight(1);
    }

    public static org.bouncycastle.math.ec.i a(BigInteger bigInteger, boolean z10) {
        l lVar = new l();
        p pVar = f37288a;
        byte[] bArrIntegerToBytes = lVar.integerToBytes(bigInteger, lVar.getByteLength(pVar.getCurve()) + 1);
        bArrIntegerToBytes[0] = (byte) (z10 ? 3 : 2);
        return pVar.getCurve().decodePoint(bArrIntegerToBytes);
    }

    public static byte[] b(int i10) {
        return EthereumMessage.MESSAGE_PREFIX.concat(String.valueOf(i10)).getBytes();
    }

    public static byte[] getEthereumMessageHash(byte[] bArr) {
        byte[] bArrB = b(bArr.length);
        byte[] bArr2 = new byte[bArrB.length + bArr.length];
        System.arraycopy(bArrB, 0, bArr2, 0, bArrB.length);
        System.arraycopy(bArr, 0, bArr2, bArrB.length, bArr.length);
        return c.sha3(bArr2);
    }

    public static int getRecId(a aVar, long j10) {
        BigInteger bigInt = um.j.toBigInt(aVar.getV());
        BigInteger bigIntegerValueOf = BigInteger.valueOf(27L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(28L);
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(35L);
        if (bigInt.equals(bigIntegerValueOf) || bigInt.equals(bigIntegerValueOf2)) {
            return bigInt.subtract(bigIntegerValueOf).intValue();
        }
        if (bigInt.compareTo(bigIntegerValueOf3) > 0) {
            return bigInt.subtract(BigInteger.valueOf(j10).multiply(org.bouncycastle.util.b.TWO)).add(bigIntegerValueOf3).intValue();
        }
        throw new RuntimeException(String.format("Unsupported format exception", bigInt));
    }

    public static byte[] getVFromRecId(int i10) {
        return new byte[]{(byte) (i10 + 27)};
    }

    public static BigInteger publicFromPoint(byte[] bArr) {
        return new BigInteger(1, Arrays.copyOfRange(bArr, 1, bArr.length));
    }

    public static BigInteger publicKeyFromPrivate(BigInteger bigInteger) {
        byte[] encoded = publicPointFromPrivate(bigInteger).getEncoded(false);
        return new BigInteger(1, Arrays.copyOfRange(encoded, 1, encoded.length));
    }

    public static org.bouncycastle.math.ec.i publicPointFromPrivate(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        p pVar = f37288a;
        if (iBitLength > pVar.getN().bitLength()) {
            bigInteger = bigInteger.mod(pVar.getN());
        }
        return new k().multiply(pVar.getG(), bigInteger);
    }

    public static BigInteger recoverFromSignature(int i10, org.web3j.crypto.a aVar, byte[] bArr) {
        um.a.verifyPrecondition(i10 >= 0, "recId must be positive");
        um.a.verifyPrecondition(aVar.f37280r.signum() >= 0, "r must be positive");
        um.a.verifyPrecondition(aVar.f37281s.signum() >= 0, "s must be positive");
        um.a.verifyPrecondition(bArr != null, "message cannot be null");
        p pVar = f37288a;
        BigInteger n10 = pVar.getN();
        BigInteger bigIntegerAdd = aVar.f37280r.add(BigInteger.valueOf(((long) i10) / 2).multiply(n10));
        if (bigIntegerAdd.compareTo(e0.f35592q) >= 0) {
            return null;
        }
        org.bouncycastle.math.ec.i iVarA = a(bigIntegerAdd, (i10 & 1) == 1);
        if (!iVarA.multiply(n10).isInfinity()) {
            return null;
        }
        BigInteger bigIntegerMod = BigInteger.ZERO.subtract(new BigInteger(1, bArr)).mod(n10);
        BigInteger bigIntegerModInverse = aVar.f37280r.modInverse(n10);
        byte[] encoded = org.bouncycastle.math.ec.c.sumOfTwoMultiplies(pVar.getG(), bigIntegerModInverse.multiply(bigIntegerMod).mod(n10), iVarA, bigIntegerModInverse.multiply(aVar.f37281s).mod(n10)).getEncoded(false);
        return new BigInteger(1, Arrays.copyOfRange(encoded, 1, encoded.length));
    }

    public static a signMessage(byte[] bArr, b bVar) {
        return signMessage(bArr, bVar, true);
    }

    public static a signPrefixedMessage(byte[] bArr, b bVar) {
        return signMessage(getEthereumMessageHash(bArr), bVar, false);
    }

    public static BigInteger signedMessageHashToKey(byte[] bArr, a aVar) throws SignatureException {
        byte[] r10 = aVar.getR();
        byte[] s10 = aVar.getS();
        um.a.verifyPrecondition(r10 != null && r10.length == 32, "r must be 32 bytes");
        um.a.verifyPrecondition(s10 != null && s10.length == 32, "s must be 32 bytes");
        int i10 = aVar.getV()[0] & 255;
        if (i10 < 27 || i10 > 34) {
            throw new SignatureException("Header byte out of range: " + i10);
        }
        BigInteger bigIntegerRecoverFromSignature = recoverFromSignature(i10 - 27, new org.web3j.crypto.a(new BigInteger(1, aVar.getR()), new BigInteger(1, aVar.getS())), bArr);
        if (bigIntegerRecoverFromSignature != null) {
            return bigIntegerRecoverFromSignature;
        }
        throw new SignatureException("Could not recover public key from signature");
    }

    public static BigInteger signedMessageToKey(byte[] bArr, a aVar) throws SignatureException {
        return signedMessageHashToKey(c.sha3(bArr), aVar);
    }

    public static BigInteger signedPrefixedMessageToKey(byte[] bArr, a aVar) throws SignatureException {
        return signedMessageHashToKey(getEthereumMessageHash(bArr), aVar);
    }

    public static a signMessage(byte[] bArr, b bVar, boolean z10) {
        BigInteger publicKey = bVar.getPublicKey();
        if (z10) {
            bArr = c.sha3(bArr);
        }
        org.web3j.crypto.a aVarSign = bVar.sign(bArr);
        int i10 = 0;
        while (true) {
            if (i10 >= 4) {
                i10 = -1;
                break;
            }
            BigInteger bigIntegerRecoverFromSignature = recoverFromSignature(i10, aVarSign, bArr);
            if (bigIntegerRecoverFromSignature != null && bigIntegerRecoverFromSignature.equals(publicKey)) {
                break;
            }
            i10++;
        }
        if (i10 != -1) {
            return new a(new byte[]{(byte) (i10 + 27)}, um.j.toBytesPadded(aVarSign.f37280r, 32), um.j.toBytesPadded(aVarSign.f37281s, 32));
        }
        throw new RuntimeException("Could not construct a recoverable key. Are your credentials valid?");
    }
}
