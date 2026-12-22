package org.spongycastle.math.ec;

import com.google.common.base.Ascii;
import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static g a(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        d curve = gVar.getCurve();
        g infinity = curve.getInfinity();
        g[] gVarArr = {gVar2, gVar.subtract(gVar2), gVar, gVar.add(gVar2)};
        curve.normalizeAll(gVarArr);
        g[] gVarArr2 = {gVarArr[3].negate(), gVarArr[2].negate(), gVarArr[1].negate(), gVarArr[0].negate(), infinity, gVarArr[0], gVarArr[1], gVarArr[2], gVarArr[3]};
        byte[] bArrGenerateJSF = t.generateJSF(bigInteger, bigInteger2);
        int length = bArrGenerateJSF.length;
        while (true) {
            length--;
            if (length < 0) {
                return infinity;
            }
            byte b10 = bArrGenerateJSF[length];
            infinity = infinity.twicePlus(gVarArr2[(((b10 << Ascii.CAN) >> 28) * 3) + 4 + ((b10 << Ascii.FS) >> 28)]);
        }
    }

    public static g b(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        boolean z10 = bigInteger.signum() < 0;
        boolean z11 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, t.getWindowSize(bigIntegerAbs.bitLength())));
        int iMax2 = Math.max(2, Math.min(16, t.getWindowSize(bigIntegerAbs2.bitLength())));
        s sVarPrecompute = t.precompute(gVar, iMax, true);
        s sVarPrecompute2 = t.precompute(gVar2, iMax2, true);
        return d(z10 ? sVarPrecompute.getPreCompNeg() : sVarPrecompute.getPreComp(), z10 ? sVarPrecompute.getPreComp() : sVarPrecompute.getPreCompNeg(), t.generateWindowNaf(iMax, bigIntegerAbs), z11 ? sVarPrecompute2.getPreCompNeg() : sVarPrecompute2.getPreComp(), z11 ? sVarPrecompute2.getPreComp() : sVarPrecompute2.getPreCompNeg(), t.generateWindowNaf(iMax2, bigIntegerAbs2));
    }

    public static g c(g gVar, BigInteger bigInteger, h hVar, BigInteger bigInteger2) {
        boolean z10 = bigInteger.signum() < 0;
        boolean z11 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, t.getWindowSize(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()))));
        g gVarMapPointWithPrecomp = t.mapPointWithPrecomp(gVar, iMax, true, hVar);
        s wNafPreCompInfo = t.getWNafPreCompInfo(gVar);
        s wNafPreCompInfo2 = t.getWNafPreCompInfo(gVarMapPointWithPrecomp);
        return d(z10 ? wNafPreCompInfo.getPreCompNeg() : wNafPreCompInfo.getPreComp(), z10 ? wNafPreCompInfo.getPreComp() : wNafPreCompInfo.getPreCompNeg(), t.generateWindowNaf(iMax, bigIntegerAbs), z11 ? wNafPreCompInfo2.getPreCompNeg() : wNafPreCompInfo2.getPreComp(), z11 ? wNafPreCompInfo2.getPreComp() : wNafPreCompInfo2.getPreCompNeg(), t.generateWindowNaf(iMax, bigIntegerAbs2));
    }

    public static g d(g[] gVarArr, g[] gVarArr2, byte[] bArr, g[] gVarArr3, g[] gVarArr4, byte[] bArr2) {
        g gVarAdd;
        int iMax = Math.max(bArr.length, bArr2.length);
        g infinity = gVarArr[0].getCurve().getInfinity();
        int i10 = iMax - 1;
        int i11 = 0;
        g gVarTwicePlus = infinity;
        while (i10 >= 0) {
            byte b10 = i10 < bArr.length ? bArr[i10] : (byte) 0;
            byte b11 = i10 < bArr2.length ? bArr2[i10] : (byte) 0;
            if ((b10 | b11) == 0) {
                i11++;
            } else {
                if (b10 != 0) {
                    gVarAdd = infinity.add((b10 < 0 ? gVarArr2 : gVarArr)[Math.abs((int) b10) >>> 1]);
                } else {
                    gVarAdd = infinity;
                }
                if (b11 != 0) {
                    gVarAdd = gVarAdd.add((b11 < 0 ? gVarArr4 : gVarArr3)[Math.abs((int) b11) >>> 1]);
                }
                if (i11 > 0) {
                    gVarTwicePlus = gVarTwicePlus.timesPow2(i11);
                    i11 = 0;
                }
                gVarTwicePlus = gVarTwicePlus.twicePlus(gVarAdd);
            }
            i10--;
        }
        return i11 > 0 ? gVarTwicePlus.timesPow2(i11) : gVarTwicePlus;
    }

    public static g e(g[] gVarArr, h hVar, BigInteger[] bigIntegerArr) {
        int length = gVarArr.length;
        int i10 = length << 1;
        boolean[] zArr = new boolean[i10];
        s[] sVarArr = new s[i10];
        byte[][] bArr = new byte[i10][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 << 1;
            int i13 = i12 + 1;
            BigInteger bigInteger = bigIntegerArr[i12];
            zArr[i12] = bigInteger.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr[i13];
            zArr[i13] = bigInteger2.signum() < 0;
            BigInteger bigIntegerAbs2 = bigInteger2.abs();
            int iMax = Math.max(2, Math.min(16, t.getWindowSize(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()))));
            g gVar = gVarArr[i11];
            g gVarMapPointWithPrecomp = t.mapPointWithPrecomp(gVar, iMax, true, hVar);
            sVarArr[i12] = t.getWNafPreCompInfo(gVar);
            sVarArr[i13] = t.getWNafPreCompInfo(gVarMapPointWithPrecomp);
            bArr[i12] = t.generateWindowNaf(iMax, bigIntegerAbs);
            bArr[i13] = t.generateWindowNaf(iMax, bigIntegerAbs2);
        }
        return g(zArr, sVarArr, bArr);
    }

    public static g f(g[] gVarArr, BigInteger[] bigIntegerArr) {
        int length = gVarArr.length;
        boolean[] zArr = new boolean[length];
        s[] sVarArr = new s[length];
        byte[][] bArr = new byte[length][];
        for (int i10 = 0; i10 < length; i10++) {
            BigInteger bigInteger = bigIntegerArr[i10];
            zArr[i10] = bigInteger.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            int iMax = Math.max(2, Math.min(16, t.getWindowSize(bigIntegerAbs.bitLength())));
            sVarArr[i10] = t.precompute(gVarArr[i10], iMax, true);
            bArr[i10] = t.generateWindowNaf(iMax, bigIntegerAbs);
        }
        return g(zArr, sVarArr, bArr);
    }

    public static g g(boolean[] zArr, s[] sVarArr, byte[][] bArr) {
        int length = bArr.length;
        int iMax = 0;
        for (byte[] bArr2 : bArr) {
            iMax = Math.max(iMax, bArr2.length);
        }
        g infinity = sVarArr[0].getPreComp()[0].getCurve().getInfinity();
        int i10 = iMax - 1;
        int i11 = 0;
        g gVarTwicePlus = infinity;
        while (i10 >= 0) {
            g gVarAdd = infinity;
            for (int i12 = 0; i12 < length; i12++) {
                byte[] bArr3 = bArr[i12];
                byte b10 = i10 < bArr3.length ? bArr3[i10] : (byte) 0;
                if (b10 != 0) {
                    int iAbs = Math.abs((int) b10);
                    s sVar = sVarArr[i12];
                    gVarAdd = gVarAdd.add(((b10 < 0) == zArr[i12] ? sVar.getPreComp() : sVar.getPreCompNeg())[iAbs >>> 1]);
                }
            }
            if (gVarAdd == infinity) {
                i11++;
            } else {
                if (i11 > 0) {
                    gVarTwicePlus = gVarTwicePlus.timesPow2(i11);
                    i11 = 0;
                }
                gVarTwicePlus = gVarTwicePlus.twicePlus(gVarAdd);
            }
            i10--;
        }
        return i11 > 0 ? gVarTwicePlus.timesPow2(i11) : gVarTwicePlus;
    }

    public static g h(g[] gVarArr, BigInteger[] bigIntegerArr, org.spongycastle.math.ec.endo.b bVar) {
        BigInteger order = gVarArr[0].getCurve().getOrder();
        int length = gVarArr.length;
        int i10 = length << 1;
        BigInteger[] bigIntegerArr2 = new BigInteger[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            BigInteger[] bigIntegerArrDecomposeScalar = bVar.decomposeScalar(bigIntegerArr[i12].mod(order));
            int i13 = i11 + 1;
            bigIntegerArr2[i11] = bigIntegerArrDecomposeScalar[0];
            i11 += 2;
            bigIntegerArr2[i13] = bigIntegerArrDecomposeScalar[1];
        }
        h pointMap = bVar.getPointMap();
        if (bVar.hasEfficientPointMap()) {
            return e(gVarArr, pointMap, bigIntegerArr2);
        }
        g[] gVarArr2 = new g[i10];
        int i14 = 0;
        for (g gVar : gVarArr) {
            g map = pointMap.map(gVar);
            int i15 = i14 + 1;
            gVarArr2[i14] = gVar;
            i14 += 2;
            gVarArr2[i15] = map;
        }
        return f(gVarArr2, bigIntegerArr2);
    }

    public static g importPoint(d dVar, g gVar) {
        if (dVar.equals(gVar.getCurve())) {
            return dVar.importPoint(gVar);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean isF2mCurve(d dVar) {
        return isF2mField(dVar.getField());
    }

    public static boolean isF2mField(org.spongycastle.math.field.b bVar) {
        return bVar.getDimension() > 1 && bVar.getCharacteristic().equals(c.TWO) && (bVar instanceof org.spongycastle.math.field.g);
    }

    public static boolean isFpCurve(d dVar) {
        return isFpField(dVar.getField());
    }

    public static boolean isFpField(org.spongycastle.math.field.b bVar) {
        return bVar.getDimension() == 1;
    }

    public static void montgomeryTrick(e[] eVarArr, int i10, int i11) {
        montgomeryTrick(eVarArr, i10, i11, null);
    }

    public static g referenceMultiply(g gVar, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        g infinity = gVar.getCurve().getInfinity();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                infinity = gVar;
            }
            for (int i10 = 1; i10 < iBitLength; i10++) {
                gVar = gVar.twice();
                if (bigIntegerAbs.testBit(i10)) {
                    infinity = infinity.add(gVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? infinity.negate() : infinity;
    }

    public static g shamirsTrick(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        return validatePoint(a(gVar, bigInteger, importPoint(gVar.getCurve(), gVar2), bigInteger2));
    }

    public static g sumOfMultiplies(g[] gVarArr, BigInteger[] bigIntegerArr) {
        if (gVarArr != null && bigIntegerArr != null && gVarArr.length == bigIntegerArr.length) {
            if (gVarArr.length >= 1) {
                int length = gVarArr.length;
                if (length == 1) {
                    return gVarArr[0].multiply(bigIntegerArr[0]);
                }
                if (length == 2) {
                    return sumOfTwoMultiplies(gVarArr[0], bigIntegerArr[0], gVarArr[1], bigIntegerArr[1]);
                }
                g gVar = gVarArr[0];
                d curve = gVar.getCurve();
                g[] gVarArr2 = new g[length];
                gVarArr2[0] = gVar;
                for (int i10 = 1; i10 < length; i10++) {
                    gVarArr2[i10] = importPoint(curve, gVarArr[i10]);
                }
                org.spongycastle.math.ec.endo.a endomorphism = curve.getEndomorphism();
                return endomorphism instanceof org.spongycastle.math.ec.endo.b ? validatePoint(h(gVarArr2, bigIntegerArr, (org.spongycastle.math.ec.endo.b) endomorphism)) : validatePoint(f(gVarArr2, bigIntegerArr));
            }
        }
        throw new IllegalArgumentException("point and scalar arrays should be non-null, and of equal, non-zero, length");
    }

    public static g sumOfTwoMultiplies(g gVar, BigInteger bigInteger, g gVar2, BigInteger bigInteger2) {
        d curve = gVar.getCurve();
        g gVarImportPoint = importPoint(curve, gVar2);
        if ((curve instanceof d.a) && ((d.a) curve).isKoblitz()) {
            return validatePoint(gVar.multiply(bigInteger).add(gVarImportPoint.multiply(bigInteger2)));
        }
        org.spongycastle.math.ec.endo.a endomorphism = curve.getEndomorphism();
        return endomorphism instanceof org.spongycastle.math.ec.endo.b ? validatePoint(h(new g[]{gVar, gVarImportPoint}, new BigInteger[]{bigInteger, bigInteger2}, (org.spongycastle.math.ec.endo.b) endomorphism)) : validatePoint(b(gVar, bigInteger, gVarImportPoint, bigInteger2));
    }

    public static g validatePoint(g gVar) {
        if (gVar.isValid()) {
            return gVar;
        }
        throw new IllegalArgumentException("Invalid point");
    }

    public static void montgomeryTrick(e[] eVarArr, int i10, int i11, e eVar) {
        e[] eVarArr2 = new e[i11];
        int i12 = 0;
        eVarArr2[0] = eVarArr[i10];
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i11) {
                break;
            }
            eVarArr2[i13] = eVarArr2[i12].multiply(eVarArr[i10 + i13]);
            i12 = i13;
        }
        if (eVar != null) {
            eVarArr2[i12] = eVarArr2[i12].multiply(eVar);
        }
        e eVarInvert = eVarArr2[i12].invert();
        while (i12 > 0) {
            int i14 = i12 - 1;
            int i15 = i12 + i10;
            e eVar2 = eVarArr[i15];
            eVarArr[i15] = eVarArr2[i14].multiply(eVarInvert);
            eVarInvert = eVarInvert.multiply(eVar2);
            i12 = i14;
        }
        eVarArr[i10] = eVarInvert;
    }
}
