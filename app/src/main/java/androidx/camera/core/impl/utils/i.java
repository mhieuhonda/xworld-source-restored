package androidx.camera.core.impl.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final long BYTES_OFFSET_UNKNOWN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2957a = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2958b = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f2959c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f2960d = {65, 83, 67, 73, 73, 0, 0, 0};
    public final byte[] bytes;
    public final long bytesOffset;
    public final int format;
    public final int numberOfComponents;

    public i(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }

    public static i createByte(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new i(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f2957a);
        return new i(1, bytes.length, bytes);
    }

    public static i createDouble(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d10 : dArr) {
            byteBufferWrap.putDouble(d10);
        }
        return new i(12, dArr.length, byteBufferWrap.array());
    }

    public static i createSLong(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putInt(i10);
        }
        return new i(9, iArr.length, byteBufferWrap.array());
    }

    public static i createSRational(m[] mVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[10] * mVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (m mVar : mVarArr) {
            byteBufferWrap.putInt((int) mVar.b());
            byteBufferWrap.putInt((int) mVar.a());
        }
        return new i(10, mVarArr.length, byteBufferWrap.array());
    }

    public static i createString(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f2957a);
        return new i(2, bytes.length, bytes);
    }

    public static i createULong(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j10 : jArr) {
            byteBufferWrap.putInt((int) j10);
        }
        return new i(4, jArr.length, byteBufferWrap.array());
    }

    public static i createURational(m[] mVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[5] * mVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (m mVar : mVarArr) {
            byteBufferWrap.putInt((int) mVar.b());
            byteBufferWrap.putInt((int) mVar.a());
        }
        return new i(5, mVarArr.length, byteBufferWrap.array());
    }

    public static i createUShort(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f2959c[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putShort((short) i10);
        }
        return new i(3, iArr.length, byteBufferWrap.array());
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.nio.ByteOrder r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.i.a(java.nio.ByteOrder):java.lang.Object");
    }

    public double getDoubleValue(ByteOrder byteOrder) throws Throwable {
        Object objA = a(byteOrder);
        if (objA == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objA instanceof String) {
            return Double.parseDouble((String) objA);
        }
        if (objA instanceof long[]) {
            if (((long[]) objA).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objA instanceof int[]) {
            if (((int[]) objA).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objA instanceof double[]) {
            double[] dArr = (double[]) objA;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objA instanceof m[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        m[] mVarArr = (m[]) objA;
        if (mVarArr.length == 1) {
            return mVarArr[0].c();
        }
        throw new NumberFormatException("There are more than one component");
    }

    public int getIntValue(ByteOrder byteOrder) throws Throwable {
        Object objA = a(byteOrder);
        if (objA == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objA instanceof String) {
            return Integer.parseInt((String) objA);
        }
        if (objA instanceof long[]) {
            long[] jArr = (long[]) objA;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objA instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objA;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public String getStringValue(ByteOrder byteOrder) throws Throwable {
        Object objA = a(byteOrder);
        if (objA == null) {
            return null;
        }
        if (objA instanceof String) {
            return (String) objA;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (objA instanceof long[]) {
            long[] jArr = (long[]) objA;
            while (i10 < jArr.length) {
                sb2.append(jArr[i10]);
                i10++;
                if (i10 != jArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objA instanceof int[]) {
            int[] iArr = (int[]) objA;
            while (i10 < iArr.length) {
                sb2.append(iArr[i10]);
                i10++;
                if (i10 != iArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objA instanceof double[]) {
            double[] dArr = (double[]) objA;
            while (i10 < dArr.length) {
                sb2.append(dArr[i10]);
                i10++;
                if (i10 != dArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (!(objA instanceof m[])) {
            return null;
        }
        m[] mVarArr = (m[]) objA;
        while (i10 < mVarArr.length) {
            sb2.append(mVarArr[i10].b());
            sb2.append('/');
            sb2.append(mVarArr[i10].a());
            i10++;
            if (i10 != mVarArr.length) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public int size() {
        return f2959c[this.format] * this.numberOfComponents;
    }

    public String toString() {
        return "(" + f2958b[this.format] + ", data length:" + this.bytes.length + ")";
    }

    public i(int i10, int i11, long j10, byte[] bArr) {
        this.format = i10;
        this.numberOfComponents = i11;
        this.bytesOffset = j10;
        this.bytes = bArr;
    }

    public static i createDouble(double d10, ByteOrder byteOrder) {
        return createDouble(new double[]{d10}, byteOrder);
    }

    public static i createSLong(int i10, ByteOrder byteOrder) {
        return createSLong(new int[]{i10}, byteOrder);
    }

    public static i createULong(long j10, ByteOrder byteOrder) {
        return createULong(new long[]{j10}, byteOrder);
    }

    public static i createUShort(int i10, ByteOrder byteOrder) {
        return createUShort(new int[]{i10}, byteOrder);
    }

    public static i createSRational(m mVar, ByteOrder byteOrder) {
        return createSRational(new m[]{mVar}, byteOrder);
    }

    public static i createURational(m mVar, ByteOrder byteOrder) {
        return createURational(new m[]{mVar}, byteOrder);
    }
}
