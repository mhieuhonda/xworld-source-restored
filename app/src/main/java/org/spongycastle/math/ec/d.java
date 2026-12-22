package org.spongycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;
import java.util.Random;
import org.spongycastle.math.ec.e;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final int COORD_AFFINE = 0;
    public static final int COORD_HOMOGENEOUS = 1;
    public static final int COORD_JACOBIAN = 2;
    public static final int COORD_JACOBIAN_CHUDNOVSKY = 3;
    public static final int COORD_JACOBIAN_MODIFIED = 4;
    public static final int COORD_LAMBDA_AFFINE = 5;
    public static final int COORD_LAMBDA_PROJECTIVE = 6;
    public static final int COORD_SKEWED = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected org.spongycastle.math.ec.e f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected org.spongycastle.math.ec.e f37046b;
    protected BigInteger cofactor;
    protected org.spongycastle.math.field.b field;
    protected BigInteger order;
    protected int coord = 0;
    protected org.spongycastle.math.ec.endo.a endomorphism = null;
    protected f multiplier = null;

    public static abstract class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger[] f37047c;

        public a(int i10, int i11, int i12, int i13) {
            super(a(i10, i11, i12, i13));
            this.f37047c = null;
        }

        public static org.spongycastle.math.field.b a(int i10, int i11, int i12, int i13) {
            if (i11 == 0) {
                throw new IllegalArgumentException("k1 must be > 0");
            }
            if (i12 == 0) {
                if (i13 == 0) {
                    return org.spongycastle.math.field.c.getBinaryExtensionField(new int[]{0, i11, i10});
                }
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            }
            if (i12 <= i11) {
                throw new IllegalArgumentException("k2 must be > k1");
            }
            if (i13 > i12) {
                return org.spongycastle.math.field.c.getBinaryExtensionField(new int[]{0, i11, i12, i13, i10});
            }
            throw new IllegalArgumentException("k3 must be > k2");
        }

        public static BigInteger inverse(int i10, int[] iArr, BigInteger bigInteger) {
            return new m(bigInteger).modInverse(i10, iArr).toBigInteger();
        }

        public synchronized BigInteger[] b() {
            try {
                if (this.f37047c == null) {
                    this.f37047c = q.getSi(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f37047c;
        }

        public final org.spongycastle.math.ec.e c(org.spongycastle.math.ec.e eVar) {
            org.spongycastle.math.ec.e eVarAdd;
            if (eVar.isZero()) {
                return eVar;
            }
            org.spongycastle.math.ec.e eVarFromBigInteger = fromBigInteger(org.spongycastle.math.ec.c.ZERO);
            int fieldSize = getFieldSize();
            Random random = new Random();
            do {
                org.spongycastle.math.ec.e eVarFromBigInteger2 = fromBigInteger(new BigInteger(fieldSize, random));
                org.spongycastle.math.ec.e eVarAdd2 = eVar;
                eVarAdd = eVarFromBigInteger;
                for (int i10 = 1; i10 < fieldSize; i10++) {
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

        @Override // org.spongycastle.math.ec.d
        public g createPoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z10) {
            org.spongycastle.math.ec.e eVarFromBigInteger = fromBigInteger(bigInteger);
            org.spongycastle.math.ec.e eVarFromBigInteger2 = fromBigInteger(bigInteger2);
            int coordinateSystem = getCoordinateSystem();
            if (coordinateSystem == 5 || coordinateSystem == 6) {
                if (!eVarFromBigInteger.isZero()) {
                    eVarFromBigInteger2 = eVarFromBigInteger2.divide(eVarFromBigInteger).add(eVarFromBigInteger);
                } else if (!eVarFromBigInteger2.square().equals(getB())) {
                    throw new IllegalArgumentException();
                }
            }
            return createRawPoint(eVarFromBigInteger, eVarFromBigInteger2, z10);
        }

        @Override // org.spongycastle.math.ec.d
        public g decompressPoint(int i10, BigInteger bigInteger) {
            org.spongycastle.math.ec.e eVarAdd;
            org.spongycastle.math.ec.e eVarFromBigInteger = fromBigInteger(bigInteger);
            if (eVarFromBigInteger.isZero()) {
                eVarAdd = getB().sqrt();
            } else {
                org.spongycastle.math.ec.e eVarC = c(eVarFromBigInteger.square().invert().multiply(getB()).add(getA()).add(eVarFromBigInteger));
                if (eVarC != null) {
                    if (eVarC.testBitZero() != (i10 == 1)) {
                        eVarC = eVarC.addOne();
                    }
                    int coordinateSystem = getCoordinateSystem();
                    eVarAdd = (coordinateSystem == 5 || coordinateSystem == 6) ? eVarC.add(eVarFromBigInteger) : eVarC.multiply(eVarFromBigInteger);
                } else {
                    eVarAdd = null;
                }
            }
            if (eVarAdd != null) {
                return createRawPoint(eVarFromBigInteger, eVarAdd, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        public boolean isKoblitz() {
            if (this.order == null || this.cofactor == null || !this.f37046b.isOne()) {
                return false;
            }
            return this.f37045a.isZero() || this.f37045a.isOne();
        }

        @Override // org.spongycastle.math.ec.d
        public boolean isValidFieldElement(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= getFieldSize();
        }
    }

    public static abstract class b extends d {
        public b(BigInteger bigInteger) {
            super(org.spongycastle.math.field.c.getPrimeField(bigInteger));
        }

        @Override // org.spongycastle.math.ec.d
        public g decompressPoint(int i10, BigInteger bigInteger) {
            org.spongycastle.math.ec.e eVarFromBigInteger = fromBigInteger(bigInteger);
            org.spongycastle.math.ec.e eVarSqrt = eVarFromBigInteger.square().add(this.f37045a).multiply(eVarFromBigInteger).add(this.f37046b).sqrt();
            if (eVarSqrt == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (eVarSqrt.testBitZero() != (i10 == 1)) {
                eVarSqrt = eVarSqrt.negate();
            }
            return createRawPoint(eVarFromBigInteger, eVarSqrt, true);
        }

        @Override // org.spongycastle.math.ec.d
        public boolean isValidFieldElement(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(getField().getCharacteristic()) < 0;
        }
    }

    public class c {
        protected int coord;
        protected org.spongycastle.math.ec.endo.a endomorphism;
        protected f multiplier;

        public c(int i10, org.spongycastle.math.ec.endo.a aVar, f fVar) {
            this.coord = i10;
            this.endomorphism = aVar;
            this.multiplier = fVar;
        }

        public d create() {
            if (!d.this.supportsCoordinateSystem(this.coord)) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            d dVarCloneCurve = d.this.cloneCurve();
            if (dVarCloneCurve == d.this) {
                throw new IllegalStateException("implementation returned current curve");
            }
            synchronized (dVarCloneCurve) {
                dVarCloneCurve.coord = this.coord;
                dVarCloneCurve.endomorphism = this.endomorphism;
                dVarCloneCurve.multiplier = this.multiplier;
            }
            return dVarCloneCurve;
        }

        public c setCoordinateSystem(int i10) {
            this.coord = i10;
            return this;
        }

        public c setEndomorphism(org.spongycastle.math.ec.endo.a aVar) {
            this.endomorphism = aVar;
            return this;
        }

        public c setMultiplier(f fVar) {
            this.multiplier = fVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: org.spongycastle.math.ec.d$d, reason: collision with other inner class name */
    public static class C0518d extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37052g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public g.c f37053h;

        public C0518d(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        @Override // org.spongycastle.math.ec.d
        public d cloneCurve() {
            return new C0518d(this.f37049d, this.f37050e, this.f37051f, this.f37052g, this.f37045a, this.f37046b, this.order, this.cofactor);
        }

        @Override // org.spongycastle.math.ec.d
        public f createDefaultMultiplier() {
            return isKoblitz() ? new u() : super.createDefaultMultiplier();
        }

        @Override // org.spongycastle.math.ec.d
        public g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
            return new g.c(this, eVar, eVar2, z10);
        }

        @Override // org.spongycastle.math.ec.d
        public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
            return new e.a(this.f37049d, this.f37050e, this.f37051f, this.f37052g, bigInteger);
        }

        @Override // org.spongycastle.math.ec.d
        public int getFieldSize() {
            return this.f37049d;
        }

        public BigInteger getH() {
            return this.cofactor;
        }

        @Override // org.spongycastle.math.ec.d
        public g getInfinity() {
            return this.f37053h;
        }

        public int getK1() {
            return this.f37050e;
        }

        public int getK2() {
            return this.f37051f;
        }

        public int getK3() {
            return this.f37052g;
        }

        public int getM() {
            return this.f37049d;
        }

        public BigInteger getN() {
            return this.order;
        }

        public boolean isTrinomial() {
            return this.f37051f == 0 && this.f37052g == 0;
        }

        @Override // org.spongycastle.math.ec.d
        public boolean supportsCoordinateSystem(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 6;
        }

        public C0518d(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        @Override // org.spongycastle.math.ec.d
        public g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
            return new g.c(this, eVar, eVar2, eVarArr, z10);
        }

        public C0518d(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, i12, i13, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public C0518d(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i10, i11, i12, i13);
            this.f37049d = i10;
            this.f37050e = i11;
            this.f37051f = i12;
            this.f37052g = i13;
            this.order = bigInteger3;
            this.cofactor = bigInteger4;
            this.f37053h = new g.c(this, null, null);
            this.f37045a = fromBigInteger(bigInteger);
            this.f37046b = fromBigInteger(bigInteger2);
            this.coord = 6;
        }

        public C0518d(int i10, int i11, int i12, int i13, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i10, i11, i12, i13);
            this.f37049d = i10;
            this.f37050e = i11;
            this.f37051f = i12;
            this.f37052g = i13;
            this.order = bigInteger;
            this.cofactor = bigInteger2;
            this.f37053h = new g.c(this, null, null);
            this.f37045a = eVar;
            this.f37046b = eVar2;
            this.coord = 6;
        }
    }

    public static class e extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger f37054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BigInteger f37055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g.d f37056e;

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        @Override // org.spongycastle.math.ec.d
        public d cloneCurve() {
            return new e(this.f37054c, this.f37055d, this.f37045a, this.f37046b, this.order, this.cofactor);
        }

        @Override // org.spongycastle.math.ec.d
        public g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
            return new g.d(this, eVar, eVar2, z10);
        }

        @Override // org.spongycastle.math.ec.d
        public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
            return new e.b(this.f37054c, this.f37055d, bigInteger);
        }

        @Override // org.spongycastle.math.ec.d
        public int getFieldSize() {
            return this.f37054c.bitLength();
        }

        @Override // org.spongycastle.math.ec.d
        public g getInfinity() {
            return this.f37056e;
        }

        public BigInteger getQ() {
            return this.f37054c;
        }

        @Override // org.spongycastle.math.ec.d
        public g importPoint(g gVar) {
            int coordinateSystem;
            return (this == gVar.getCurve() || getCoordinateSystem() != 2 || gVar.isInfinity() || !((coordinateSystem = gVar.getCurve().getCoordinateSystem()) == 2 || coordinateSystem == 3 || coordinateSystem == 4)) ? super.importPoint(gVar) : new g.d(this, fromBigInteger(gVar.f37066x.toBigInteger()), fromBigInteger(gVar.f37067y.toBigInteger()), new org.spongycastle.math.ec.e[]{fromBigInteger(gVar.zs[0].toBigInteger())}, gVar.withCompression);
        }

        @Override // org.spongycastle.math.ec.d
        public boolean supportsCoordinateSystem(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 2 || i10 == 4;
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.f37054c = bigInteger;
            this.f37055d = e.b.a(bigInteger);
            this.f37056e = new g.d(this, null, null);
            this.f37045a = fromBigInteger(bigInteger2);
            this.f37046b = fromBigInteger(bigInteger3);
            this.order = bigInteger4;
            this.cofactor = bigInteger5;
            this.coord = 4;
        }

        @Override // org.spongycastle.math.ec.d
        public g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
            return new g.d(this, eVar, eVar2, eVarArr, z10);
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
            this(bigInteger, bigInteger2, eVar, eVar2, null, null);
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.f37054c = bigInteger;
            this.f37055d = bigInteger2;
            this.f37056e = new g.d(this, null, null);
            this.f37045a = eVar;
            this.f37046b = eVar2;
            this.order = bigInteger3;
            this.cofactor = bigInteger4;
            this.coord = 4;
        }
    }

    public d(org.spongycastle.math.field.b bVar) {
        this.field = bVar;
    }

    public static int[] getAllCoordinateSystems() {
        return new int[]{0, 1, 2, 3, 4, 5, 6, 7};
    }

    public void checkPoint(g gVar) {
        if (gVar == null || this != gVar.getCurve()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    public void checkPoints(g[] gVarArr) {
        checkPoints(gVarArr, 0, gVarArr.length);
    }

    public abstract d cloneCurve();

    public synchronized c configure() {
        return new c(this.coord, this.endomorphism, this.multiplier);
    }

    public f createDefaultMultiplier() {
        org.spongycastle.math.ec.endo.a aVar = this.endomorphism;
        return aVar instanceof org.spongycastle.math.ec.endo.b ? new l(this, (org.spongycastle.math.ec.endo.b) aVar) : new r();
    }

    public g createPoint(BigInteger bigInteger, BigInteger bigInteger2) {
        return createPoint(bigInteger, bigInteger2, false);
    }

    public abstract g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10);

    public abstract g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10);

    public g decodePoint(byte[] bArr) {
        g infinity;
        int fieldSize = (getFieldSize() + 7) / 8;
        byte b10 = bArr[0];
        if (b10 != 0) {
            if (b10 == 2 || b10 == 3) {
                if (bArr.length != fieldSize + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                infinity = decompressPoint(b10 & 1, org.spongycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize));
                if (!infinity.satisfiesCofactor()) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b10 != 4) {
                if (b10 != 6 && b10 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b10, 16));
                }
                if (bArr.length != (fieldSize * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerFromUnsignedByteArray = org.spongycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize);
                BigInteger bigIntegerFromUnsignedByteArray2 = org.spongycastle.util.b.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize);
                if (bigIntegerFromUnsignedByteArray2.testBit(0) != (b10 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                infinity = validatePoint(bigIntegerFromUnsignedByteArray, bigIntegerFromUnsignedByteArray2);
            } else {
                if (bArr.length != (fieldSize * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                infinity = validatePoint(org.spongycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize), org.spongycastle.util.b.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize));
            }
        } else {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Incorrect length for infinity encoding");
            }
            infinity = getInfinity();
        }
        if (b10 == 0 || !infinity.isInfinity()) {
            return infinity;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public abstract g decompressPoint(int i10, BigInteger bigInteger);

    public boolean equals(d dVar) {
        if (this != dVar) {
            return dVar != null && getField().equals(dVar.getField()) && getA().toBigInteger().equals(dVar.getA().toBigInteger()) && getB().toBigInteger().equals(dVar.getB().toBigInteger());
        }
        return true;
    }

    public abstract org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger);

    public org.spongycastle.math.ec.e getA() {
        return this.f37045a;
    }

    public org.spongycastle.math.ec.e getB() {
        return this.f37046b;
    }

    public BigInteger getCofactor() {
        return this.cofactor;
    }

    public int getCoordinateSystem() {
        return this.coord;
    }

    public org.spongycastle.math.ec.endo.a getEndomorphism() {
        return this.endomorphism;
    }

    public org.spongycastle.math.field.b getField() {
        return this.field;
    }

    public abstract int getFieldSize();

    public abstract g getInfinity();

    public synchronized f getMultiplier() {
        try {
            if (this.multiplier == null) {
                this.multiplier = createDefaultMultiplier();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.multiplier;
    }

    public BigInteger getOrder() {
        return this.order;
    }

    public n getPreCompInfo(g gVar, String str) {
        n nVar;
        checkPoint(gVar);
        synchronized (gVar) {
            Hashtable hashtable = gVar.preCompTable;
            nVar = hashtable == null ? null : (n) hashtable.get(str);
        }
        return nVar;
    }

    public int hashCode() {
        return (getField().hashCode() ^ org.spongycastle.util.f.rotateLeft(getA().toBigInteger().hashCode(), 8)) ^ org.spongycastle.util.f.rotateLeft(getB().toBigInteger().hashCode(), 16);
    }

    public g importPoint(g gVar) {
        if (this == gVar.getCurve()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return getInfinity();
        }
        g gVarNormalize = gVar.normalize();
        return validatePoint(gVarNormalize.getXCoord().toBigInteger(), gVarNormalize.getYCoord().toBigInteger(), gVarNormalize.withCompression);
    }

    public abstract boolean isValidFieldElement(BigInteger bigInteger);

    public void normalizeAll(g[] gVarArr) {
        normalizeAll(gVarArr, 0, gVarArr.length, null);
    }

    public void setPreCompInfo(g gVar, String str, n nVar) {
        checkPoint(gVar);
        synchronized (gVar) {
            try {
                Hashtable hashtable = gVar.preCompTable;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    gVar.preCompTable = hashtable;
                }
                hashtable.put(str, nVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 0;
    }

    public g validatePoint(BigInteger bigInteger, BigInteger bigInteger2) {
        g gVarCreatePoint = createPoint(bigInteger, bigInteger2);
        if (gVarCreatePoint.isValid()) {
            return gVarCreatePoint;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public void checkPoints(g[] gVarArr, int i10, int i11) {
        if (gVarArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        }
        if (i10 < 0 || i11 < 0 || i10 > gVarArr.length - i11) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            g gVar = gVarArr[i10 + i12];
            if (gVar != null && this != gVar.getCurve()) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
    }

    public g createPoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z10) {
        return createRawPoint(fromBigInteger(bigInteger), fromBigInteger(bigInteger2), z10);
    }

    public void normalizeAll(g[] gVarArr, int i10, int i11, org.spongycastle.math.ec.e eVar) {
        checkPoints(gVarArr, i10, i11);
        int coordinateSystem = getCoordinateSystem();
        if (coordinateSystem == 0 || coordinateSystem == 5) {
            if (eVar != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        org.spongycastle.math.ec.e[] eVarArr = new org.spongycastle.math.ec.e[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i10 + i13;
            g gVar = gVarArr[i14];
            if (gVar != null && (eVar != null || !gVar.isNormalized())) {
                eVarArr[i12] = gVar.getZCoord(0);
                iArr[i12] = i14;
                i12++;
            }
        }
        if (i12 == 0) {
            return;
        }
        org.spongycastle.math.ec.b.montgomeryTrick(eVarArr, 0, i12, eVar);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = iArr[i15];
            gVarArr[i16] = gVarArr[i16].a(eVarArr[i15]);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d) && equals((d) obj);
        }
        return true;
    }

    public g validatePoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z10) {
        g gVarCreatePoint = createPoint(bigInteger, bigInteger2, z10);
        if (gVarCreatePoint.isValid()) {
            return gVarCreatePoint;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }
}
