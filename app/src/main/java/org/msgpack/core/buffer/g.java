package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f36420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f36421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Constructor f36423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Constructor f36424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36425f;
    protected final long address;
    protected final Object base;
    protected final ByteBuffer reference;
    protected final int size;

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018c  */
    static {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.msgpack.core.buffer.g.<clinit>():void");
    }

    public g(byte[] bArr, int i10, int i11) {
        this.base = bArr;
        this.address = f36425f + i10;
        this.size = i11;
        this.reference = null;
    }

    public static int a() {
        String property = System.getProperty("java.specification.version", "");
        int iIndexOf = property.indexOf(46);
        if (iIndexOf == -1) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException e10) {
                e10.printStackTrace(System.err);
                return 6;
            }
        }
        try {
            int i10 = Integer.parseInt(property.substring(0, iIndexOf));
            return i10 > 1 ? i10 : Integer.parseInt(property.substring(iIndexOf + 1));
        } catch (NumberFormatException e11) {
            e11.printStackTrace(System.err);
            return 6;
        }
    }

    public static g allocate(int i10) {
        if (i10 >= 0) {
            return wrap(new byte[i10]);
        }
        throw new IllegalArgumentException("size must not be negative");
    }

    public static g b(Constructor constructor, Object... objArr) {
        try {
            return (g) constructor.newInstance(objArr);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException(e10);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        } catch (InvocationTargetException e12) {
            if (e12.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e12.getCause());
            }
            if (e12.getCause() instanceof Error) {
                throw ((Error) e12.getCause());
            }
            throw new IllegalStateException(e12.getCause());
        }
    }

    public static g c(ByteBuffer byteBuffer) {
        org.msgpack.core.i.checkNotNull(byteBuffer);
        Constructor constructor = f36424e;
        return constructor != null ? b(constructor, byteBuffer) : new g(byteBuffer);
    }

    public static g d(byte[] bArr, int i10, int i11) {
        org.msgpack.core.i.checkNotNull(bArr);
        Constructor constructor = f36423d;
        return constructor != null ? b(constructor, bArr, Integer.valueOf(i10), Integer.valueOf(i11)) : new g(bArr, i10, i11);
    }

    public static void releaseBuffer(g gVar) {
        if (f36420a || gVar.hasArray()) {
            return;
        }
        if (DirectBufferAccess.i(gVar.reference)) {
            DirectBufferAccess.d(gVar.reference);
        } else {
            f36421b.freeMemory(gVar.address);
        }
    }

    public static g wrap(byte[] bArr) {
        return d(bArr, 0, bArr.length);
    }

    public byte[] array() {
        return (byte[]) this.base;
    }

    public int arrayOffset() {
        return ((int) this.address) - f36425f;
    }

    public void copyTo(int i10, g gVar, int i11, int i12) {
        f36421b.copyMemory(this.base, this.address + ((long) i10), gVar.base, ((long) i11) + gVar.address, i12);
    }

    public boolean getBoolean(int i10) {
        return f36421b.getBoolean(this.base, this.address + ((long) i10));
    }

    public byte getByte(int i10) {
        return f36421b.getByte(this.base, this.address + ((long) i10));
    }

    public void getBytes(int i10, byte[] bArr, int i11, int i12) {
        f36421b.copyMemory(this.base, this.address + ((long) i10), bArr, f36425f + i11, i12);
    }

    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    public int getInt(int i10) {
        return Integer.reverseBytes(f36421b.getInt(this.base, this.address + ((long) i10)));
    }

    public long getLong(int i10) {
        return Long.reverseBytes(f36421b.getLong(this.base, this.address + ((long) i10)));
    }

    public short getShort(int i10) {
        return Short.reverseBytes(f36421b.getShort(this.base, this.address + ((long) i10)));
    }

    public boolean hasArray() {
        return this.base != null;
    }

    public void putBoolean(int i10, boolean z10) {
        f36421b.putBoolean(this.base, this.address + ((long) i10), z10);
    }

    public void putByte(int i10, byte b10) {
        f36421b.putByte(this.base, this.address + ((long) i10), b10);
    }

    public void putByteBuffer(int i10, ByteBuffer byteBuffer, int i11) {
        if (byteBuffer.isDirect()) {
            f36421b.copyMemory((Object) null, DirectBufferAccess.e(byteBuffer) + ((long) byteBuffer.position()), this.base, this.address + ((long) i10), i11);
            byteBuffer.position(byteBuffer.position() + i11);
            return;
        }
        if (byteBuffer.hasArray()) {
            f36421b.copyMemory(byteBuffer.array(), f36425f + byteBuffer.position(), this.base, this.address + ((long) i10), i11);
            byteBuffer.position(byteBuffer.position() + i11);
        } else {
            if (hasArray()) {
                byteBuffer.get((byte[]) this.base, i10, i11);
                return;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                f36421b.putByte(this.base, this.address + ((long) i10), byteBuffer.get());
            }
        }
    }

    public void putBytes(int i10, byte[] bArr, int i11, int i12) {
        f36421b.copyMemory(bArr, f36425f + i11, this.base, this.address + ((long) i10), i12);
    }

    public void putDouble(int i10, double d10) {
        putLong(i10, Double.doubleToRawLongBits(d10));
    }

    public void putFloat(int i10, float f10) {
        putInt(i10, Float.floatToRawIntBits(f10));
    }

    public void putInt(int i10, int i11) {
        f36421b.putInt(this.base, this.address + ((long) i10), Integer.reverseBytes(i11));
    }

    public void putLong(int i10, long j10) {
        f36421b.putLong(this.base, ((long) i10) + this.address, Long.reverseBytes(j10));
    }

    public void putMessageBuffer(int i10, g gVar, int i11, int i12) {
        f36421b.copyMemory(gVar.base, gVar.address + ((long) i11), this.base, ((long) i10) + this.address, i12);
    }

    public void putShort(int i10, short s10) {
        f36421b.putShort(this.base, this.address + ((long) i10), Short.reverseBytes(s10));
    }

    public int size() {
        return this.size;
    }

    public g slice(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        org.msgpack.core.i.checkArgument(i10 + i11 <= size());
        return new g(this.base, this.address + ((long) i10), i11);
    }

    public ByteBuffer sliceAsByteBuffer(int i10, int i11) {
        return hasArray() ? ByteBuffer.wrap((byte[]) this.base, (int) ((this.address - ((long) f36425f)) + ((long) i10)), i11) : DirectBufferAccess.j(this.address, i10, i11, this.reference);
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        f36421b.copyMemory(this.base, this.address, bArr, f36425f, size());
        return bArr;
    }

    public String toHexString(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = i10; i12 < i11; i12++) {
            if (i12 != i10) {
                sb2.append(" ");
            }
            sb2.append(String.format("%02x", Byte.valueOf(getByte(i12))));
        }
        return sb2.toString();
    }

    public static g wrap(byte[] bArr, int i10, int i11) {
        return d(bArr, i10, i11);
    }

    public void getBytes(int i10, int i11, ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < i11) {
            throw new BufferOverflowException();
        }
        byteBuffer.put(sliceAsByteBuffer(i10, i11));
    }

    public static g wrap(ByteBuffer byteBuffer) {
        return c(byteBuffer);
    }

    public ByteBuffer sliceAsByteBuffer() {
        return sliceAsByteBuffer(0, size());
    }

    public g(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            if (f36420a) {
                this.base = null;
                this.address = 0L;
                this.size = byteBuffer.remaining();
                this.reference = null;
                return;
            }
            this.base = null;
            this.address = DirectBufferAccess.e(byteBuffer) + ((long) byteBuffer.position());
            this.size = byteBuffer.remaining();
            this.reference = byteBuffer;
            return;
        }
        if (byteBuffer.hasArray()) {
            this.base = byteBuffer.array();
            this.address = f36425f + byteBuffer.arrayOffset() + byteBuffer.position();
            this.size = byteBuffer.remaining();
            this.reference = null;
            return;
        }
        throw new IllegalArgumentException("Only the array-backed ByteBuffer or DirectBuffer is supported");
    }

    public g(Object obj, long j10, int i10) {
        this.base = obj;
        this.address = j10;
        this.size = i10;
        this.reference = null;
    }
}
