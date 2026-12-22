package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {
    public static final String PRECOMP_NAME = "bc_wnaf";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35803a = {13, 41, 121, 337, 897, 2305};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f35804b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35805c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i[] f35806d = new i[0];

    public class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f35807a;

        public a(int i10) {
            this.f35807a = i10;
        }

        @Override // org.bouncycastle.math.ec.p
        public q precompute(q qVar) {
            w wVar = qVar instanceof w ? (w) qVar : null;
            if (wVar != null && wVar.getConfWidth() == this.f35807a) {
                wVar.c(0);
                return wVar;
            }
            w wVar2 = new w();
            wVar2.c(0);
            wVar2.setConfWidth(this.f35807a);
            if (wVar != null) {
                wVar2.setPreComp(wVar.getPreComp());
                wVar2.setPreCompNeg(wVar.getPreCompNeg());
                wVar2.setTwice(wVar.getTwice());
                wVar2.setWidth(wVar.getWidth());
            }
            return wVar2;
        }
    }

    public class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f35808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f35809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f35810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e f35811d;

        public b(int i10, boolean z10, i iVar, e eVar) {
            this.f35808a = i10;
            this.f35809b = z10;
            this.f35810c = iVar;
            this.f35811d = eVar;
        }

        public final boolean a(w wVar, int i10, int i11, boolean z10) {
            if (wVar == null || wVar.getWidth() < Math.max(wVar.getConfWidth(), i10) || !b(wVar.getPreComp(), i11)) {
                return false;
            }
            return !z10 || b(wVar.getPreCompNeg(), i11);
        }

        public final boolean b(i[] iVarArr, int i10) {
            return iVarArr != null && iVarArr.length >= i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00ef A[PHI: r14
          0x00ef: PHI (r14v6 org.bouncycastle.math.ec.i) = 
          (r14v4 org.bouncycastle.math.ec.i)
          (r14v9 org.bouncycastle.math.ec.i)
          (r14v9 org.bouncycastle.math.ec.i)
          (r14v9 org.bouncycastle.math.ec.i)
          (r14v9 org.bouncycastle.math.ec.i)
         binds: [B:28:0x0091, B:30:0x009d, B:32:0x00a5, B:34:0x00af, B:40:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // org.bouncycastle.math.ec.p
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.bouncycastle.math.ec.q precompute(org.bouncycastle.math.ec.q r14) {
            /*
                Method dump skipped, instruction units count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.x.b.precompute(org.bouncycastle.math.ec.q):org.bouncycastle.math.ec.q");
        }
    }

    public class c implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f35812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f35813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f35814c;

        public c(w wVar, boolean z10, j jVar) {
            this.f35812a = wVar;
            this.f35813b = z10;
            this.f35814c = jVar;
        }

        private boolean a(w wVar, int i10, int i11, boolean z10) {
            if (wVar == null || wVar.getWidth() < i10 || !b(wVar.getPreComp(), i11)) {
                return false;
            }
            return !z10 || b(wVar.getPreCompNeg(), i11);
        }

        private boolean b(i[] iVarArr, int i10) {
            return iVarArr != null && iVarArr.length >= i10;
        }

        @Override // org.bouncycastle.math.ec.p
        public q precompute(q qVar) {
            w wVar = qVar instanceof w ? (w) qVar : null;
            int width = this.f35812a.getWidth();
            if (a(wVar, width, this.f35812a.getPreComp().length, this.f35813b)) {
                wVar.a();
                return wVar;
            }
            w wVar2 = new w();
            wVar2.c(this.f35812a.b());
            i twice = this.f35812a.getTwice();
            if (twice != null) {
                wVar2.setTwice(this.f35814c.map(twice));
            }
            i[] preComp = this.f35812a.getPreComp();
            int length = preComp.length;
            i[] iVarArr = new i[length];
            for (int i10 = 0; i10 < preComp.length; i10++) {
                iVarArr[i10] = this.f35814c.map(preComp[i10]);
            }
            wVar2.setPreComp(iVarArr);
            wVar2.setWidth(width);
            if (this.f35813b) {
                i[] iVarArr2 = new i[length];
                for (int i11 = 0; i11 < length; i11++) {
                    iVarArr2[i11] = iVarArr[i11].negate();
                }
                wVar2.setPreCompNeg(iVarArr2);
            }
            return wVar2;
        }
    }

    public static i[] c(i[] iVarArr, int i10) {
        i[] iVarArr2 = new i[i10];
        System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
        return iVarArr2;
    }

    public static void configureBasepoint(i iVar) {
        e curve = iVar.getCurve();
        if (curve == null) {
            return;
        }
        BigInteger order = curve.getOrder();
        curve.precompute(iVar, "bc_wnaf", new a(Math.min(16, getWindowSize(order == null ? curve.getFieldSize() + 1 : order.bitLength()) + 3)));
    }

    public static byte[] d(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public static int[] e(int[] iArr, int i10) {
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    public static int[] generateCompactNaf(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return f35805c;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i10 = iBitLength >> 1;
        int[] iArr = new int[i10];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i11 = iBitLength - 1;
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i13 < i11) {
            if (bigIntegerXor.testBit(i13)) {
                iArr[i12] = i14 | ((bigInteger.testBit(i13) ? -1 : 1) << 16);
                i13++;
                i14 = 1;
                i12++;
            } else {
                i14++;
            }
            i13++;
        }
        int i15 = i12 + 1;
        iArr[i12] = 65536 | i14;
        return i10 > i15 ? e(iArr, i15) : iArr;
    }

    public static int[] generateCompactWindowNaf(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return generateCompactNaf(bigInteger);
        }
        if (i10 < 2 || i10 > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        }
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return f35805c;
        }
        int iBitLength = (bigInteger.bitLength() / i10) + 1;
        int[] iArr = new int[iBitLength];
        int i11 = 1 << i10;
        int i12 = i11 - 1;
        int i13 = i11 >>> 1;
        int i14 = 0;
        int i15 = 0;
        boolean z10 = false;
        while (i14 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i14) == z10) {
                i14++;
            } else {
                bigInteger = bigInteger.shiftRight(i14);
                int iIntValue = bigInteger.intValue() & i12;
                if (z10) {
                    iIntValue++;
                }
                z10 = (iIntValue & i13) != 0;
                if (z10) {
                    iIntValue -= i11;
                }
                if (i15 > 0) {
                    i14--;
                }
                iArr[i15] = i14 | (iIntValue << 16);
                i14 = i10;
                i15++;
            }
        }
        return iBitLength > i15 ? e(iArr, i15) : iArr;
    }

    public static byte[] generateJSF(BigInteger bigInteger, BigInteger bigInteger2) {
        int iMax = Math.max(bigInteger.bitLength(), bigInteger2.bitLength()) + 1;
        byte[] bArr = new byte[iMax];
        BigInteger bigIntegerShiftRight = bigInteger;
        BigInteger bigIntegerShiftRight2 = bigInteger2;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if ((i10 | i11) == 0 && bigIntegerShiftRight.bitLength() <= i12 && bigIntegerShiftRight2.bitLength() <= i12) {
                break;
            }
            int iIntValue = (bigIntegerShiftRight.intValue() >>> i12) + i10;
            int i14 = iIntValue & 7;
            int iIntValue2 = (bigIntegerShiftRight2.intValue() >>> i12) + i11;
            int i15 = iIntValue2 & 7;
            int i16 = iIntValue & 1;
            if (i16 != 0) {
                i16 -= iIntValue & 2;
                if (i14 + i16 == 4 && (iIntValue2 & 3) == 2) {
                    i16 = -i16;
                }
            }
            int i17 = iIntValue2 & 1;
            if (i17 != 0) {
                i17 -= iIntValue2 & 2;
                if (i15 + i17 == 4 && (iIntValue & 3) == 2) {
                    i17 = -i17;
                }
            }
            if ((i10 << 1) == i16 + 1) {
                i10 ^= 1;
            }
            if ((i11 << 1) == i17 + 1) {
                i11 ^= 1;
            }
            i12++;
            if (i12 == 30) {
                bigIntegerShiftRight = bigIntegerShiftRight.shiftRight(30);
                bigIntegerShiftRight2 = bigIntegerShiftRight2.shiftRight(30);
                i12 = 0;
            }
            bArr[i13] = (byte) ((i17 & 15) | (i16 << 4));
            i13++;
        }
        return iMax > i13 ? d(bArr, i13) : bArr;
    }

    public static byte[] generateNaf(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return f35804b;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i10 = iBitLength - 1;
        byte[] bArr = new byte[i10];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i11 = 1;
        while (i11 < i10) {
            if (bigIntegerXor.testBit(i11)) {
                bArr[i11 - 1] = (byte) (bigInteger.testBit(i11) ? -1 : 1);
                i11++;
            }
            i11++;
        }
        bArr[iBitLength - 2] = 1;
        return bArr;
    }

    public static byte[] generateWindowNaf(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return generateNaf(bigInteger);
        }
        if (i10 < 2 || i10 > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        }
        if (bigInteger.signum() == 0) {
            return f35804b;
        }
        int iBitLength = bigInteger.bitLength() + 1;
        byte[] bArr = new byte[iBitLength];
        int i11 = 1 << i10;
        int i12 = i11 - 1;
        int i13 = i11 >>> 1;
        int i14 = 0;
        int i15 = 0;
        boolean z10 = false;
        while (i14 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i14) == z10) {
                i14++;
            } else {
                bigInteger = bigInteger.shiftRight(i14);
                int iIntValue = bigInteger.intValue() & i12;
                if (z10) {
                    iIntValue++;
                }
                z10 = (iIntValue & i13) != 0;
                if (z10) {
                    iIntValue -= i11;
                }
                if (i15 > 0) {
                    i14--;
                }
                int i16 = i15 + i14;
                bArr[i16] = (byte) iIntValue;
                i15 = i16 + 1;
                i14 = i10;
            }
        }
        return iBitLength > i15 ? d(bArr, i15) : bArr;
    }

    public static int getNafWeight(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static w getWNafPreCompInfo(i iVar) {
        return getWNafPreCompInfo(iVar.getCurve().getPreCompInfo(iVar, "bc_wnaf"));
    }

    public static int getWindowSize(int i10) {
        return getWindowSize(i10, f35803a, 16);
    }

    public static w precompute(i iVar, int i10, boolean z10) {
        e curve = iVar.getCurve();
        return (w) curve.precompute(iVar, "bc_wnaf", new b(i10, z10, iVar, curve));
    }

    public static w precomputeWithPointMap(i iVar, j jVar, w wVar, boolean z10) {
        return (w) iVar.getCurve().precompute(iVar, "bc_wnaf", new c(wVar, z10, jVar));
    }

    public static w getWNafPreCompInfo(q qVar) {
        if (qVar instanceof w) {
            return (w) qVar;
        }
        return null;
    }

    public static int getWindowSize(int i10, int i11) {
        return getWindowSize(i10, f35803a, i11);
    }

    public static int getWindowSize(int i10, int[] iArr) {
        return getWindowSize(i10, iArr, 16);
    }

    public static int getWindowSize(int i10, int[] iArr, int i11) {
        int i12 = 0;
        while (i12 < iArr.length && i10 >= iArr[i12]) {
            i12++;
        }
        return Math.max(2, Math.min(i11, i12 + 2));
    }
}
