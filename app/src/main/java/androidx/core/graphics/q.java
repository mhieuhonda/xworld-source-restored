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
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f12482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f12483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor f12484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f12485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f12486e;

    static {
        Field declaredField;
        Constructor declaredConstructor;
        Method declaredMethod;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", cls, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e10) {
            Log.e("WeightTypeface", e10.getClass().getName(), e10);
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
        }
        f12482a = declaredField;
        f12483b = declaredMethod;
        f12484c = declaredConstructor;
        f12485d = new r(3);
        f12486e = new Object();
    }

    public static Typeface a(long j10) {
        try {
            return (Typeface) f12484c.newInstance(Long.valueOf(j10));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Typeface b(Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f12486e) {
            try {
                long jC = c(typeface);
                r rVar = f12485d;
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
                Typeface typefaceA = a(e(jC, i10, z10));
                sparseArray.put(i11, typefaceA);
                return typefaceA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static long c(Typeface typeface) {
        try {
            return f12482a.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean d() {
        return f12482a != null;
    }

    public static long e(long j10, int i10, boolean z10) {
        try {
            return ((Long) f12483b.invoke(null, Long.valueOf(j10), Integer.valueOf(i10), Boolean.valueOf(z10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
