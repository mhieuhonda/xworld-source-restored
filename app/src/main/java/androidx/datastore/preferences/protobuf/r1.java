package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f13502a = I();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f13503b = androidx.datastore.preferences.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f13504c = r(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f13505d = r(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f13506e = G();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f13507f = a0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f13508g = Z();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f13509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f13510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f13511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f13512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f13513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f13514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f13515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f13516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f13517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final long f13518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f13519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final long f13520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final long f13521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final long f13522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f13523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f13524w;

    public class a implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean getBoolean(Object obj, long j10) {
            return r1.f13524w ? r1.v(obj, j10) : r1.w(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(Object obj, long j10) {
            return r1.f13524w ? r1.z(obj, j10) : r1.A(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public double getDouble(Object obj, long j10) {
            return Double.longBitsToDouble(getLong(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public float getFloat(Object obj, long j10) {
            return Float.intBitsToFloat(getInt(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public int getInt(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public long getLong(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public Object getStaticObject(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            if (r1.f13524w) {
                r1.O(obj, j10, z10);
            } else {
                r1.P(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(Object obj, long j10, byte b10) {
            if (r1.f13524w) {
                r1.S(obj, j10, b10);
            } else {
                r1.T(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putDouble(Object obj, long j10, double d10) {
            putLong(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putFloat(Object obj, long j10, float f10) {
            putInt(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putInt(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putLong(long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean getBoolean(Object obj, long j10) {
            return r1.f13524w ? r1.v(obj, j10) : r1.w(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(Object obj, long j10) {
            return r1.f13524w ? r1.z(obj, j10) : r1.A(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public double getDouble(Object obj, long j10) {
            return Double.longBitsToDouble(getLong(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public float getFloat(Object obj, long j10) {
            return Float.intBitsToFloat(getInt(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public int getInt(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public long getLong(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public Object getStaticObject(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            if (r1.f13524w) {
                r1.O(obj, j10, z10);
            } else {
                r1.P(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(Object obj, long j10, byte b10) {
            if (r1.f13524w) {
                r1.S(obj, j10, b10);
            } else {
                r1.T(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putDouble(Object obj, long j10, double d10) {
            putLong(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putFloat(Object obj, long j10, float f10) {
            putInt(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putInt(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putLong(long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            this.f13525a.copyMemory((Object) null, j10, bArr, r1.f13509h + j11, j12);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean getBoolean(Object obj, long j10) {
            return this.f13525a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(Object obj, long j10) {
            return this.f13525a.getByte(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public double getDouble(Object obj, long j10) {
            return this.f13525a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public float getFloat(Object obj, long j10) {
            return this.f13525a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public int getInt(long j10) {
            return this.f13525a.getInt(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public long getLong(long j10) {
            return this.f13525a.getLong(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public Object getStaticObject(Field field) {
            return getObject(this.f13525a.staticFieldBase(field), this.f13525a.staticFieldOffset(field));
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            this.f13525a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(Object obj, long j10, byte b10) {
            this.f13525a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putDouble(Object obj, long j10, double d10) {
            this.f13525a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putFloat(Object obj, long j10, float f10) {
            this.f13525a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putInt(long j10, int i10) {
            this.f13525a.putInt(j10, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putLong(long j10, long j11) {
            this.f13525a.putLong(j10, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean supportsUnsafeArrayOperations() {
            if (!super.supportsUnsafeArrayOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.f13525a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                r1.L(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public boolean supportsUnsafeByteBufferOperations() {
            if (!super.supportsUnsafeByteBufferOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.f13525a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th2) {
                r1.L(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            this.f13525a.copyMemory(bArr, r1.f13509h + j10, (Object) null, j11, j12);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public byte getByte(long j10) {
            return this.f13525a.getByte(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.r1.e
        public void putByte(long j10, byte b10) {
            this.f13525a.putByte(j10, b10);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Unsafe f13525a;

        public e(Unsafe unsafe) {
            this.f13525a = unsafe;
        }

        public final int arrayBaseOffset(Class<?> cls) {
            return this.f13525a.arrayBaseOffset(cls);
        }

        public final int arrayIndexScale(Class<?> cls) {
            return this.f13525a.arrayIndexScale(cls);
        }

        public abstract void copyMemory(long j10, byte[] bArr, long j11, long j12);

        public abstract void copyMemory(byte[] bArr, long j10, long j11, long j12);

        public abstract boolean getBoolean(Object obj, long j10);

        public abstract byte getByte(long j10);

        public abstract byte getByte(Object obj, long j10);

        public abstract double getDouble(Object obj, long j10);

        public abstract float getFloat(Object obj, long j10);

        public abstract int getInt(long j10);

        public final int getInt(Object obj, long j10) {
            return this.f13525a.getInt(obj, j10);
        }

        public abstract long getLong(long j10);

        public final long getLong(Object obj, long j10) {
            return this.f13525a.getLong(obj, j10);
        }

        public final Object getObject(Object obj, long j10) {
            return this.f13525a.getObject(obj, j10);
        }

        public abstract Object getStaticObject(Field field);

        public final long objectFieldOffset(Field field) {
            return this.f13525a.objectFieldOffset(field);
        }

        public abstract void putBoolean(Object obj, long j10, boolean z10);

        public abstract void putByte(long j10, byte b10);

        public abstract void putByte(Object obj, long j10, byte b10);

        public abstract void putDouble(Object obj, long j10, double d10);

        public abstract void putFloat(Object obj, long j10, float f10);

        public abstract void putInt(long j10, int i10);

        public final void putInt(Object obj, long j10, int i10) {
            this.f13525a.putInt(obj, j10, i10);
        }

        public abstract void putLong(long j10, long j11);

        public final void putLong(Object obj, long j10, long j11) {
            this.f13525a.putLong(obj, j10, j11);
        }

        public final void putObject(Object obj, long j10, Object obj2) {
            this.f13525a.putObject(obj, j10, obj2);
        }

        public boolean supportsUnsafeArrayOperations() {
            Unsafe unsafe = this.f13525a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                r1.L(th2);
                return false;
            }
        }

        public boolean supportsUnsafeByteBufferOperations() {
            Unsafe unsafe = this.f13525a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return r1.o() != null;
            } catch (Throwable th2) {
                r1.L(th2);
                return false;
            }
        }
    }

    static {
        long jM = m(byte[].class);
        f13509h = jM;
        f13510i = m(boolean[].class);
        f13511j = n(boolean[].class);
        f13512k = m(int[].class);
        f13513l = n(int[].class);
        f13514m = m(long[].class);
        f13515n = n(long[].class);
        f13516o = m(float[].class);
        f13517p = n(float[].class);
        f13518q = m(double[].class);
        f13519r = n(double[].class);
        f13520s = m(Object[].class);
        f13521t = n(Object[].class);
        f13522u = t(o());
        f13523v = (int) (jM & 7);
        f13524w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static byte A(Object obj, long j10) {
        return (byte) ((D(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static double B(Object obj, long j10) {
        return f13506e.getDouble(obj, j10);
    }

    public static float C(Object obj, long j10) {
        return f13506e.getFloat(obj, j10);
    }

    public static int D(Object obj, long j10) {
        return f13506e.getInt(obj, j10);
    }

    public static long E(long j10) {
        return f13506e.getLong(j10);
    }

    public static long F(Object obj, long j10) {
        return f13506e.getLong(obj, j10);
    }

    public static e G() {
        Unsafe unsafe = f13502a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f13504c) {
            return new c(unsafe);
        }
        if (f13505d) {
            return new b(unsafe);
        }
        return null;
    }

    public static Object H(Object obj, long j10) {
        return f13506e.getObject(obj, j10);
    }

    public static Unsafe I() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean J() {
        return f13508g;
    }

    public static boolean K() {
        return f13507f;
    }

    public static void L(Throwable th2) {
        Logger.getLogger(r1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static long M(Field field) {
        return f13506e.objectFieldOffset(field);
    }

    public static void N(Object obj, long j10, boolean z10) {
        f13506e.putBoolean(obj, j10, z10);
    }

    public static void O(Object obj, long j10, boolean z10) {
        S(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static void P(Object obj, long j10, boolean z10) {
        T(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    public static void Q(long j10, byte b10) {
        f13506e.putByte(j10, b10);
    }

    public static void R(byte[] bArr, long j10, byte b10) {
        f13506e.putByte(bArr, f13509h + j10, b10);
    }

    public static void S(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iD = D(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        W(obj, j11, ((255 & b10) << i10) | (iD & (~(255 << i10))));
    }

    public static void T(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        W(obj, j11, ((255 & b10) << i10) | (D(obj, j11) & (~(255 << i10))));
    }

    public static void U(Object obj, long j10, double d10) {
        f13506e.putDouble(obj, j10, d10);
    }

    public static void V(Object obj, long j10, float f10) {
        f13506e.putFloat(obj, j10, f10);
    }

    public static void W(Object obj, long j10, int i10) {
        f13506e.putInt(obj, j10, i10);
    }

    public static void X(Object obj, long j10, long j11) {
        f13506e.putLong(obj, j10, j11);
    }

    public static void Y(Object obj, long j10, Object obj2) {
        f13506e.putObject(obj, j10, obj2);
    }

    public static boolean Z() {
        e eVar = f13506e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeArrayOperations();
    }

    public static boolean a0() {
        e eVar = f13506e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeByteBufferOperations();
    }

    public static long k(ByteBuffer byteBuffer) {
        return f13506e.getLong(byteBuffer, f13522u);
    }

    public static Object l(Class cls) {
        try {
            return f13502a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int m(Class cls) {
        if (f13508g) {
            return f13506e.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int n(Class cls) {
        if (f13508g) {
            return f13506e.arrayIndexScale(cls);
        }
        return -1;
    }

    public static Field o() {
        Field fieldS;
        if (androidx.datastore.preferences.protobuf.d.c() && (fieldS = s(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldS;
        }
        Field fieldS2 = s(Buffer.class, "address");
        if (fieldS2 == null || fieldS2.getType() != Long.TYPE) {
            return null;
        }
        return fieldS2;
    }

    public static void p(long j10, byte[] bArr, long j11, long j12) {
        f13506e.copyMemory(j10, bArr, j11, j12);
    }

    public static void q(byte[] bArr, long j10, long j11, long j12) {
        f13506e.copyMemory(bArr, j10, j11, j12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean r(Class cls) {
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return false;
        }
        try {
            Class cls2 = f13503b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Field s(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static long t(Field field) {
        e eVar;
        if (field == null || (eVar = f13506e) == null) {
            return -1L;
        }
        return eVar.objectFieldOffset(field);
    }

    public static boolean u(Object obj, long j10) {
        return f13506e.getBoolean(obj, j10);
    }

    public static boolean v(Object obj, long j10) {
        return z(obj, j10) != 0;
    }

    public static boolean w(Object obj, long j10) {
        return A(obj, j10) != 0;
    }

    public static byte x(long j10) {
        return f13506e.getByte(j10);
    }

    public static byte y(byte[] bArr, long j10) {
        return f13506e.getByte(bArr, f13509h + j10);
    }

    public static byte z(Object obj, long j10) {
        return (byte) ((D(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }
}
