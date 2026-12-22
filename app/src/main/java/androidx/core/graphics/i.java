package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.l0;
import b5.h;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import v4.e;

/* JADX INFO: loaded from: classes3.dex */
public class i extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f12465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor f12466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f12467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f12468e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi24Impl", e10.getClass().getName(), e10);
            cls = null;
            method = null;
            method2 = null;
        }
        f12466c = constructor;
        f12465b = cls;
        f12467d = method2;
        f12468e = method;
    }

    private static Typeface createFromFamiliesWithDefault(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f12465b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f12468e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean isUsable() {
        Method method = f12467d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    public static boolean j(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) f12467d.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Object k() {
        try {
            return f12466c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.m
    public Typeface c(Context context, Typeface typeface, int i10, boolean z10) {
        Typeface typefaceB;
        try {
            typefaceB = p.b(typeface, i10, z10);
        } catch (RuntimeException unused) {
            typefaceB = null;
        }
        return typefaceB == null ? super.c(context, typeface, i10, z10) : typefaceB;
    }

    @Override // androidx.core.graphics.m
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, e.c cVar, Resources resources, int i10) {
        Object objK = k();
        if (objK == null) {
            return null;
        }
        for (e.d dVar : cVar.getEntries()) {
            ByteBuffer byteBufferCopyToDirectBuffer = n.copyToDirectBuffer(context, resources, dVar.getResourceId());
            if (byteBufferCopyToDirectBuffer == null || !j(objK, byteBufferCopyToDirectBuffer, dVar.getTtcIndex(), dVar.getWeight(), dVar.isItalic())) {
                return null;
            }
        }
        return createFromFamiliesWithDefault(objK);
    }

    @Override // androidx.core.graphics.m
    public Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, @NonNull h.b[] bVarArr, int i10) {
        Object objK = k();
        if (objK == null) {
            return null;
        }
        l0 l0Var = new l0();
        for (h.b bVar : bVarArr) {
            Uri uri = bVar.getUri();
            ByteBuffer byteBufferMmap = (ByteBuffer) l0Var.get(uri);
            if (byteBufferMmap == null) {
                byteBufferMmap = n.mmap(context, cancellationSignal, uri);
                l0Var.put(uri, byteBufferMmap);
            }
            if (byteBufferMmap == null || !j(objK, byteBufferMmap, bVar.getTtcIndex(), bVar.getWeight(), bVar.isItalic())) {
                return null;
            }
        }
        Typeface typefaceCreateFromFamiliesWithDefault = createFromFamiliesWithDefault(objK);
        if (typefaceCreateFromFamiliesWithDefault == null) {
            return null;
        }
        return Typeface.create(typefaceCreateFromFamiliesWithDefault, i10);
    }
}
