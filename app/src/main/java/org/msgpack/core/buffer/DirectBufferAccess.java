package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DirectBufferAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f36395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f36396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f36397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f36398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Constructor f36399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Class f36400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static DirectBufferConstructorType f36401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f36402h;

    public enum DirectBufferConstructorType {
        ARGS_LONG_INT_REF,
        ARGS_LONG_INT,
        ARGS_INT_INT,
        ARGS_MB_INT_INT
    }

    public static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f36403a;

        public a(ByteBuffer byteBuffer) {
            this.f36403a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return DirectBufferAccess.g(this.f36403a);
        }
    }

    public static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f36404a;

        public b(ByteBuffer byteBuffer) {
            this.f36404a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return DirectBufferAccess.f(this.f36404a, DirectBufferAccess.f36396b);
        }
    }

    public static class c implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f36405a;

        public c(ByteBuffer byteBuffer) {
            this.f36405a = byteBuffer;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return DirectBufferAccess.h(this.f36405a);
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36406a;

        static {
            int[] iArr = new int[DirectBufferConstructorType.values().length];
            f36406a = iArr;
            try {
                iArr[DirectBufferConstructorType.ARGS_LONG_INT_REF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36406a[DirectBufferConstructorType.ARGS_LONG_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36406a[DirectBufferConstructorType.ARGS_INT_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36406a[DirectBufferConstructorType.ARGS_MB_INT_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Constructor<?> declaredConstructor;
        Method method;
        DirectBufferConstructorType directBufferConstructorType;
        Class<?> cls = Long.TYPE;
        Class<?> cls2 = Integer.TYPE;
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            Class<?> cls3 = byteBufferAllocateDirect.getClass();
            f36400f = cls3;
            try {
                try {
                    try {
                        declaredConstructor = cls3.getDeclaredConstructor(cls, cls2, Object.class);
                        directBufferConstructorType = DirectBufferConstructorType.ARGS_LONG_INT_REF;
                    } catch (NoSuchMethodException unused) {
                        Class<?> cls4 = Class.forName("java.nio.MemoryBlock");
                        Method declaredMethod = cls4.getDeclaredMethod("wrapFromJni", cls2, cls);
                        declaredMethod.setAccessible(true);
                        declaredConstructor = f36400f.getDeclaredConstructor(cls4, cls2, cls2);
                        method = declaredMethod;
                        directBufferConstructorType = DirectBufferConstructorType.ARGS_MB_INT_INT;
                    }
                } catch (NoSuchMethodException unused2) {
                    declaredConstructor = f36400f.getDeclaredConstructor(cls, cls2);
                    directBufferConstructorType = DirectBufferConstructorType.ARGS_LONG_INT;
                }
            } catch (NoSuchMethodException unused3) {
                declaredConstructor = f36400f.getDeclaredConstructor(cls2, cls2);
                directBufferConstructorType = DirectBufferConstructorType.ARGS_INT_INT;
            }
            method = null;
            f36399e = declaredConstructor;
            f36401g = directBufferConstructorType;
            f36402h = method;
            if (declaredConstructor == null) {
                throw new RuntimeException("Constructor of DirectByteBuffer is not found");
            }
            declaredConstructor.setAccessible(true);
            Method declaredMethod2 = f36400f.getDeclaredMethod("address", null);
            f36395a = declaredMethod2;
            declaredMethod2.setAccessible(true);
            if (g.f36422c <= 8) {
                k(byteBufferAllocateDirect);
            } else {
                l(byteBufferAllocateDirect);
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void d(Object obj) {
        try {
            if (g.f36422c <= 8) {
                f36397c.invoke(f36396b.invoke(obj, null), null);
            } else {
                f36398d.invoke(g.f36421b, obj);
            }
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public static long e(Object obj) {
        try {
            return ((Long) f36395a.invoke(obj, null)).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static Object f(ByteBuffer byteBuffer, Method method) {
        try {
            Method declaredMethod = method.getReturnType().getDeclaredMethod("clean", null);
            Object objInvoke = method.invoke(byteBuffer, null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(objInvoke, null);
            return declaredMethod;
        } catch (IllegalAccessException e10) {
            return e10;
        } catch (NoSuchMethodException e11) {
            return e11;
        } catch (InvocationTargetException e12) {
            return e12;
        }
    }

    public static Object g(ByteBuffer byteBuffer) {
        try {
            Method declaredMethod = byteBuffer.getClass().getDeclaredMethod("cleaner", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(byteBuffer, null);
            return declaredMethod;
        } catch (IllegalAccessException e10) {
            return e10;
        } catch (NoSuchMethodException e11) {
            return e11;
        } catch (InvocationTargetException e12) {
            return e12;
        }
    }

    public static Object h(ByteBuffer byteBuffer) {
        try {
            Unsafe unsafe = g.f36421b;
            Method declaredMethod = unsafe.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
            declaredMethod.invoke(unsafe, byteBuffer);
            return declaredMethod;
        } catch (IllegalAccessException e10) {
            return e10;
        } catch (NoSuchMethodException e11) {
            return e11;
        } catch (InvocationTargetException e12) {
            return e12;
        }
    }

    public static boolean i(Object obj) {
        return f36400f.isInstance(obj);
    }

    public static ByteBuffer j(long j10, int i10, int i11, ByteBuffer byteBuffer) {
        try {
            int i12 = d.f36406a[f36401g.ordinal()];
            if (i12 == 1) {
                return (ByteBuffer) f36399e.newInstance(Long.valueOf(j10 + ((long) i10)), Integer.valueOf(i11), byteBuffer);
            }
            if (i12 == 2) {
                return (ByteBuffer) f36399e.newInstance(Long.valueOf(j10 + ((long) i10)), Integer.valueOf(i11));
            }
            if (i12 == 3) {
                return (ByteBuffer) f36399e.newInstance(Integer.valueOf(((int) j10) + i10), Integer.valueOf(i11));
            }
            if (i12 == 4) {
                return (ByteBuffer) f36399e.newInstance(f36402h.invoke(null, Long.valueOf(j10 + ((long) i10)), Integer.valueOf(i11)), Integer.valueOf(i11), 0);
            }
            throw new IllegalStateException("Unexpected value");
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public static void k(ByteBuffer byteBuffer) {
        Object objDoPrivileged = AccessController.doPrivileged(new a(byteBuffer));
        if (objDoPrivileged instanceof Throwable) {
            throw new RuntimeException((Throwable) objDoPrivileged);
        }
        f36396b = (Method) objDoPrivileged;
        Object objDoPrivileged2 = AccessController.doPrivileged(new b(byteBuffer));
        if (objDoPrivileged2 instanceof Throwable) {
            throw new RuntimeException((Throwable) objDoPrivileged2);
        }
        f36397c = (Method) objDoPrivileged2;
    }

    public static void l(ByteBuffer byteBuffer) {
        Object objDoPrivileged = AccessController.doPrivileged(new c(byteBuffer));
        if (objDoPrivileged instanceof Throwable) {
            throw new RuntimeException((Throwable) objDoPrivileged);
        }
        f36398d = (Method) objDoPrivileged;
    }
}
