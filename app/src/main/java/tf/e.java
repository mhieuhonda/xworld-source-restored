package tf;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static org.bouncycastle.math.ec.f a(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar) {
        org.bouncycastle.math.ec.f fVarAdd;
        if (fVar.isZero()) {
            return fVar;
        }
        org.bouncycastle.math.ec.f fVarFromBigInteger = eVar.fromBigInteger(org.bouncycastle.math.ec.d.ZERO);
        Random random = new Random();
        int fieldSize = fVar.getFieldSize();
        do {
            org.bouncycastle.math.ec.f fVarFromBigInteger2 = eVar.fromBigInteger(new BigInteger(fieldSize, random));
            org.bouncycastle.math.ec.f fVarAdd2 = fVar;
            fVarAdd = fVarFromBigInteger;
            for (int i10 = 1; i10 <= fieldSize - 1; i10++) {
                org.bouncycastle.math.ec.f fVarSquare = fVarAdd2.square();
                fVarAdd = fVarAdd.square().add(fVarSquare.multiply(fVarFromBigInteger2));
                fVarAdd2 = fVarSquare.add(fVar);
            }
            if (!fVarAdd2.isZero()) {
                return null;
            }
        } while (fVarAdd.square().add(fVarAdd).isZero());
        return fVarAdd;
    }

    public static org.bouncycastle.math.ec.f b(org.bouncycastle.math.ec.f fVar) {
        org.bouncycastle.math.ec.f fVarAdd = fVar;
        for (int i10 = 1; i10 < fVar.getFieldSize(); i10++) {
            fVarAdd = fVarAdd.square().add(fVar);
        }
        return fVarAdd;
    }

    public static i decodePoint(org.bouncycastle.math.ec.e eVar, byte[] bArr) {
        org.bouncycastle.math.ec.f fVarMultiply;
        org.bouncycastle.math.ec.f fVarFromBigInteger = eVar.fromBigInteger(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        org.bouncycastle.math.ec.f fVarFromBigInteger2 = eVar.fromBigInteger(new BigInteger(1, bArr));
        if (!b(fVarFromBigInteger2).equals(eVar.getA())) {
            fVarFromBigInteger2 = fVarFromBigInteger2.addOne();
        }
        if (fVarFromBigInteger2.isZero()) {
            fVarMultiply = eVar.getB().sqrt();
        } else {
            org.bouncycastle.math.ec.f fVarA = a(eVar, fVarFromBigInteger2.square().invert().multiply(eVar.getB()).add(eVar.getA()).add(fVarFromBigInteger2));
            if (fVarA != null) {
                if (!b(fVarA).equals(fVarFromBigInteger)) {
                    fVarA = fVarA.addOne();
                }
                fVarMultiply = fVarFromBigInteger2.multiply(fVarA);
            } else {
                fVarMultiply = null;
            }
        }
        if (fVarMultiply != null) {
            return eVar.validatePoint(fVarFromBigInteger2.toBigInteger(), fVarMultiply.toBigInteger());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static byte[] encodePoint(i iVar) {
        i iVarNormalize = iVar.normalize();
        org.bouncycastle.math.ec.f affineXCoord = iVarNormalize.getAffineXCoord();
        byte[] encoded = affineXCoord.getEncoded();
        if (!affineXCoord.isZero()) {
            if (b(iVarNormalize.getAffineYCoord().divide(affineXCoord)).isOne()) {
                int length = encoded.length - 1;
                encoded[length] = (byte) (encoded[length] | 1);
                return encoded;
            }
            int length2 = encoded.length - 1;
            encoded[length2] = (byte) (encoded[length2] & 254);
        }
        return encoded;
    }
}
