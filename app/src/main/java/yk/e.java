package yk;

import java.math.BigInteger;
import java.util.Random;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static org.spongycastle.math.ec.e a(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar) {
        org.spongycastle.math.ec.e eVarAdd;
        if (eVar.isZero()) {
            return eVar;
        }
        org.spongycastle.math.ec.e eVarFromBigInteger = dVar.fromBigInteger(org.spongycastle.math.ec.c.ZERO);
        Random random = new Random();
        int fieldSize = eVar.getFieldSize();
        do {
            org.spongycastle.math.ec.e eVarFromBigInteger2 = dVar.fromBigInteger(new BigInteger(fieldSize, random));
            org.spongycastle.math.ec.e eVarAdd2 = eVar;
            eVarAdd = eVarFromBigInteger;
            for (int i10 = 1; i10 <= fieldSize - 1; i10++) {
                org.spongycastle.math.ec.e eVarSquare = eVarAdd2.square();
                eVarAdd = eVarAdd.square().add(eVarSquare.multiply(eVarFromBigInteger2));
                eVarAdd2 = eVarSquare.add(eVar);
            }
            if (!eVarAdd2.isZero()) {
                return null;
            }
        } while (eVarAdd.square().add(eVarAdd).isZero());
        return eVarAdd;
    }

    public static org.spongycastle.math.ec.e b(org.spongycastle.math.ec.e eVar) {
        org.spongycastle.math.ec.e eVarAdd = eVar;
        for (int i10 = 1; i10 < eVar.getFieldSize(); i10++) {
            eVarAdd = eVarAdd.square().add(eVar);
        }
        return eVarAdd;
    }

    public static g decodePoint(org.spongycastle.math.ec.d dVar, byte[] bArr) {
        org.spongycastle.math.ec.e eVarMultiply;
        org.spongycastle.math.ec.e eVarFromBigInteger = dVar.fromBigInteger(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        org.spongycastle.math.ec.e eVarFromBigInteger2 = dVar.fromBigInteger(new BigInteger(1, bArr));
        if (!b(eVarFromBigInteger2).equals(dVar.getA())) {
            eVarFromBigInteger2 = eVarFromBigInteger2.addOne();
        }
        if (eVarFromBigInteger2.isZero()) {
            eVarMultiply = dVar.getB().sqrt();
        } else {
            org.spongycastle.math.ec.e eVarA = a(dVar, eVarFromBigInteger2.square().invert().multiply(dVar.getB()).add(dVar.getA()).add(eVarFromBigInteger2));
            if (eVarA != null) {
                if (!b(eVarA).equals(eVarFromBigInteger)) {
                    eVarA = eVarA.addOne();
                }
                eVarMultiply = eVarFromBigInteger2.multiply(eVarA);
            } else {
                eVarMultiply = null;
            }
        }
        if (eVarMultiply != null) {
            return dVar.validatePoint(eVarFromBigInteger2.toBigInteger(), eVarMultiply.toBigInteger());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static byte[] encodePoint(g gVar) {
        g gVarNormalize = gVar.normalize();
        org.spongycastle.math.ec.e affineXCoord = gVarNormalize.getAffineXCoord();
        byte[] encoded = affineXCoord.getEncoded();
        if (!affineXCoord.isZero()) {
            if (b(gVarNormalize.getAffineYCoord().divide(affineXCoord)).isOne()) {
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
