package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.r;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f12476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f12477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f12478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Constructor f12479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f12480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f12481f;

    static {
        Field declaredField;
        Constructor declaredConstructor;
        Method declaredMethod;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            try {
                declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", cls, cls2);
                declaredMethod.setAccessible(true);
                declaredMethod2 = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", cls, cls2);
                declaredMethod2.setAccessible(true);
                declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
                declaredConstructor.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                e = e10;
                Log.e("WeightTypeface", e.getClass().getName(), e);
                declaredField = null;
                declaredConstructor = null;
                declaredMethod = null;
                declaredMethod2 = null;
            }
        } catch (NoSuchFieldException | NoSuchMethodException e11) {
            e = e11;
        }
        f12476a = declaredField;
        f12477b = declaredMethod;
        f12478c = declaredMethod2;
        f12479d = declaredConstructor;
        f12480e = new r(3);
        f12481f = new Object();
    }

    public static Typeface a(long j10) {
        try {
            return (Typeface) f12479d.newInstance(Long.valueOf(j10));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Typeface b(Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f12481f) {
            try {
                long jC = c(typeface);
                r rVar = f12480e;
                SparseArray sparseArray = (SparseArray) rVar.get(jC);
                if (sparseArray == null) {
                    sparseArray = new SparseArray(4);
                    rVar.put(jC, sparseArray);
                } else {
                    Typeface typeface2 = (Typeface) sparseArray.get(i11);
                    if (typeface2 != null) {
                        return typeface2;
                    }
                }
                Typeface typefaceA = z10 == typeface.isItalic() ? a(f(jC, i10)) : a(e(jC, i10, z10));
                sparseArray.put(i11, typefaceA);
                return typefaceA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static long c(Typeface typeface) {
        try {
            return f12476a.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean d() {
        return f12476a != null;
    }

    public static long e(long j10, int i10, boolean z10) {
        try {
            Long l10 = (Long) f12477b.invoke(null, Long.valueOf(j10), Integer.valueOf(z10 ? 2 : 0));
            l10.longValue();
            return ((Long) f12478c.invoke(null, l10, Integer.valueOf(i10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static long f(long j10, int i10) {
        try {
            return ((Long) f12478c.invoke(null, Long.valueOf(j10), Integer.valueOf(i10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
