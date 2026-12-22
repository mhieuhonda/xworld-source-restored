package com.google.crypto.tink.subtle;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes5.dex */
final class Ed25519 {
    public static final int PUBLIC_KEY_LEN = 32;
    public static final int SECRET_KEY_LEN = 32;
    public static final int SIGNATURE_LEN = 64;
    private static final CachedXYT CACHED_NEUTRAL = new CachedXYT(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    private static final PartialXYZT NEUTRAL = new PartialXYZT(new XYZ(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    static final byte[] GROUP_ORDER = {-19, c.a.INT64, -11, 92, Ascii.SUB, 99, Ascii.DC2, 88, c.a.FIXEXT4, -100, -9, -94, c.a.MAP16, -7, c.a.MAP16, Ascii.DC4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static class CachedXYT {
        final long[] t2d;
        final long[] yMinusX;
        final long[] yPlusX;

        public CachedXYT() {
            this(new long[10], new long[10], new long[10]);
        }

        public void copyConditional(CachedXYT cachedXYT, int i10) {
            Curve25519.copyConditional(this.yPlusX, cachedXYT.yPlusX, i10);
            Curve25519.copyConditional(this.yMinusX, cachedXYT.yMinusX, i10);
            Curve25519.copyConditional(this.t2d, cachedXYT.t2d, i10);
        }

        public void multByZ(long[] jArr, long[] jArr2) {
            System.arraycopy(jArr2, 0, jArr, 0, 10);
        }

        public CachedXYT(long[] jArr, long[] jArr2, long[] jArr3) {
            this.yPlusX = jArr;
            this.yMinusX = jArr2;
            this.t2d = jArr3;
        }

        public CachedXYT(CachedXYT cachedXYT) {
            this.yPlusX = Arrays.copyOf(cachedXYT.yPlusX, 10);
            this.yMinusX = Arrays.copyOf(cachedXYT.yMinusX, 10);
            this.t2d = Arrays.copyOf(cachedXYT.t2d, 10);
        }
    }

    public static class CachedXYZT extends CachedXYT {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f19078z;

        public CachedXYZT() {
            this(new long[10], new long[10], new long[10], new long[10]);
        }

        @Override // com.google.crypto.tink.subtle.Ed25519.CachedXYT
        public void multByZ(long[] jArr, long[] jArr2) {
            Field25519.mult(jArr, jArr2, this.f19078z);
        }

        public CachedXYZT(XYZT xyzt) {
            this();
            long[] jArr = this.yPlusX;
            XYZ xyz = xyzt.xyz;
            Field25519.sum(jArr, xyz.f19081y, xyz.f19080x);
            long[] jArr2 = this.yMinusX;
            XYZ xyz2 = xyzt.xyz;
            Field25519.sub(jArr2, xyz2.f19081y, xyz2.f19080x);
            System.arraycopy(xyzt.xyz.f19082z, 0, this.f19078z, 0, 10);
            Field25519.mult(this.t2d, xyzt.f19083t, Ed25519Constants.D2);
        }

        public CachedXYZT(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4) {
            super(jArr, jArr2, jArr4);
            this.f19078z = jArr3;
        }
    }

    public static class PartialXYZT {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final long[] f19079t;
        final XYZ xyz;

        public PartialXYZT() {
            this(new XYZ(), new long[10]);
        }

        public PartialXYZT(XYZ xyz, long[] jArr) {
            this.xyz = xyz;
            this.f19079t = jArr;
        }

        public PartialXYZT(PartialXYZT partialXYZT) {
            this.xyz = new XYZ(partialXYZT.xyz);
            this.f19079t = Arrays.copyOf(partialXYZT.f19079t, 10);
        }
    }

    public static class XYZ {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final long[] f19080x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final long[] f19081y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final long[] f19082z;

        public XYZ() {
            this(new long[10], new long[10], new long[10]);
        }

        @CanIgnoreReturnValue
        public static XYZ fromPartialXYZT(XYZ xyz, PartialXYZT partialXYZT) {
            Field25519.mult(xyz.f19080x, partialXYZT.xyz.f19080x, partialXYZT.f19079t);
            long[] jArr = xyz.f19081y;
            XYZ xyz2 = partialXYZT.xyz;
            Field25519.mult(jArr, xyz2.f19081y, xyz2.f19082z);
            Field25519.mult(xyz.f19082z, partialXYZT.xyz.f19082z, partialXYZT.f19079t);
            return xyz;
        }

        public boolean isOnCurve() {
            long[] jArr = new long[10];
            Field25519.square(jArr, this.f19080x);
            long[] jArr2 = new long[10];
            Field25519.square(jArr2, this.f19081y);
            long[] jArr3 = new long[10];
            Field25519.square(jArr3, this.f19082z);
            long[] jArr4 = new long[10];
            Field25519.square(jArr4, jArr3);
            long[] jArr5 = new long[10];
            Field25519.sub(jArr5, jArr2, jArr);
            Field25519.mult(jArr5, jArr5, jArr3);
            long[] jArr6 = new long[10];
            Field25519.mult(jArr6, jArr, jArr2);
            Field25519.mult(jArr6, jArr6, Ed25519Constants.f19084D);
            Field25519.sum(jArr6, jArr4);
            Field25519.reduce(jArr6, jArr6);
            return Bytes.equal(Field25519.contract(jArr5), Field25519.contract(jArr6));
        }

        public byte[] toBytes() {
            long[] jArr = new long[10];
            long[] jArr2 = new long[10];
            long[] jArr3 = new long[10];
            Field25519.inverse(jArr, this.f19082z);
            Field25519.mult(jArr2, this.f19080x, jArr);
            Field25519.mult(jArr3, this.f19081y, jArr);
            byte[] bArrContract = Field25519.contract(jArr3);
            bArrContract[31] = (byte) ((Ed25519.getLsb(jArr2) << 7) ^ bArrContract[31]);
            return bArrContract;
        }

        public XYZ(long[] jArr, long[] jArr2, long[] jArr3) {
            this.f19080x = jArr;
            this.f19081y = jArr2;
            this.f19082z = jArr3;
        }

        public XYZ(XYZ xyz) {
            this.f19080x = Arrays.copyOf(xyz.f19080x, 10);
            this.f19081y = Arrays.copyOf(xyz.f19081y, 10);
            this.f19082z = Arrays.copyOf(xyz.f19082z, 10);
        }

        public XYZ(PartialXYZT partialXYZT) {
            this();
            fromPartialXYZT(this, partialXYZT);
        }
    }

    public static class XYZT {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final long[] f19083t;
        final XYZ xyz;

        public XYZT() {
            this(new XYZ(), new long[10]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static XYZT fromBytesNegateVarTime(byte[] bArr) throws GeneralSecurityException {
            long[] jArr = new long[10];
            long[] jArrExpand = Field25519.expand(bArr);
            long[] jArr2 = new long[10];
            jArr2[0] = 1;
            long[] jArr3 = new long[10];
            long[] jArr4 = new long[10];
            long[] jArr5 = new long[10];
            long[] jArr6 = new long[10];
            long[] jArr7 = new long[10];
            Field25519.square(jArr4, jArrExpand);
            Field25519.mult(jArr5, jArr4, Ed25519Constants.f19084D);
            Field25519.sub(jArr4, jArr4, jArr2);
            Field25519.sum(jArr5, jArr5, jArr2);
            long[] jArr8 = new long[10];
            Field25519.square(jArr8, jArr5);
            Field25519.mult(jArr8, jArr8, jArr5);
            Field25519.square(jArr, jArr8);
            Field25519.mult(jArr, jArr, jArr5);
            Field25519.mult(jArr, jArr, jArr4);
            Ed25519.pow2252m3(jArr, jArr);
            Field25519.mult(jArr, jArr, jArr8);
            Field25519.mult(jArr, jArr, jArr4);
            Field25519.square(jArr6, jArr);
            Field25519.mult(jArr6, jArr6, jArr5);
            Field25519.sub(jArr7, jArr6, jArr4);
            if (Ed25519.isNonZeroVarTime(jArr7)) {
                Field25519.sum(jArr7, jArr6, jArr4);
                if (Ed25519.isNonZeroVarTime(jArr7)) {
                    throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                }
                Field25519.mult(jArr, jArr, Ed25519Constants.SQRTM1);
            }
            if (!Ed25519.isNonZeroVarTime(jArr) && ((bArr[31] & 255) >> 7) != 0) {
                throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
            }
            if (Ed25519.getLsb(jArr) == ((bArr[31] & 255) >> 7)) {
                Ed25519.neg(jArr, jArr);
            }
            Field25519.mult(jArr3, jArr, jArrExpand);
            return new XYZT(new XYZ(jArr, jArrExpand, jArr2), jArr3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @CanIgnoreReturnValue
        public static XYZT fromPartialXYZT(XYZT xyzt, PartialXYZT partialXYZT) {
            Field25519.mult(xyzt.xyz.f19080x, partialXYZT.xyz.f19080x, partialXYZT.f19079t);
            long[] jArr = xyzt.xyz.f19081y;
            XYZ xyz = partialXYZT.xyz;
            Field25519.mult(jArr, xyz.f19081y, xyz.f19082z);
            Field25519.mult(xyzt.xyz.f19082z, partialXYZT.xyz.f19082z, partialXYZT.f19079t);
            long[] jArr2 = xyzt.f19083t;
            XYZ xyz2 = partialXYZT.xyz;
            Field25519.mult(jArr2, xyz2.f19080x, xyz2.f19081y);
            return xyzt;
        }

        public XYZT(XYZ xyz, long[] jArr) {
            this.xyz = xyz;
            this.f19083t = jArr;
        }

        public XYZT(PartialXYZT partialXYZT) {
            this();
            fromPartialXYZT(this, partialXYZT);
        }
    }

    private Ed25519() {
    }

    private static void add(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.xyz.f19080x;
        XYZ xyz = xyzt.xyz;
        Field25519.sum(jArr2, xyz.f19081y, xyz.f19080x);
        long[] jArr3 = partialXYZT.xyz.f19081y;
        XYZ xyz2 = xyzt.xyz;
        Field25519.sub(jArr3, xyz2.f19081y, xyz2.f19080x);
        long[] jArr4 = partialXYZT.xyz.f19081y;
        Field25519.mult(jArr4, jArr4, cachedXYT.yMinusX);
        XYZ xyz3 = partialXYZT.xyz;
        Field25519.mult(xyz3.f19082z, xyz3.f19080x, cachedXYT.yPlusX);
        Field25519.mult(partialXYZT.f19079t, xyzt.f19083t, cachedXYT.t2d);
        cachedXYT.multByZ(partialXYZT.xyz.f19080x, xyzt.xyz.f19082z);
        long[] jArr5 = partialXYZT.xyz.f19080x;
        Field25519.sum(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.f19080x, xyz4.f19082z, xyz4.f19081y);
        XYZ xyz5 = partialXYZT.xyz;
        long[] jArr6 = xyz5.f19081y;
        Field25519.sum(jArr6, xyz5.f19082z, jArr6);
        Field25519.sum(partialXYZT.xyz.f19082z, jArr, partialXYZT.f19079t);
        long[] jArr7 = partialXYZT.f19079t;
        Field25519.sub(jArr7, jArr, jArr7);
    }

    private static XYZ doubleScalarMultVarTime(byte[] bArr, XYZT xyzt, byte[] bArr2) {
        CachedXYZT[] cachedXYZTArr = new CachedXYZT[8];
        cachedXYZTArr[0] = new CachedXYZT(xyzt);
        PartialXYZT partialXYZT = new PartialXYZT();
        doubleXYZT(partialXYZT, xyzt);
        XYZT xyzt2 = new XYZT(partialXYZT);
        for (int i10 = 1; i10 < 8; i10++) {
            add(partialXYZT, xyzt2, cachedXYZTArr[i10 - 1]);
            cachedXYZTArr[i10] = new CachedXYZT(new XYZT(partialXYZT));
        }
        byte[] bArrSlide = slide(bArr);
        byte[] bArrSlide2 = slide(bArr2);
        PartialXYZT partialXYZT2 = new PartialXYZT(NEUTRAL);
        XYZT xyzt3 = new XYZT();
        int i11 = 255;
        while (i11 >= 0 && bArrSlide[i11] == 0 && bArrSlide2[i11] == 0) {
            i11--;
        }
        while (i11 >= 0) {
            doubleXYZ(partialXYZT2, new XYZ(partialXYZT2));
            byte b10 = bArrSlide[i11];
            if (b10 > 0) {
                add(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), cachedXYZTArr[bArrSlide[i11] / 2]);
            } else if (b10 < 0) {
                sub(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), cachedXYZTArr[(-bArrSlide[i11]) / 2]);
            }
            byte b11 = bArrSlide2[i11];
            if (b11 > 0) {
                add(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), Ed25519Constants.B2[bArrSlide2[i11] / 2]);
            } else if (b11 < 0) {
                sub(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), Ed25519Constants.B2[(-bArrSlide2[i11]) / 2]);
            }
            i11--;
        }
        return new XYZ(partialXYZT2);
    }

    private static void doubleXYZ(PartialXYZT partialXYZT, XYZ xyz) {
        long[] jArr = new long[10];
        Field25519.square(partialXYZT.xyz.f19080x, xyz.f19080x);
        Field25519.square(partialXYZT.xyz.f19082z, xyz.f19081y);
        Field25519.square(partialXYZT.f19079t, xyz.f19082z);
        long[] jArr2 = partialXYZT.f19079t;
        Field25519.sum(jArr2, jArr2, jArr2);
        Field25519.sum(partialXYZT.xyz.f19081y, xyz.f19080x, xyz.f19081y);
        Field25519.square(jArr, partialXYZT.xyz.f19081y);
        XYZ xyz2 = partialXYZT.xyz;
        Field25519.sum(xyz2.f19081y, xyz2.f19082z, xyz2.f19080x);
        XYZ xyz3 = partialXYZT.xyz;
        long[] jArr3 = xyz3.f19082z;
        Field25519.sub(jArr3, jArr3, xyz3.f19080x);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.f19080x, jArr, xyz4.f19081y);
        long[] jArr4 = partialXYZT.f19079t;
        Field25519.sub(jArr4, jArr4, partialXYZT.xyz.f19082z);
    }

    private static void doubleXYZT(PartialXYZT partialXYZT, XYZT xyzt) {
        doubleXYZ(partialXYZT, xyzt.xyz);
    }

    private static int eq(int i10, int i11) {
        int i12 = (~(i10 ^ i11)) & 255;
        int i13 = i12 & (i12 << 4);
        int i14 = i13 & (i13 << 2);
        return ((i14 & (i14 << 1)) >> 7) & 1;
    }

    public static byte[] getHashedScalar(byte[] bArr) throws GeneralSecurityException {
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance(n.SHA_512);
        engineFactory.update(bArr, 0, 32);
        byte[] bArrDigest = engineFactory.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b10 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b10;
        bArrDigest[31] = (byte) (b10 | SignedBytes.MAX_POWER_OF_TWO);
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getLsb(long[] jArr) {
        return Field25519.contract(jArr)[0] & 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNonZeroVarTime(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        Field25519.reduceCoefficients(jArr2);
        for (byte b10 : Field25519.contract(jArr2)) {
            if (b10 != 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSmallerThanGroupOrder(byte[] bArr) {
        for (int i10 = 31; i10 >= 0; i10--) {
            int i11 = bArr[i10] & 255;
            int i12 = GROUP_ORDER[i10] & 255;
            if (i11 != i12) {
                return i11 < i12;
            }
        }
        return false;
    }

    private static long load3(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 2] & 255)) << 16) | (((long) bArr[i10]) & 255) | (((long) (bArr[i10 + 1] & 255)) << 8);
    }

    private static long load4(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 3] & 255)) << 24) | load3(bArr, i10);
    }

