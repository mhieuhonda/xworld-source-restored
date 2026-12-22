package org.bouncycastle.math.ec;

import j$.util.DesugarCollections;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Random;
import java.util.Set;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final int COORD_AFFINE = 0;
    public static final int COORD_HOMOGENEOUS = 1;
    public static final int COORD_JACOBIAN = 2;
    public static final int COORD_JACOBIAN_CHUDNOVSKY = 3;
    public static final int COORD_JACOBIAN_MODIFIED = 4;
    public static final int COORD_LAMBDA_AFFINE = 5;
    public static final int COORD_LAMBDA_PROJECTIVE = 6;
    public static final int COORD_SKEWED = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected org.bouncycastle.math.ec.f f35746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected org.bouncycastle.math.ec.f f35747b;
    protected BigInteger cofactor;
    protected org.bouncycastle.math.field.b field;
    protected BigInteger order;
    protected int coord = 0;
    protected org.bouncycastle.math.ec.endo.a endomorphism = null;
    protected h multiplier = null;

    public class a extends org.bouncycastle.math.ec.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f35748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f35749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ byte[] f35750c;

        public a(int i10, int i11, byte[] bArr) {
            this.f35748a = i10;
            this.f35749b = i11;
            this.f35750c = bArr;
        }

        public final i a(byte[] bArr, byte[] bArr2) {
            e eVar = e.this;
            return eVar.createRawPoint(eVar.fromBigInteger(new BigInteger(1, bArr)), e.this.fromBigInteger(new BigInteger(1, bArr2)));
        }

        @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
        public int getSize() {
            return this.f35748a;
        }

        @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
        public i lookup(int i10) {
            int i11;
            int i12 = this.f35749b;
            byte[] bArr = new byte[i12];
            byte[] bArr2 = new byte[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < this.f35748a; i14++) {
                int i15 = ((i14 ^ i10) - 1) >> 31;
                int i16 = 0;
                while (true) {
                    i11 = this.f35749b;
                    if (i16 < i11) {
                        byte b10 = bArr[i16];
                        byte[] bArr3 = this.f35750c;
                        bArr[i16] = (byte) (b10 ^ (bArr3[i13 + i16] & i15));
                        bArr2[i16] = (byte) ((bArr3[(i11 + i13) + i16] & i15) ^ bArr2[i16]);
                        i16++;
                    }
                }
                i13 += i11 * 2;
            }
            return a(bArr, bArr2);
        }

        @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
        public i lookupVar(int i10) {
            int i11 = this.f35749b;
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[i11];
            int i12 = i10 * i11 * 2;
            int i13 = 0;
            while (true) {
                int i14 = this.f35749b;
                if (i13 >= i14) {
                    return a(bArr, bArr2);
                }
                byte[] bArr3 = this.f35750c;
                bArr[i13] = bArr3[i12 + i13];
                bArr2[i13] = bArr3[i14 + i12 + i13];
                i13++;
            }
        }
    }

    public static abstract class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger[] f35752c;

        public b(int i10, int i11, int i12, int i13) {
            super(c(i10, i11, i12, i13));
            this.f35752c = null;
            if (org.bouncycastle.util.o.isOverrideSet("org.bouncycastle.ec.disable")) {
                throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable\"");
            }
            if (org.bouncycastle.util.o.isOverrideSet("org.bouncycastle.ec.disable_f2m")) {
                throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable_f2m\"");
            }
        }

        public static org.bouncycastle.math.field.b c(int i10, int i11, int i12, int i13) {
            if (i10 <= org.bouncycastle.util.o.asInteger("org.bouncycastle.ec.max_f2m_field_size", 1142)) {
                return org.bouncycastle.math.field.c.getBinaryExtensionField((i12 | i13) == 0 ? new int[]{0, i11, i10} : new int[]{0, i11, i12, i13, i10});
            }
            throw new IllegalArgumentException("field size out of range: " + i10);
        }

        public static BigInteger e(SecureRandom secureRandom, int i10) {
            BigInteger bigIntegerCreateRandomBigInteger;
            do {
                bigIntegerCreateRandomBigInteger = org.bouncycastle.util.b.createRandomBigInteger(i10, secureRandom);
            } while (bigIntegerCreateRandomBigInteger.signum() <= 0);
            return bigIntegerCreateRandomBigInteger;
        }

        public static BigInteger inverse(int i10, int[] iArr, BigInteger bigInteger) {
            return new o(bigInteger).modInverse(i10, iArr).toBigInteger();
        }

        @Override // org.bouncycastle.math.ec.e
        public i createPoint(BigInteger bigInteger, BigInteger bigInteger2) {
            org.bouncycastle.math.ec.f fVarFromBigInteger = fromBigInteger(bigInteger);
            org.bouncycastle.math.ec.f fVarFromBigInteger2 = fromBigInteger(bigInteger2);
            int coordinateSystem = getCoordinateSystem();
            if (coordinateSystem == 5 || coordinateSystem == 6) {
                if (!fVarFromBigInteger.isZero()) {
                    fVarFromBigInteger2 = fVarFromBigInteger2.divide(fVarFromBigInteger).add(fVarFromBigInteger);
                } else if (!fVarFromBigInteger2.square().equals(getB())) {
                    throw new IllegalArgumentException();
                }
            }
            return createRawPoint(fVarFromBigInteger, fVarFromBigInteger2);
        }

        public synchronized BigInteger[] d() {
            try {
                if (this.f35752c == null) {
                    this.f35752c = t.getSi(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f35752c;
        }

        @Override // org.bouncycastle.math.ec.e
        public i decompressPoint(int i10, BigInteger bigInteger) {
            org.bouncycastle.math.ec.f fVarAdd;
            org.bouncycastle.math.ec.f fVarFromBigInteger = fromBigInteger(bigInteger);
            if (fVarFromBigInteger.isZero()) {
                fVarAdd = getB().sqrt();
            } else {
                org.bouncycastle.math.ec.f fVarSolveQuadraticEquation = solveQuadraticEquation(fVarFromBigInteger.square().invert().multiply(getB()).add(getA()).add(fVarFromBigInteger));
                if (fVarSolveQuadraticEquation != null) {
                    if (fVarSolveQuadraticEquation.testBitZero() != (i10 == 1)) {
                        fVarSolveQuadraticEquation = fVarSolveQuadraticEquation.addOne();
                    }
                    int coordinateSystem = getCoordinateSystem();
                    fVarAdd = (coordinateSystem == 5 || coordinateSystem == 6) ? fVarSolveQuadraticEquation.add(fVarFromBigInteger) : fVarSolveQuadraticEquation.multiply(fVarFromBigInteger);
                } else {
                    fVarAdd = null;
                }
            }
            if (fVarAdd != null) {
                return createRawPoint(fVarFromBigInteger, fVarAdd);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        public boolean isKoblitz() {
            if (this.order == null || this.cofactor == null || !this.f35747b.isOne()) {
                return false;
            }
            return this.f35746a.isZero() || this.f35746a.isOne();
        }

        @Override // org.bouncycastle.math.ec.e
        public boolean isValidFieldElement(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= getFieldSize();
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f randomFieldElement(SecureRandom secureRandom) {
            return fromBigInteger(org.bouncycastle.util.b.createRandomBigInteger(getFieldSize(), secureRandom));
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f randomFieldElementMult(SecureRandom secureRandom) {
            int fieldSize = getFieldSize();
            return fromBigInteger(e(secureRandom, fieldSize)).multiply(fromBigInteger(e(secureRandom, fieldSize)));
        }

        public org.bouncycastle.math.ec.f solveQuadraticEquation(org.bouncycastle.math.ec.f fVar) {
            org.bouncycastle.math.ec.f fVarAdd;
            f.a aVar = (f.a) fVar;
            boolean zHasFastTrace = aVar.hasFastTrace();
            if (zHasFastTrace && aVar.trace() != 0) {
                return null;
            }
            int fieldSize = getFieldSize();
            if ((fieldSize & 1) != 0) {
                org.bouncycastle.math.ec.f fVarHalfTrace = aVar.halfTrace();
                if (zHasFastTrace || fVarHalfTrace.square().add(fVarHalfTrace).add(fVar).isZero()) {
                    return fVarHalfTrace;
                }
                return null;
            }
            if (fVar.isZero()) {
                return fVar;
            }
            org.bouncycastle.math.ec.f fVarFromBigInteger = fromBigInteger(org.bouncycastle.math.ec.d.ZERO);
            Random random = new Random();
            do {
                org.bouncycastle.math.ec.f fVarFromBigInteger2 = fromBigInteger(new BigInteger(fieldSize, random));
                org.bouncycastle.math.ec.f fVarAdd2 = fVar;
                fVarAdd = fVarFromBigInteger;
                for (int i10 = 1; i10 < fieldSize; i10++) {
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
    }

    public static abstract class c extends e {
        public c(BigInteger bigInteger) {
            super(org.bouncycastle.math.field.c.getPrimeField(bigInteger));
        }

        public static BigInteger c(SecureRandom secureRandom, BigInteger bigInteger) {
            BigInteger bigIntegerCreateRandomBigInteger;
            do {
                bigIntegerCreateRandomBigInteger = org.bouncycastle.util.b.createRandomBigInteger(bigInteger.bitLength(), secureRandom);
            } while (bigIntegerCreateRandomBigInteger.compareTo(bigInteger) >= 0);
            return bigIntegerCreateRandomBigInteger;
        }

        public static BigInteger d(SecureRandom secureRandom, BigInteger bigInteger) {
            while (true) {
                BigInteger bigIntegerCreateRandomBigInteger = org.bouncycastle.util.b.createRandomBigInteger(bigInteger.bitLength(), secureRandom);
                if (bigIntegerCreateRandomBigInteger.signum() > 0 && bigIntegerCreateRandomBigInteger.compareTo(bigInteger) < 0) {
                    return bigIntegerCreateRandomBigInteger;
                }
            }
        }

        @Override // org.bouncycastle.math.ec.e
        public i decompressPoint(int i10, BigInteger bigInteger) {
            org.bouncycastle.math.ec.f fVarFromBigInteger = fromBigInteger(bigInteger);
            org.bouncycastle.math.ec.f fVarSqrt = fVarFromBigInteger.square().add(this.f35746a).multiply(fVarFromBigInteger).add(this.f35747b).sqrt();
            if (fVarSqrt == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (fVarSqrt.testBitZero() != (i10 == 1)) {
                fVarSqrt = fVarSqrt.negate();
            }
            return createRawPoint(fVarFromBigInteger, fVarSqrt);
        }

        @Override // org.bouncycastle.math.ec.e
        public boolean isValidFieldElement(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(getField().getCharacteristic()) < 0;
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f randomFieldElement(SecureRandom secureRandom) {
            BigInteger characteristic = getField().getCharacteristic();
            return fromBigInteger(c(secureRandom, characteristic)).multiply(fromBigInteger(c(secureRandom, characteristic)));
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f randomFieldElementMult(SecureRandom secureRandom) {
            BigInteger characteristic = getField().getCharacteristic();
            return fromBigInteger(d(secureRandom, characteristic)).multiply(fromBigInteger(d(secureRandom, characteristic)));
        }
    }

    public class d {
        protected int coord;
        protected org.bouncycastle.math.ec.endo.a endomorphism;
        protected h multiplier;

        public d(int i10, org.bouncycastle.math.ec.endo.a aVar, h hVar) {
            this.coord = i10;
            this.endomorphism = aVar;
            this.multiplier = hVar;
        }

        public e create() {
            if (!e.this.supportsCoordinateSystem(this.coord)) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            e eVarCloneCurve = e.this.cloneCurve();
            if (eVarCloneCurve == e.this) {
                throw new IllegalStateException("implementation returned current curve");
            }
            synchronized (eVarCloneCurve) {
                eVarCloneCurve.coord = this.coord;
                eVarCloneCurve.endomorphism = this.endomorphism;
                eVarCloneCurve.multiplier = this.multiplier;
            }
            return eVarCloneCurve;
        }

        public d setCoordinateSystem(int i10) {
            this.coord = i10;
            return this;
        }

        public d setEndomorphism(org.bouncycastle.math.ec.endo.a aVar) {
            this.endomorphism = aVar;
            return this;
        }

        public d setMultiplier(h hVar) {
            this.multiplier = hVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.math.ec.e$e, reason: collision with other inner class name */
    public static class C0508e extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f35755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f35756f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f35757g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public i.d f35758h;

        /* JADX INFO: renamed from: org.bouncycastle.math.ec.e$e$a */
        public class a extends org.bouncycastle.math.ec.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f35759a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f35760b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long[] f35761c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int[] f35762d;

            public a(int i10, int i11, long[] jArr, int[] iArr) {
                this.f35759a = i10;
                this.f35760b = i11;
                this.f35761c = jArr;
                this.f35762d = iArr;
            }

            public final i a(long[] jArr, long[] jArr2) {
                return C0508e.this.createRawPoint(new f.c(C0508e.this.f35754d, this.f35762d, new o(jArr)), new f.c(C0508e.this.f35754d, this.f35762d, new o(jArr2)));
            }

            @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
            public int getSize() {
                return this.f35759a;
            }

            @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
            public i lookup(int i10) {
                int i11;
                long[] jArrCreate64 = hh.n.create64(this.f35760b);
                long[] jArrCreate642 = hh.n.create64(this.f35760b);
                int i12 = 0;
                for (int i13 = 0; i13 < this.f35759a; i13++) {
                    long j10 = ((i13 ^ i10) - 1) >> 31;
                    int i14 = 0;
                    while (true) {
                        i11 = this.f35760b;
                        if (i14 < i11) {
                            long j11 = jArrCreate64[i14];
                            long[] jArr = this.f35761c;
                            jArrCreate64[i14] = j11 ^ (jArr[i12 + i14] & j10);
                            jArrCreate642[i14] = jArrCreate642[i14] ^ (jArr[(i11 + i12) + i14] & j10);
                            i14++;
                        }
                    }
                    i12 += i11 * 2;
                }
                return a(jArrCreate64, jArrCreate642);
            }

            @Override // org.bouncycastle.math.ec.a, org.bouncycastle.math.ec.g
            public i lookupVar(int i10) {
                long[] jArrCreate64 = hh.n.create64(this.f35760b);
                long[] jArrCreate642 = hh.n.create64(this.f35760b);
                int i11 = i10 * this.f35760b * 2;
                int i12 = 0;
                while (true) {
                    int i13 = this.f35760b;
                    if (i12 >= i13) {
                        return a(jArrCreate64, jArrCreate642);
                    }
                    long[] jArr = this.f35761c;
                    jArrCreate64[i12] = jArr[i11 + i12];
                    jArrCreate642[i12] = jArr[i13 + i11 + i12];
                    i12++;
                }
            }
        }

        public C0508e(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, i12, i13, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        @Override // org.bouncycastle.math.ec.e
        public e cloneCurve() {
            return new C0508e(this.f35754d, this.f35755e, this.f35756f, this.f35757g, this.f35746a, this.f35747b, this.order, this.cofactor);
        }

        @Override // org.bouncycastle.math.ec.e
        public g createCacheSafeLookupTable(i[] iVarArr, int i10, int i11) {
            int i12 = (this.f35754d + 63) >>> 6;
            int[] iArr = isTrinomial() ? new int[]{this.f35755e} : new int[]{this.f35755e, this.f35756f, this.f35757g};
            long[] jArr = new long[i11 * i12 * 2];
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                i iVar = iVarArr[i10 + i14];
                ((f.c) iVar.getRawXCoord()).f35776d.h(jArr, i13);
                int i15 = i13 + i12;
                ((f.c) iVar.getRawYCoord()).f35776d.h(jArr, i15);
                i13 = i15 + i12;
            }
            return new a(i11, i12, jArr, iArr);
        }

        @Override // org.bouncycastle.math.ec.e
        public h createDefaultMultiplier() {
            return isKoblitz() ? new y() : super.createDefaultMultiplier();
        }

        @Override // org.bouncycastle.math.ec.e
        public i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
            return new i.d(this, fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f fromBigInteger(BigInteger bigInteger) {
            if (bigInteger != null && bigInteger.signum() >= 0) {
                int iBitLength = bigInteger.bitLength();
                int i10 = this.f35754d;
                if (iBitLength <= i10) {
                    int i11 = this.f35756f;
                    int i12 = this.f35757g;
                    return new f.c(i10, (i11 | i12) == 0 ? new int[]{this.f35755e} : new int[]{this.f35755e, i11, i12}, new o(bigInteger));
                }
            }
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }

        @Override // org.bouncycastle.math.ec.e
        public int getFieldSize() {
            return this.f35754d;
        }

        @Override // org.bouncycastle.math.ec.e
        public i getInfinity() {
            return this.f35758h;
        }

        public int getK1() {
            return this.f35755e;
        }

        public int getK2() {
            return this.f35756f;
        }

        public int getK3() {
            return this.f35757g;
        }

        public int getM() {
            return this.f35754d;
        }

        public boolean isTrinomial() {
            return this.f35756f == 0 && this.f35757g == 0;
        }

        @Override // org.bouncycastle.math.ec.e
        public boolean supportsCoordinateSystem(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 6;
        }

        public C0508e(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i10, i11, i12, i13);
            this.f35754d = i10;
            this.f35755e = i11;
            this.f35756f = i12;
            this.f35757g = i13;
            this.order = bigInteger3;
            this.cofactor = bigInteger4;
            this.f35758h = new i.d(this, null, null);
            this.f35746a = fromBigInteger(bigInteger);
            this.f35747b = fromBigInteger(bigInteger2);
            this.coord = 6;
        }

        @Override // org.bouncycastle.math.ec.e
        public i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
            return new i.d(this, fVar, fVar2, fVarArr);
        }

        public C0508e(int i10, int i11, int i12, int i13, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i10, i11, i12, i13);
            this.f35754d = i10;
            this.f35755e = i11;
            this.f35756f = i12;
            this.f35757g = i13;
            this.order = bigInteger;
            this.cofactor = bigInteger2;
            this.f35758h = new i.d(this, null, null);
            this.f35746a = fVar;
            this.f35747b = fVar2;
            this.coord = 6;
        }

        public C0508e(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public C0508e(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }
    }

    public static class f extends c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Set f35764f = DesugarCollections.synchronizedSet(new HashSet());

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b.a f35765g = new b.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger f35766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BigInteger f35767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public i.e f35768e;

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        @Override // org.bouncycastle.math.ec.e
        public e cloneCurve() {
            return new f(this.f35766c, this.f35767d, this.f35746a, this.f35747b, this.order, this.cofactor);
        }

        @Override // org.bouncycastle.math.ec.e
        public i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
            return new i.e(this, fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.e
        public org.bouncycastle.math.ec.f fromBigInteger(BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(this.f35766c) >= 0) {
                throw new IllegalArgumentException("x value invalid for Fp field element");
            }
            return new f.d(this.f35766c, this.f35767d, bigInteger);
        }

        @Override // org.bouncycastle.math.ec.e
        public int getFieldSize() {
            return this.f35766c.bitLength();
        }

        @Override // org.bouncycastle.math.ec.e
        public i getInfinity() {
            return this.f35768e;
        }

        public BigInteger getQ() {
            return this.f35766c;
        }

        @Override // org.bouncycastle.math.ec.e
        public i importPoint(i iVar) {
            int coordinateSystem;
            return (this == iVar.getCurve() || getCoordinateSystem() != 2 || iVar.isInfinity() || !((coordinateSystem = iVar.getCurve().getCoordinateSystem()) == 2 || coordinateSystem == 3 || coordinateSystem == 4)) ? super.importPoint(iVar) : new i.e(this, fromBigInteger(iVar.f35780x.toBigInteger()), fromBigInteger(iVar.f35781y.toBigInteger()), new org.bouncycastle.math.ec.f[]{fromBigInteger(iVar.zs[0].toBigInteger())});
        }

        @Override // org.bouncycastle.math.ec.e
        public boolean supportsCoordinateSystem(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 2 || i10 == 4;
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            this(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, false);
        }

        @Override // org.bouncycastle.math.ec.e
        public i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
            return new i.e(this, fVar, fVar2, fVarArr);
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, boolean z10) {
            super(bigInteger);
            if (z10) {
                this.f35766c = bigInteger;
                f35764f.add(bigInteger);
            } else {
                if (!f35764f.contains(bigInteger)) {
                    b.a aVar = f35765g;
                    if (!aVar.contains(bigInteger)) {
                        int iAsInteger = org.bouncycastle.util.o.asInteger("org.bouncycastle.ec.fp_max_size", 1042);
                        int iAsInteger2 = org.bouncycastle.util.o.asInteger("org.bouncycastle.ec.fp_certainty", 100);
                        int iBitLength = bigInteger.bitLength();
                        if (iAsInteger < iBitLength) {
                            throw new IllegalArgumentException("Fp q value out of range");
                        }
                        if (eh.a.hasAnySmallFactors(bigInteger) || !eh.a.isMRProbablePrime(bigInteger, org.bouncycastle.crypto.i.getSecureRandom(), e.b(iBitLength, iAsInteger2))) {
                            throw new IllegalArgumentException("Fp q value not prime");
                        }
                        aVar.add(bigInteger);
                    }
                }
                this.f35766c = bigInteger;
            }
            this.f35767d = f.d.a(bigInteger);
            this.f35768e = new i.e(this, null, null);
            this.f35746a = fromBigInteger(bigInteger2);
            this.f35747b = fromBigInteger(bigInteger3);
            this.order = bigInteger4;
            this.cofactor = bigInteger5;
            this.coord = 4;
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.f35766c = bigInteger;
            this.f35767d = bigInteger2;
            this.f35768e = new i.e(this, null, null);
            this.f35746a = fVar;
            this.f35747b = fVar2;
            this.order = bigInteger3;
            this.cofactor = bigInteger4;
            this.coord = 4;
        }
    }

    public e(org.bouncycastle.math.field.b bVar) {
        this.field = bVar;
    }

    public static int b(int i10, int i11) {
        if (i10 >= 1536) {
            if (i11 <= 100) {
                return 3;
            }
            if (i11 <= 128) {
                return 4;
            }
            return ((i11 - 127) / 2) + 4;
        }
        if (i10 >= 1024) {
            if (i11 <= 100) {
                return 4;
            }
            if (i11 <= 112) {
                return 5;
            }
            return ((i11 - 111) / 2) + 5;
        }
        if (i10 < 512) {
            if (i11 <= 80) {
                return 40;
            }
            return ((i11 - 79) / 2) + 40;
        }
        if (i11 <= 80) {
            return 5;
        }
        if (i11 <= 100) {
            return 7;
        }
        return ((i11 - 99) / 2) + 7;
    }

    public static int[] getAllCoordinateSystems() {
        return new int[]{0, 1, 2, 3, 4, 5, 6, 7};
    }

    public void checkPoint(i iVar) {
        if (iVar == null || this != iVar.getCurve()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    public void checkPoints(i[] iVarArr) {
        checkPoints(iVarArr, 0, iVarArr.length);
    }

    public abstract e cloneCurve();

    public synchronized d configure() {
        return new d(this.coord, this.endomorphism, this.multiplier);
    }

    public g createCacheSafeLookupTable(i[] iVarArr, int i10, int i11) {
        int fieldSize = (getFieldSize() + 7) >>> 3;
        byte[] bArr = new byte[i11 * fieldSize * 2];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i iVar = iVarArr[i10 + i13];
            byte[] byteArray = iVar.getRawXCoord().toBigInteger().toByteArray();
            byte[] byteArray2 = iVar.getRawYCoord().toBigInteger().toByteArray();
            int i14 = 1;
            int i15 = byteArray.length > fieldSize ? 1 : 0;
            int length = byteArray.length - i15;
            if (byteArray2.length <= fieldSize) {
                i14 = 0;
            }
            int length2 = byteArray2.length - i14;
            int i16 = i12 + fieldSize;
            System.arraycopy(byteArray, i15, bArr, i16 - length, length);
            i12 = i16 + fieldSize;
            System.arraycopy(byteArray2, i14, bArr, i12 - length2, length2);
        }
        return new a(i11, fieldSize, bArr);
    }

    public h createDefaultMultiplier() {
        org.bouncycastle.math.ec.endo.a aVar = this.endomorphism;
        return aVar instanceof org.bouncycastle.math.ec.endo.d ? new n(this, (org.bouncycastle.math.ec.endo.d) aVar) : new v();
    }

    public i createPoint(BigInteger bigInteger, BigInteger bigInteger2) {
        return createRawPoint(fromBigInteger(bigInteger), fromBigInteger(bigInteger2));
    }

    public abstract i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2);

    public abstract i createRawPoint(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr);

    public i decodePoint(byte[] bArr) {
        i infinity;
        int fieldSize = (getFieldSize() + 7) / 8;
        byte b10 = bArr[0];
        if (b10 != 0) {
            if (b10 == 2 || b10 == 3) {
                if (bArr.length != fieldSize + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                infinity = decompressPoint(b10 & 1, org.bouncycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize));
                if (!infinity.a(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b10 != 4) {
                if (b10 != 6 && b10 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b10, 16));
                }
                if (bArr.length != (fieldSize * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerFromUnsignedByteArray = org.bouncycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize);
                BigInteger bigIntegerFromUnsignedByteArray2 = org.bouncycastle.util.b.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize);
                if (bigIntegerFromUnsignedByteArray2.testBit(0) != (b10 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                infinity = validatePoint(bigIntegerFromUnsignedByteArray, bigIntegerFromUnsignedByteArray2);
            } else {
                if (bArr.length != (fieldSize * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                infinity = validatePoint(org.bouncycastle.util.b.fromUnsignedByteArray(bArr, 1, fieldSize), org.bouncycastle.util.b.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize));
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

    public abstract i decompressPoint(int i10, BigInteger bigInteger);

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e) && equals((e) obj);
        }
        return true;
    }

    public abstract org.bouncycastle.math.ec.f fromBigInteger(BigInteger bigInteger);

    public org.bouncycastle.math.ec.f getA() {
        return this.f35746a;
    }

    public org.bouncycastle.math.ec.f getB() {
        return this.f35747b;
    }

    public BigInteger getCofactor() {
        return this.cofactor;
    }

    public int getCoordinateSystem() {
        return this.coord;
    }

    public org.bouncycastle.math.ec.endo.a getEndomorphism() {
        return this.endomorphism;
    }

    public org.bouncycastle.math.field.b getField() {
        return this.field;
    }

    public abstract int getFieldSize();

    public abstract i getInfinity();

    public h getMultiplier() {
        if (this.multiplier == null) {
            this.multiplier = createDefaultMultiplier();
        }
        return this.multiplier;
    }

    public BigInteger getOrder() {
        return this.order;
    }

    public q getPreCompInfo(i iVar, String str) {
        Hashtable hashtable;
        q qVar;
        checkPoint(iVar);
        synchronized (iVar) {
            hashtable = iVar.preCompTable;
        }
        if (hashtable == null) {
            return null;
        }
        synchronized (hashtable) {
            qVar = (q) hashtable.get(str);
        }
        return qVar;
    }

    public int hashCode() {
        return (getField().hashCode() ^ org.bouncycastle.util.i.rotateLeft(getA().toBigInteger().hashCode(), 8)) ^ org.bouncycastle.util.i.rotateLeft(getB().toBigInteger().hashCode(), 16);
    }

    public i importPoint(i iVar) {
        if (this == iVar.getCurve()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return getInfinity();
        }
        i iVarNormalize = iVar.normalize();
        return createPoint(iVarNormalize.getXCoord().toBigInteger(), iVarNormalize.getYCoord().toBigInteger());
    }

    public abstract boolean isValidFieldElement(BigInteger bigInteger);

    public void normalizeAll(i[] iVarArr) {
        normalizeAll(iVarArr, 0, iVarArr.length, null);
    }

    public q precompute(i iVar, String str, p pVar) {
        Hashtable hashtable;
        q qVarPrecompute;
        checkPoint(iVar);
        synchronized (iVar) {
            try {
                hashtable = iVar.preCompTable;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    iVar.preCompTable = hashtable;
                }
            } finally {
            }
        }
        synchronized (hashtable) {
            try {
                q qVar = (q) hashtable.get(str);
                qVarPrecompute = pVar.precompute(qVar);
                if (qVarPrecompute != qVar) {
                    hashtable.put(str, qVarPrecompute);
                }
            } finally {
            }
        }
        return qVarPrecompute;
    }

    public abstract org.bouncycastle.math.ec.f randomFieldElement(SecureRandom secureRandom);

    public abstract org.bouncycastle.math.ec.f randomFieldElementMult(SecureRandom secureRandom);

    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 0;
    }

    public i validatePoint(BigInteger bigInteger, BigInteger bigInteger2) {
        i iVarCreatePoint = createPoint(bigInteger, bigInteger2);
        if (iVarCreatePoint.isValid()) {
            return iVarCreatePoint;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public void checkPoints(i[] iVarArr, int i10, int i11) {
        if (iVarArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        }
        if (i10 < 0 || i11 < 0 || i10 > iVarArr.length - i11) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            i iVar = iVarArr[i10 + i12];
            if (iVar != null && this != iVar.getCurve()) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
    }

    public boolean equals(e eVar) {
        if (this != eVar) {
            return eVar != null && getField().equals(eVar.getField()) && getA().toBigInteger().equals(eVar.getA().toBigInteger()) && getB().toBigInteger().equals(eVar.getB().toBigInteger());
        }
        return true;
    }

    public void normalizeAll(i[] iVarArr, int i10, int i11, org.bouncycastle.math.ec.f fVar) {
        checkPoints(iVarArr, i10, i11);
        int coordinateSystem = getCoordinateSystem();
        if (coordinateSystem == 0 || coordinateSystem == 5) {
            if (fVar != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i10 + i13;
            i iVar = iVarArr[i14];
            if (iVar != null && (fVar != null || !iVar.isNormalized())) {
                fVarArr[i12] = iVar.getZCoord(0);
                iArr[i12] = i14;
                i12++;
            }
        }
        if (i12 == 0) {
            return;
        }
        org.bouncycastle.math.ec.c.montgomeryTrick(fVarArr, 0, i12, fVar);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = iArr[i15];
            iVarArr[i16] = iVarArr[i16].c(fVarArr[i15]);
        }
    }
}
