package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.r;
import java.lang.reflect.Field;
import v4.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f12473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f12474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f12475c;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception e10) {
            Log.e("WeightTypeface", e10.getClass().getName(), e10);
            declaredField = null;
        }
        f12473a = declaredField;
        f12474b = new r(3);
        f12475c = new Object();
    }

    public static Typeface a(m mVar, Context context, Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f12475c) {
            try {
                long jC = c(typeface);
                r rVar = f12474b;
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
                Typeface typefaceB = b(mVar, context, typeface, i10, z10);
                if (typefaceB == null) {
                    typefaceB = e(typeface, i10, z10);
                }
                sparseArray.put(i11, typefaceB);
                return typefaceB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Typeface b(m mVar, Context context, Typeface typeface, int i10, boolean z10) {
        e.c cVarH = mVar.h(typeface);
        if (cVarH == null) {
            return null;
        }
        return mVar.b(context, cVarH, context.getResources(), i10, z10);
    }

    public static long c(Typeface typeface) {
        try {
            return ((Number) f12473a.get(typeface)).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean d() {
        return f12473a != null;
    }

    public static Typeface e(Typeface typeface, int i10, boolean z10) {
        boolean z11 = i10 >= 600;
        return Typeface.create(typeface, (z11 || z10) ? !z11 ? 2 : !z10 ? 1 : 3 : 0);
    }
}