    private static void mulAdd(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        long jLoad3 = load3(bArr2, 0) & 2097151;
        long jLoad4 = (load4(bArr2, 2) >> 5) & 2097151;
        long jLoad32 = (load3(bArr2, 5) >> 2) & 2097151;
        long jLoad42 = (load4(bArr2, 7) >> 7) & 2097151;
        long jLoad43 = (load4(bArr2, 10) >> 4) & 2097151;
        long jLoad33 = (load3(bArr2, 13) >> 1) & 2097151;
        long jLoad44 = (load4(bArr2, 15) >> 6) & 2097151;
        long jLoad34 = (load3(bArr2, 18) >> 3) & 2097151;
        long jLoad35 = load3(bArr2, 21) & 2097151;
        long jLoad45 = (load4(bArr2, 23) >> 5) & 2097151;
        long jLoad36 = (load3(bArr2, 26) >> 2) & 2097151;
        long jLoad46 = load4(bArr2, 28) >> 7;
        long jLoad37 = load3(bArr3, 0) & 2097151;
        long jLoad47 = (load4(bArr3, 2) >> 5) & 2097151;
        long jLoad38 = (load3(bArr3, 5) >> 2) & 2097151;
        long jLoad48 = (load4(bArr3, 7) >> 7) & 2097151;
        long jLoad49 = (load4(bArr3, 10) >> 4) & 2097151;
        long jLoad39 = (load3(bArr3, 13) >> 1) & 2097151;
        long jLoad410 = (load4(bArr3, 15) >> 6) & 2097151;
        long jLoad310 = (load3(bArr3, 18) >> 3) & 2097151;
        long jLoad311 = load3(bArr3, 21) & 2097151;
        long jLoad411 = (load4(bArr3, 23) >> 5) & 2097151;
        long jLoad312 = (load3(bArr3, 26) >> 2) & 2097151;
        long jLoad412 = load4(bArr3, 28) >> 7;
        long jLoad313 = load3(bArr4, 0) & 2097151;
        long jLoad413 = (load4(bArr4, 2) >> 5) & 2097151;
        long jLoad314 = (load3(bArr4, 5) >> 2) & 2097151;
        long jLoad414 = (load4(bArr4, 7) >> 7) & 2097151;
        long jLoad415 = (load4(bArr4, 10) >> 4) & 2097151;
        long jLoad315 = (load3(bArr4, 13) >> 1) & 2097151;
        long jLoad416 = (load4(bArr4, 15) >> 6) & 2097151;
        long jLoad316 = (load3(bArr4, 18) >> 3) & 2097151;
        long jLoad317 = load3(bArr4, 21) & 2097151;
        long j10 = jLoad313 + (jLoad3 * jLoad37);
        long j11 = jLoad413 + (jLoad3 * jLoad47) + (jLoad4 * jLoad37);
        long j12 = jLoad314 + (jLoad3 * jLoad38) + (jLoad4 * jLoad47) + (jLoad32 * jLoad37);
        long j13 = jLoad414 + (jLoad3 * jLoad48) + (jLoad4 * jLoad38) + (jLoad32 * jLoad47) + (jLoad42 * jLoad37);
        long j14 = jLoad415 + (jLoad3 * jLoad49) + (jLoad4 * jLoad48) + (jLoad32 * jLoad38) + (jLoad42 * jLoad47) + (jLoad43 * jLoad37);
        long j15 = jLoad315 + (jLoad3 * jLoad39) + (jLoad4 * jLoad49) + (jLoad32 * jLoad48) + (jLoad42 * jLoad38) + (jLoad43 * jLoad47) + (jLoad33 * jLoad37);
        long j16 = jLoad416 + (jLoad3 * jLoad410) + (jLoad4 * jLoad39) + (jLoad32 * jLoad49) + (jLoad42 * jLoad48) + (jLoad43 * jLoad38) + (jLoad33 * jLoad47) + (jLoad44 * jLoad37);
        long j17 = jLoad316 + (jLoad3 * jLoad310) + (jLoad4 * jLoad410) + (jLoad32 * jLoad39) + (jLoad42 * jLoad49) + (jLoad43 * jLoad48) + (jLoad33 * jLoad38) + (jLoad44 * jLoad47) + (jLoad34 * jLoad37);
        long j18 = jLoad317 + (jLoad3 * jLoad311) + (jLoad4 * jLoad310) + (jLoad32 * jLoad410) + (jLoad42 * jLoad39) + (jLoad43 * jLoad49) + (jLoad33 * jLoad48) + (jLoad44 * jLoad38) + (jLoad34 * jLoad47) + (jLoad35 * jLoad37);
        long jLoad417 = ((load4(bArr4, 23) >> 5) & 2097151) + (jLoad3 * jLoad411) + (jLoad4 * jLoad311) + (jLoad32 * jLoad310) + (jLoad42 * jLoad410) + (jLoad43 * jLoad39) + (jLoad33 * jLoad49) + (jLoad44 * jLoad48) + (jLoad34 * jLoad38) + (jLoad35 * jLoad47) + (jLoad45 * jLoad37);
        long jLoad318 = ((load3(bArr4, 26) >> 2) & 2097151) + (jLoad3 * jLoad312) + (jLoad4 * jLoad411) + (jLoad32 * jLoad311) + (jLoad42 * jLoad310) + (jLoad43 * jLoad410) + (jLoad33 * jLoad39) + (jLoad44 * jLoad49) + (jLoad34 * jLoad48) + (jLoad35 * jLoad38) + (jLoad45 * jLoad47) + (jLoad36 * jLoad37);
        long jLoad418 = (load4(bArr4, 28) >> 7) + (jLoad3 * jLoad412) + (jLoad4 * jLoad312) + (jLoad32 * jLoad411) + (jLoad42 * jLoad311) + (jLoad43 * jLoad310) + (jLoad33 * jLoad410) + (jLoad44 * jLoad39) + (jLoad34 * jLoad49) + (jLoad35 * jLoad48) + (jLoad45 * jLoad38) + (jLoad36 * jLoad47) + (jLoad37 * jLoad46);
        long j19 = (jLoad4 * jLoad412) + (jLoad32 * jLoad312) + (jLoad42 * jLoad411) + (jLoad43 * jLoad311) + (jLoad33 * jLoad310) + (jLoad44 * jLoad410) + (jLoad34 * jLoad39) + (jLoad35 * jLoad49) + (jLoad45 * jLoad48) + (jLoad36 * jLoad38) + (jLoad47 * jLoad46);
        long j20 = (jLoad32 * jLoad412) + (jLoad42 * jLoad312) + (jLoad43 * jLoad411) + (jLoad33 * jLoad311) + (jLoad44 * jLoad310) + (jLoad34 * jLoad410) + (jLoad35 * jLoad39) + (jLoad45 * jLoad49) + (jLoad36 * jLoad48) + (jLoad38 * jLoad46);
        long j21 = (jLoad42 * jLoad412) + (jLoad43 * jLoad312) + (jLoad33 * jLoad411) + (jLoad44 * jLoad311) + (jLoad34 * jLoad310) + (jLoad35 * jLoad410) + (jLoad45 * jLoad39) + (jLoad36 * jLoad49) + (jLoad48 * jLoad46);
        long j22 = (jLoad43 * jLoad412) + (jLoad33 * jLoad312) + (jLoad44 * jLoad411) + (jLoad34 * jLoad311) + (jLoad35 * jLoad310) + (jLoad45 * jLoad410) + (jLoad36 * jLoad39) + (jLoad49 * jLoad46);
        long j23 = (jLoad33 * jLoad412) + (jLoad44 * jLoad312) + (jLoad34 * jLoad411) + (jLoad35 * jLoad311) + (jLoad45 * jLoad310) + (jLoad36 * jLoad410) + (jLoad39 * jLoad46);
        long j24 = (jLoad44 * jLoad412) + (jLoad34 * jLoad312) + (jLoad35 * jLoad411) + (jLoad45 * jLoad311) + (jLoad36 * jLoad310) + (jLoad410 * jLoad46);
        long j25 = (jLoad34 * jLoad412) + (jLoad35 * jLoad312) + (jLoad45 * jLoad411) + (jLoad36 * jLoad311) + (jLoad310 * jLoad46);
        long j26 = (jLoad35 * jLoad412) + (jLoad45 * jLoad312) + (jLoad36 * jLoad411) + (jLoad311 * jLoad46);
        long j27 = (jLoad45 * jLoad412) + (jLoad36 * jLoad312) + (jLoad411 * jLoad46);
        long j28 = (jLoad36 * jLoad412) + (jLoad312 * jLoad46);
        long j29 = jLoad46 * jLoad412;
        long j30 = (j10 + 1048576) >> 21;
        long j31 = j11 + j30;
        long j32 = j10 - (j30 << 21);
        long j33 = (j12 + 1048576) >> 21;
        long j34 = j13 + j33;
        long j35 = j12 - (j33 << 21);
        long j36 = (j14 + 1048576) >> 21;
        long j37 = j15 + j36;
        long j38 = j14 - (j36 << 21);
        long j39 = (j16 + 1048576) >> 21;
        long j40 = j17 + j39;
        long j41 = j16 - (j39 << 21);
        long j42 = (j18 + 1048576) >> 21;
        long j43 = jLoad417 + j42;
        long j44 = j18 - (j42 << 21);
        long j45 = (jLoad318 + 1048576) >> 21;
        long j46 = jLoad418 + j45;
        long j47 = jLoad318 - (j45 << 21);
        long j48 = (j19 + 1048576) >> 21;
        long j49 = j20 + j48;
        long j50 = j19 - (j48 << 21);
        long j51 = (j21 + 1048576) >> 21;
        long j52 = j22 + j51;
        long j53 = j21 - (j51 << 21);
        long j54 = (j23 + 1048576) >> 21;
        long j55 = j24 + j54;
        long j56 = j23 - (j54 << 21);
        long j57 = (j25 + 1048576) >> 21;
        long j58 = j26 + j57;
        long j59 = j25 - (j57 << 21);
        long j60 = (j27 + 1048576) >> 21;
        long j61 = j28 + j60;
        long j62 = j27 - (j60 << 21);
        long j63 = (j29 + 1048576) >> 21;
        long j64 = (j31 + 1048576) >> 21;
        long j65 = j35 + j64;
        long j66 = j31 - (j64 << 21);
        long j67 = (j34 + 1048576) >> 21;
        long j68 = j38 + j67;
        long j69 = j34 - (j67 << 21);
        long j70 = (j37 + 1048576) >> 21;
        long j71 = j41 + j70;
        long j72 = j37 - (j70 << 21);
        long j73 = (j40 + 1048576) >> 21;
        long j74 = j44 + j73;
        long j75 = j40 - (j73 << 21);
        long j76 = (j43 + 1048576) >> 21;
        long j77 = j47 + j76;
        long j78 = j43 - (j76 << 21);
        long j79 = (j46 + 1048576) >> 21;
        long j80 = j50 + j79;
        long j81 = j46 - (j79 << 21);
        long j82 = (j49 + 1048576) >> 21;
        long j83 = j53 + j82;
        long j84 = j49 - (j82 << 21);
        long j85 = (j52 + 1048576) >> 21;
        long j86 = j56 + j85;
        long j87 = j52 - (j85 << 21);
        long j88 = (j55 + 1048576) >> 21;
        long j89 = j59 + j88;
        long j90 = j55 - (j88 << 21);
        long j91 = (j58 + 1048576) >> 21;
        long j92 = j62 + j91;
        long j93 = j58 - (j91 << 21);
        long j94 = (j61 + 1048576) >> 21;
        long j95 = (j29 - (j63 << 21)) + j94;
        long j96 = j61 - (j94 << 21);
        long j97 = j87 + (j63 * 136657);
        long j98 = j86 - (j63 * 683901);
        long j99 = ((j84 + (j63 * 654183)) - (j95 * 997805)) + (j96 * 136657);
        long j100 = ((j83 - (j63 * 997805)) + (j95 * 136657)) - (j96 * 683901);
        long j101 = ((((j81 + (j63 * 666643)) + (j95 * 470296)) + (j96 * 654183)) - (j92 * 997805)) + (j93 * 136657);
        long j102 = ((((j80 + (j63 * 470296)) + (j95 * 654183)) - (j96 * 997805)) + (j92 * 136657)) - (j93 * 683901);
        long j103 = j71 + (j89 * 666643);
        long j104 = j74 + (j92 * 666643) + (j93 * 470296) + (j89 * 654183);
        long j105 = ((((j77 + (j95 * 666643)) + (j96 * 470296)) + (j92 * 654183)) - (j93 * 997805)) + (j89 * 136657);
        long j106 = (j103 + 1048576) >> 21;
        long j107 = j75 + (j93 * 666643) + (j89 * 470296) + j106;
        long j108 = j103 - (j106 << 21);
        long j109 = (j104 + 1048576) >> 21;
        long j110 = ((((j78 + (j96 * 666643)) + (j92 * 470296)) + (j93 * 654183)) - (j89 * 997805)) + j109;
        long j111 = j104 - (j109 << 21);
        long j112 = (j105 + 1048576) >> 21;
        long j113 = (j101 - (j89 * 683901)) + j112;
        long j114 = j105 - (j112 << 21);
        long j115 = (j102 + 1048576) >> 21;
        long j116 = (j99 - (j92 * 683901)) + j115;
        long j117 = j102 - (j115 << 21);
        long j118 = (j100 + 1048576) >> 21;
        long j119 = (j97 - (j95 * 683901)) + j118;
        long j120 = j100 - (j118 << 21);
        long j121 = (j98 + 1048576) >> 21;
        long j122 = j90 + j121;
        long j123 = j98 - (j121 << 21);
        long j124 = (j107 + 1048576) >> 21;
        long j125 = j111 + j124;
        long j126 = j107 - (j124 << 21);
        long j127 = (j110 + 1048576) >> 21;
        long j128 = j114 + j127;
        long j129 = j110 - (j127 << 21);
        long j130 = (j113 + 1048576) >> 21;
        long j131 = j117 + j130;
        long j132 = j113 - (j130 << 21);
        long j133 = (j116 + 1048576) >> 21;
        long j134 = j120 + j133;
        long j135 = j116 - (j133 << 21);
        long j136 = (j119 + 1048576) >> 21;
        long j137 = j123 + j136;
        long j138 = j119 - (j136 << 21);
        long j139 = j128 - (j122 * 683901);
        long j140 = ((j125 - (j122 * 997805)) + (j137 * 136657)) - (j138 * 683901);
        long j141 = ((((j108 + (j122 * 470296)) + (j137 * 654183)) - (j138 * 997805)) + (j134 * 136657)) - (j135 * 683901);
        long j142 = j32 + (j131 * 666643);
        long j143 = j65 + (j134 * 666643) + (j135 * 470296) + (j131 * 654183);
        long j144 = ((((j68 + (j137 * 666643)) + (j138 * 470296)) + (j134 * 654183)) - (j135 * 997805)) + (j131 * 136657);
        long j145 = (j142 + 1048576) >> 21;
        long j146 = j66 + (j135 * 666643) + (j131 * 470296) + j145;
        long j147 = j142 - (j145 << 21);
        long j148 = (j143 + 1048576) >> 21;
        long j149 = ((((j69 + (j138 * 666643)) + (j134 * 470296)) + (j135 * 654183)) - (j131 * 997805)) + j148;
        long j150 = j143 - (j148 << 21);
        long j151 = (j144 + 1048576) >> 21;
        long j152 = ((((((j72 + (j122 * 666643)) + (j137 * 470296)) + (j138 * 654183)) - (j134 * 997805)) + (j135 * 136657)) - (j131 * 683901)) + j151;
        long j153 = j144 - (j151 << 21);
        long j154 = (j141 + 1048576) >> 21;
        long j155 = ((((j126 + (j122 * 654183)) - (j137 * 997805)) + (j138 * 136657)) - (j134 * 683901)) + j154;
        long j156 = j141 - (j154 << 21);
        long j157 = (j140 + 1048576) >> 21;
        long j158 = ((j129 + (j122 * 136657)) - (j137 * 683901)) + j157;
        long j159 = j140 - (j157 << 21);
        long j160 = (j139 + 1048576) >> 21;
        long j161 = j132 + j160;
        long j162 = j139 - (j160 << 21);
        long j163 = (j146 + 1048576) >> 21;
        long j164 = j150 + j163;
        long j165 = j146 - (j163 << 21);
        long j166 = (j149 + 1048576) >> 21;
        long j167 = j153 + j166;
        long j168 = j149 - (j166 << 21);
        long j169 = (j152 + 1048576) >> 21;
        long j170 = j156 + j169;
        long j171 = j152 - (j169 << 21);
        long j172 = (j155 + 1048576) >> 21;
        long j173 = j159 + j172;
        long j174 = j155 - (j172 << 21);
        long j175 = (j158 + 1048576) >> 21;
        long j176 = (j161 + 1048576) >> 21;
        long j177 = j161 - (j176 << 21);
        long j178 = j147 + (j176 * 666643);
        long j179 = j165 + (j176 * 470296);
        long j180 = j164 + (j176 * 654183);
        long j181 = j168 - (j176 * 997805);
        long j182 = j167 + (j176 * 136657);
        long j183 = j171 - (j176 * 683901);
        long j184 = j178 >> 21;
        long j185 = j179 + j184;
        long j186 = j178 - (j184 << 21);
        long j187 = j185 >> 21;
        long j188 = j180 + j187;
        long j189 = j185 - (j187 << 21);
        long j190 = j188 >> 21;
        long j191 = j181 + j190;
        long j192 = j188 - (j190 << 21);
        long j193 = j191 >> 21;
        long j194 = j182 + j193;
        long j195 = j191 - (j193 << 21);
        long j196 = j194 >> 21;
        long j197 = j183 + j196;
        long j198 = j194 - (j196 << 21);
        long j199 = j197 >> 21;
        long j200 = j170 + j199;
        long j201 = j197 - (j199 << 21);
        long j202 = j200 >> 21;
        long j203 = j174 + j202;
        long j204 = j200 - (j202 << 21);
        long j205 = j203 >> 21;
        long j206 = j173 + j205;
        long j207 = j203 - (j205 << 21);
        long j208 = j206 >> 21;
        long j209 = (j158 - (j175 << 21)) + j208;
        long j210 = j206 - (j208 << 21);
        long j211 = j209 >> 21;
        long j212 = j162 + j175 + j211;
        long j213 = j209 - (j211 << 21);
        long j214 = j212 >> 21;
        long j215 = j177 + j214;
        long j216 = j212 - (j214 << 21);
        long j217 = j215 >> 21;
        long j218 = j215 - (j217 << 21);
        long j219 = j186 + (666643 * j217);
        long j220 = j189 + (470296 * j217);
        long j221 = j192 + (654183 * j217);
        long j222 = j195 - (997805 * j217);
        long j223 = j198 + (136657 * j217);
        long j224 = j201 - (j217 * 683901);
        long j225 = j219 >> 21;
        long j226 = j220 + j225;
        long j227 = j226 >> 21;
        long j228 = j221 + j227;
        long j229 = j226 - (j227 << 21);
        long j230 = j228 >> 21;
        long j231 = j222 + j230;
        long j232 = j228 - (j230 << 21);
        long j233 = j231 >> 21;
        long j234 = j223 + j233;
        long j235 = j231 - (j233 << 21);
        long j236 = j234 >> 21;
        long j237 = j224 + j236;
        long j238 = j234 - (j236 << 21);
        long j239 = j237 >> 21;
        long j240 = j204 + j239;
        long j241 = j237 - (j239 << 21);
        long j242 = j240 >> 21;
        long j243 = j207 + j242;
        long j244 = j240 - (j242 << 21);
        long j245 = j243 >> 21;
        long j246 = j210 + j245;
        long j247 = j243 - (j245 << 21);
        long j248 = j246 >> 21;
        long j249 = j213 + j248;
        long j250 = j249 >> 21;
        long j251 = j216 + j250;
        long j252 = j249 - (j250 << 21);
        long j253 = j251 >> 21;
        long j254 = j218 + j253;
        long j255 = j251 - (j253 << 21);
        bArr[0] = (byte) (j219 - (j225 << 21));
        bArr[1] = (byte) (r0 >> 8);
        bArr[2] = (byte) ((r0 >> 16) | (j229 << 5));
        bArr[3] = (byte) (j229 >> 3);
        bArr[4] = (byte) (j229 >> 11);
        bArr[5] = (byte) ((j229 >> 19) | (j232 << 2));
        bArr[6] = (byte) (j232 >> 6);
        bArr[7] = (byte) ((j232 >> 14) | (j235 << 7));
        bArr[8] = (byte) (j235 >> 1);
        bArr[9] = (byte) (j235 >> 9);
        bArr[10] = (byte) ((j235 >> 17) | (j238 << 4));
        bArr[11] = (byte) (j238 >> 4);
        bArr[12] = (byte) (j238 >> 12);
        bArr[13] = (byte) ((j238 >> 20) | (j241 << 1));
        bArr[14] = (byte) (j241 >> 7);
        bArr[15] = (byte) ((j241 >> 15) | (j244 << 6));
        bArr[16] = (byte) (j244 >> 2);
        bArr[17] = (byte) (j244 >> 10);
        bArr[18] = (byte) ((j244 >> 18) | (j247 << 3));
        bArr[19] = (byte) (j247 >> 5);
        bArr[20] = (byte) (j247 >> 13);
        bArr[21] = (byte) (j246 - (j248 << 21));
        bArr[22] = (byte) (r4 >> 8);
        bArr[23] = (byte) ((r4 >> 16) | (j252 << 5));
        bArr[24] = (byte) (j252 >> 3);
        bArr[25] = (byte) (j252 >> 11);
        bArr[26] = (byte) ((j252 >> 19) | (j255 << 2));
        bArr[27] = (byte) (j255 >> 6);
        bArr[28] = (byte) ((j255 >> 14) | (j254 << 7));
        bArr[29] = (byte) (j254 >> 1);
        bArr[30] = (byte) (j254 >> 9);
        bArr[31] = (byte) (j254 >> 17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void neg(long[] jArr, long[] jArr2) {
        for (int i10 = 0; i10 < jArr2.length; i10++) {
            jArr[i10] = -jArr2[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pow2252m3(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        Field25519.square(jArr3, jArr2);
        Field25519.square(jArr4, jArr3);
        Field25519.square(jArr4, jArr4);
        Field25519.mult(jArr4, jArr2, jArr4);
        Field25519.mult(jArr3, jArr3, jArr4);
        Field25519.square(jArr3, jArr3);
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i10 = 1; i10 < 5; i10++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i11 = 1; i11 < 10; i11++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr4, jArr4, jArr3);
        Field25519.square(jArr5, jArr4);
        for (int i12 = 1; i12 < 20; i12++) {
            Field25519.square(jArr5, jArr5);
        }
        Field25519.mult(jArr4, jArr5, jArr4);
        Field25519.square(jArr4, jArr4);
        for (int i13 = 1; i13 < 10; i13++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i14 = 1; i14 < 50; i14++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr4, jArr4, jArr3);
        Field25519.square(jArr5, jArr4);
        for (int i15 = 1; i15 < 100; i15++) {
            Field25519.square(jArr5, jArr5);
        }
        Field25519.mult(jArr4, jArr5, jArr4);
        Field25519.square(jArr4, jArr4);
        for (int i16 = 1; i16 < 50; i16++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr3, jArr3);
        Field25519.square(jArr3, jArr3);
        Field25519.mult(jArr, jArr3, jArr2);
    }

    private static void reduce(byte[] bArr) {
        long jLoad3 = load3(bArr, 0) & 2097151;
        long jLoad4 = (load4(bArr, 2) >> 5) & 2097151;
        long jLoad32 = (load3(bArr, 5) >> 2) & 2097151;
        long jLoad42 = (load4(bArr, 7) >> 7) & 2097151;
        long jLoad43 = (load4(bArr, 10) >> 4) & 2097151;
        long jLoad33 = (load3(bArr, 13) >> 1) & 2097151;
        long jLoad44 = (load4(bArr, 15) >> 6) & 2097151;
        long jLoad34 = (load3(bArr, 18) >> 3) & 2097151;
        long jLoad35 = load3(bArr, 21) & 2097151;
        long jLoad45 = (load4(bArr, 23) >> 5) & 2097151;
        long jLoad36 = (load3(bArr, 26) >> 2) & 2097151;
        long jLoad46 = (load4(bArr, 28) >> 7) & 2097151;
        long jLoad47 = (load4(bArr, 31) >> 4) & 2097151;
        long jLoad37 = (load3(bArr, 34) >> 1) & 2097151;
        long jLoad48 = (load4(bArr, 36) >> 6) & 2097151;
        long jLoad38 = (load3(bArr, 39) >> 3) & 2097151;
        long jLoad39 = load3(bArr, 42) & 2097151;
        long jLoad49 = (load4(bArr, 44) >> 5) & 2097151;
        long jLoad310 = (load3(bArr, 47) >> 2) & 2097151;
        long jLoad410 = (load4(bArr, 49) >> 7) & 2097151;
        long jLoad411 = (load4(bArr, 52) >> 4) & 2097151;
        long jLoad311 = (load3(bArr, 55) >> 1) & 2097151;
        long jLoad412 = (load4(bArr, 57) >> 6) & 2097151;
        long jLoad413 = load4(bArr, 60) >> 3;
        long j10 = jLoad39 - (jLoad413 * 683901);
        long j11 = ((jLoad48 - (jLoad413 * 997805)) + (jLoad412 * 136657)) - (jLoad311 * 683901);
        long j12 = ((((jLoad47 + (jLoad413 * 470296)) + (jLoad412 * 654183)) - (jLoad311 * 997805)) + (jLoad411 * 136657)) - (jLoad410 * 683901);
        long j13 = jLoad44 + (jLoad310 * 666643);
        long j14 = jLoad34 + (jLoad410 * 666643) + (jLoad310 * 470296);
        long j15 = jLoad35 + (jLoad411 * 666643) + (jLoad410 * 470296) + (jLoad310 * 654183);
        long j16 = (((jLoad45 + (jLoad311 * 666643)) + (jLoad411 * 470296)) + (jLoad410 * 654183)) - (jLoad310 * 997805);
        long j17 = ((((jLoad36 + (jLoad412 * 666643)) + (jLoad311 * 470296)) + (jLoad411 * 654183)) - (jLoad410 * 997805)) + (jLoad310 * 136657);
        long j18 = (((((jLoad46 + (jLoad413 * 666643)) + (jLoad412 * 470296)) + (jLoad311 * 654183)) - (jLoad411 * 997805)) + (jLoad410 * 136657)) - (jLoad310 * 683901);
        long j19 = (j13 + 1048576) >> 21;
        long j20 = j14 + j19;
        long j21 = j13 - (j19 << 21);
        long j22 = (j15 + 1048576) >> 21;
        long j23 = j16 + j22;
        long j24 = j15 - (j22 << 21);
        long j25 = (j17 + 1048576) >> 21;
        long j26 = j18 + j25;
        long j27 = j17 - (j25 << 21);
        long j28 = (j12 + 1048576) >> 21;
        long j29 = ((((jLoad37 + (jLoad413 * 654183)) - (jLoad412 * 997805)) + (jLoad311 * 136657)) - (jLoad411 * 683901)) + j28;
        long j30 = j12 - (j28 << 21);
        long j31 = (j11 + 1048576) >> 21;
        long j32 = ((jLoad38 + (jLoad413 * 136657)) - (jLoad412 * 683901)) + j31;
        long j33 = j11 - (j31 << 21);
        long j34 = (j10 + 1048576) >> 21;
        long j35 = jLoad49 + j34;
        long j36 = j10 - (j34 << 21);
        long j37 = (j20 + 1048576) >> 21;
        long j38 = j24 + j37;
        long j39 = j20 - (j37 << 21);
        long j40 = (j23 + 1048576) >> 21;
        long j41 = j27 + j40;
        long j42 = j23 - (j40 << 21);
        long j43 = (j26 + 1048576) >> 21;
        long j44 = j30 + j43;
        long j45 = j26 - (j43 << 21);
        long j46 = (j29 + 1048576) >> 21;
        long j47 = j33 + j46;
        long j48 = j29 - (j46 << 21);
        long j49 = (j32 + 1048576) >> 21;
        long j50 = j36 + j49;
        long j51 = j32 - (j49 << 21);
        long j52 = j41 - (j35 * 683901);
        long j53 = ((j38 - (j35 * 997805)) + (j50 * 136657)) - (j51 * 683901);
        long j54 = ((((j21 + (j35 * 470296)) + (j50 * 654183)) - (j51 * 997805)) + (j47 * 136657)) - (j48 * 683901);
        long j55 = jLoad3 + (j44 * 666643);
        long j56 = jLoad4 + (j48 * 666643) + (j44 * 470296);
        long j57 = jLoad32 + (j47 * 666643) + (j48 * 470296) + (j44 * 654183);
        long j58 = (((jLoad42 + (j51 * 666643)) + (j47 * 470296)) + (j48 * 654183)) - (j44 * 997805);
        long j59 = ((((jLoad43 + (j50 * 666643)) + (j51 * 470296)) + (j47 * 654183)) - (j48 * 997805)) + (j44 * 136657);
        long j60 = (((((jLoad33 + (j35 * 666643)) + (j50 * 470296)) + (j51 * 654183)) - (j47 * 997805)) + (j48 * 136657)) - (j44 * 683901);
        long j61 = (j55 + 1048576) >> 21;
        long j62 = j56 + j61;
        long j63 = j55 - (j61 << 21);
        long j64 = (j57 + 1048576) >> 21;
        long j65 = j58 + j64;
        long j66 = j57 - (j64 << 21);
        long j67 = (j59 + 1048576) >> 21;
        long j68 = j60 + j67;
        long j69 = j59 - (j67 << 21);
        long j70 = (j54 + 1048576) >> 21;
        long j71 = ((((j39 + (j35 * 654183)) - (j50 * 997805)) + (j51 * 136657)) - (j47 * 683901)) + j70;
        long j72 = j54 - (j70 << 21);
        long j73 = (j53 + 1048576) >> 21;
        long j74 = ((j42 + (j35 * 136657)) - (j50 * 683901)) + j73;
        long j75 = j53 - (j73 << 21);
        long j76 = (j52 + 1048576) >> 21;
        long j77 = j45 + j76;
        long j78 = j52 - (j76 << 21);
        long j79 = (j62 + 1048576) >> 21;
        long j80 = j66 + j79;
        long j81 = j62 - (j79 << 21);
        long j82 = (j65 + 1048576) >> 21;
        long j83 = j69 + j82;
        long j84 = j65 - (j82 << 21);
        long j85 = (j68 + 1048576) >> 21;
        long j86 = j72 + j85;
        long j87 = j68 - (j85 << 21);
        long j88 = (j71 + 1048576) >> 21;
        long j89 = j75 + j88;
        long j90 = j71 - (j88 << 21);
        long j91 = (j74 + 1048576) >> 21;
        long j92 = (j77 + 1048576) >> 21;
        long j93 = j77 - (j92 << 21);
        long j94 = j63 + (j92 * 666643);
        long j95 = j81 + (j92 * 470296);
        long j96 = j80 + (j92 * 654183);
        long j97 = j84 - (j92 * 997805);
        long j98 = j83 + (j92 * 136657);
        long j99 = j87 - (j92 * 683901);
        long j100 = j94 >> 21;
        long j101 = j95 + j100;
        long j102 = j94 - (j100 << 21);
        long j103 = j101 >> 21;
        long j104 = j96 + j103;
        long j105 = j101 - (j103 << 21);
        long j106 = j104 >> 21;
        long j107 = j97 + j106;
        long j108 = j104 - (j106 << 21);
        long j109 = j107 >> 21;
        long j110 = j98 + j109;
        long j111 = j107 - (j109 << 21);
        long j112 = j110 >> 21;
        long j113 = j99 + j112;
        long j114 = j110 - (j112 << 21);
        long j115 = j113 >> 21;
        long j116 = j86 + j115;
        long j117 = j113 - (j115 << 21);
        long j118 = j116 >> 21;
        long j119 = j90 + j118;
        long j120 = j116 - (j118 << 21);
        long j121 = j119 >> 21;
        long j122 = j89 + j121;
        long j123 = j119 - (j121 << 21);
        long j124 = j122 >> 21;
        long j125 = (j74 - (j91 << 21)) + j124;
        long j126 = j122 - (j124 << 21);
        long j127 = j125 >> 21;
        long j128 = j78 + j91 + j127;
        long j129 = j125 - (j127 << 21);
        long j130 = j128 >> 21;
        long j131 = j93 + j130;
        long j132 = j128 - (j130 << 21);
        long j133 = j131 >> 21;
        long j134 = j131 - (j133 << 21);
        long j135 = j102 + (666643 * j133);
        long j136 = j105 + (470296 * j133);
        long j137 = j108 + (654183 * j133);
        long j138 = j111 - (997805 * j133);
        long j139 = j114 + (136657 * j133);
        long j140 = j117 - (j133 * 683901);
        long j141 = j135 >> 21;
        long j142 = j136 + j141;
        long j143 = j135 - (j141 << 21);
        long j144 = j142 >> 21;
        long j145 = j137 + j144;
        long j146 = j142 - (j144 << 21);
        long j147 = j145 >> 21;
        long j148 = j138 + j147;
        long j149 = j145 - (j147 << 21);
        long j150 = j148 >> 21;
        long j151 = j139 + j150;
        long j152 = j148 - (j150 << 21);
        long j153 = j151 >> 21;
        long j154 = j140 + j153;
        long j155 = j151 - (j153 << 21);
        long j156 = j154 >> 21;
        long j157 = j120 + j156;
        long j158 = j154 - (j156 << 21);
        long j159 = j157 >> 21;
        long j160 = j123 + j159;
        long j161 = j157 - (j159 << 21);
        long j162 = j160 >> 21;
        long j163 = j126 + j162;
        long j164 = j160 - (j162 << 21);
        long j165 = j163 >> 21;
        long j166 = j129 + j165;
        long j167 = j163 - (j165 << 21);
        long j168 = j166 >> 21;
        long j169 = j132 + j168;
        long j170 = j166 - (j168 << 21);
        long j171 = j169 >> 21;
        long j172 = j134 + j171;
        long j173 = j169 - (j171 << 21);
        bArr[0] = (byte) j143;
        bArr[1] = (byte) (j143 >> 8);
        bArr[2] = (byte) ((j143 >> 16) | (j146 << 5));
        bArr[3] = (byte) (j146 >> 3);
        bArr[4] = (byte) (j146 >> 11);
        bArr[5] = (byte) ((j146 >> 19) | (j149 << 2));
        bArr[6] = (byte) (j149 >> 6);
        bArr[7] = (byte) ((j149 >> 14) | (j152 << 7));
        bArr[8] = (byte) (j152 >> 1);
        bArr[9] = (byte) (j152 >> 9);
        bArr[10] = (byte) ((j152 >> 17) | (j155 << 4));
        bArr[11] = (byte) (j155 >> 4);
        bArr[12] = (byte) (j155 >> 12);
        bArr[13] = (byte) ((j155 >> 20) | (j158 << 1));
        bArr[14] = (byte) (j158 >> 7);
        bArr[15] = (byte) ((j158 >> 15) | (j161 << 6));
        bArr[16] = (byte) (j161 >> 2);
        bArr[17] = (byte) (j161 >> 10);
        bArr[18] = (byte) ((j161 >> 18) | (j164 << 3));
        bArr[19] = (byte) (j164 >> 5);
        bArr[20] = (byte) (j164 >> 13);
        bArr[21] = (byte) j167;
        bArr[22] = (byte) (j167 >> 8);
        bArr[23] = (byte) ((j167 >> 16) | (j170 << 5));
        bArr[24] = (byte) (j170 >> 3);
        bArr[25] = (byte) (j170 >> 11);
        bArr[26] = (byte) ((j170 >> 19) | (j173 << 2));
        bArr[27] = (byte) (j173 >> 6);
        bArr[28] = (byte) ((j173 >> 14) | (j172 << 7));
        bArr[29] = (byte) (j172 >> 1);
        bArr[30] = (byte) (j172 >> 9);
        bArr[31] = (byte) (j172 >> 17);
    }

    private static XYZ scalarMultWithBase(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[64];
        int i11 = 0;
        while (true) {
            if (i11 >= 32) {
                break;
            }
            int i12 = i11 * 2;
            bArr2[i12] = (byte) (bArr[i11] & Ascii.SI);
            bArr2[i12 + 1] = (byte) (((bArr[i11] & 255) >> 4) & 15);
            i11++;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < 63) {
            byte b10 = (byte) (bArr2[i13] + i14);
            bArr2[i13] = b10;
            int i15 = (b10 + 8) >> 4;
            bArr2[i13] = (byte) (b10 - (i15 << 4));
            i13++;
            i14 = i15;
        }
        bArr2[63] = (byte) (bArr2[63] + i14);
        PartialXYZT partialXYZT = new PartialXYZT(NEUTRAL);
        XYZT xyzt = new XYZT();
        for (i10 = 1; i10 < 64; i10 += 2) {
            CachedXYT cachedXYT = new CachedXYT(CACHED_NEUTRAL);
            select(cachedXYT, i10 / 2, bArr2[i10]);
            add(partialXYZT, XYZT.fromPartialXYZT(xyzt, partialXYZT), cachedXYT);
        }
        XYZ xyz = new XYZ();
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        for (int i16 = 0; i16 < 64; i16 += 2) {
            CachedXYT cachedXYT2 = new CachedXYT(CACHED_NEUTRAL);
            select(cachedXYT2, i16 / 2, bArr2[i16]);
            add(partialXYZT, XYZT.fromPartialXYZT(xyzt, partialXYZT), cachedXYT2);
        }
        XYZ xyz2 = new XYZ(partialXYZT);
        if (xyz2.isOnCurve()) {
            return xyz2;
        }
        throw new IllegalStateException("arithmetic error in scalar multiplication");
    }

    public static byte[] scalarMultWithBaseToBytes(byte[] bArr) {
        return scalarMultWithBase(bArr).toBytes();
    }

    private static void select(CachedXYT cachedXYT, int i10, byte b10) {
        int i11 = (b10 & 255) >> 7;
        int i12 = b10 - (((-i11) & b10) << 1);
        CachedXYT[][] cachedXYTArr = Ed25519Constants.B_TABLE;
        cachedXYT.copyConditional(cachedXYTArr[i10][0], eq(i12, 1));
        cachedXYT.copyConditional(cachedXYTArr[i10][1], eq(i12, 2));
        cachedXYT.copyConditional(cachedXYTArr[i10][2], eq(i12, 3));
        cachedXYT.copyConditional(cachedXYTArr[i10][3], eq(i12, 4));
        cachedXYT.copyConditional(cachedXYTArr[i10][4], eq(i12, 5));
        cachedXYT.copyConditional(cachedXYTArr[i10][5], eq(i12, 6));
        cachedXYT.copyConditional(cachedXYTArr[i10][6], eq(i12, 7));
        cachedXYT.copyConditional(cachedXYTArr[i10][7], eq(i12, 8));
        long[] jArrCopyOf = Arrays.copyOf(cachedXYT.yMinusX, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(cachedXYT.yPlusX, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(cachedXYT.t2d, 10);
        neg(jArrCopyOf3, jArrCopyOf3);
        cachedXYT.copyConditional(new CachedXYT(jArrCopyOf, jArrCopyOf2, jArrCopyOf3), i11);
    }

    public static byte[] sign(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length);
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance(n.SHA_512);
        engineFactory.update(bArr3, 32, 32);
        engineFactory.update(bArrCopyOfRange);
        byte[] bArrDigest = engineFactory.digest();
        reduce(bArrDigest);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(scalarMultWithBase(bArrDigest).toBytes(), 0, 32);
        engineFactory.reset();
        engineFactory.update(bArrCopyOfRange2);
        engineFactory.update(bArr2);
        engineFactory.update(bArrCopyOfRange);
        byte[] bArrDigest2 = engineFactory.digest();
        reduce(bArrDigest2);
        byte[] bArr4 = new byte[32];
        mulAdd(bArr4, bArrDigest2, bArr3, bArrDigest);
        return Bytes.concat(bArrCopyOfRange2, bArr4);
    }

    private static byte[] slide(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr2[i11] = (byte) (1 & ((bArr[i11 >> 3] & 255) >> (i11 & 7)));
        }
        for (int i12 = 0; i12 < 256; i12++) {
            if (bArr2[i12] != 0) {
                for (int i13 = 1; i13 <= 6 && (i10 = i12 + i13) < 256; i13++) {
                    byte b10 = bArr2[i10];
                    if (b10 != 0) {
                        byte b11 = bArr2[i12];
                        if ((b10 << i13) + b11 <= 15) {
                            bArr2[i12] = (byte) (b11 + (b10 << i13));
                            bArr2[i10] = 0;
                        } else if (b11 - (b10 << i13) >= -15) {
                            bArr2[i12] = (byte) (b11 - (b10 << i13));
                            while (true) {
                                if (i10 >= 256) {
                                    break;
                                }
                                if (bArr2[i10] == 0) {
                                    bArr2[i10] = 1;
                                    break;
                                }
                                bArr2[i10] = 0;
                                i10++;
                            }
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    private static void sub(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.xyz.f19080x;
        XYZ xyz = xyzt.xyz;
        Field25519.sum(jArr2, xyz.f19081y, xyz.f19080x);
        long[] jArr3 = partialXYZT.xyz.f19081y;
        XYZ xyz2 = xyzt.xyz;
        Field25519.sub(jArr3, xyz2.f19081y, xyz2.f19080x);
        long[] jArr4 = partialXYZT.xyz.f19081y;
        Field25519.mult(jArr4, jArr4, cachedXYT.yPlusX);
        XYZ xyz3 = partialXYZT.xyz;
        Field25519.mult(xyz3.f19082z, xyz3.f19080x, cachedXYT.yMinusX);
        Field25519.mult(partialXYZT.f19079t, xyzt.f19083t, cachedXYT.t2d);
        cachedXYT.multByZ(partialXYZT.xyz.f19080x, xyzt.xyz.f19082z);
        long[] jArr5 = partialXYZT.xyz.f19080x;
        Field25519.sum(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.f19080x, xyz4.f19082z, xyz4.f19081y);
        XYZ xyz5 = partialXYZT.xyz;
        long[] jArr6 = xyz5.f19081y;
        Field25519.sum(jArr6, xyz5.f19082z, jArr6);
        Field25519.sub(partialXYZT.xyz.f19082z, jArr, partialXYZT.f19079t);
        long[] jArr7 = partialXYZT.f19079t;
        Field25519.sum(jArr7, jArr, jArr7);
    }

    public static boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr2.length != 64) {
            return false;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 32, 64);
        if (!isSmallerThanGroupOrder(bArrCopyOfRange)) {
            return false;
        }
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance(n.SHA_512);
        engineFactory.update(bArr2, 0, 32);
        engineFactory.update(bArr3);
        engineFactory.update(bArr);
        byte[] bArrDigest = engineFactory.digest();
        reduce(bArrDigest);
        byte[] bytes = doubleScalarMultVarTime(bArrDigest, XYZT.fromBytesNegateVarTime(bArr3), bArrCopyOfRange).toBytes();
        for (int i10 = 0; i10 < 32; i10++) {
            if (bytes[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }
}
