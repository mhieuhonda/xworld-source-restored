package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import b5.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import v4.e;

/* JADX INFO: loaded from: classes3.dex */
public class h extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class f12460b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor f12461c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f12462d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f12463e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f12464f = false;

    private static Typeface createFromFamiliesWithDefault(Object obj) throws NoSuchMethodException {
        l();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f12460b, 1);
            Array.set(objNewInstance, 0, obj);
            try {
                return (Typeface) f12463e.invoke(null, objNewInstance);
            } catch (InvocationTargetException e10) {
                e = e10;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
    }

    public static boolean j(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        l();
        try {
            try {
                return ((Boolean) f12462d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
            } catch (InvocationTargetException e10) {
                e = e10;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
    }

    public static void l() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f12464f) {
            return;
        }
        f12464f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f12461c = constructor;
        f12460b = cls;
        f12462d = method2;
        f12463e = method;
    }

    private static Object m() throws NoSuchMethodException {
        l();
        try {
            return f12461c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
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
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, e.c cVar, Resources resources, int i10) throws NoSuchMethodException {
        Object objM = m();
        for (e.d dVar : cVar.getEntries()) {
            File tempFile = n.getTempFile(context);
            if (tempFile == null) {
                return null;
            }
            try {
                if (!n.copyToFile(tempFile, resources, dVar.getResourceId())) {
                    return null;
                }
                if (!j(objM, tempFile.getPath(), dVar.getWeight(), dVar.isItalic())) {
                    return null;
                }
                tempFile.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                tempFile.delete();
            }
        }
        return createFromFamiliesWithDefault(objM);
    }

    @Override // androidx.core.graphics.m
    public Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, @NonNull h.b[] bVarArr, int i10) {
        Typeface typefaceCreateFromInputStream;
        if (bVarArr.length < 1) {
            return null;
        }
        h.b bVarFindBestInfo = findBestInfo(bVarArr, i10);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarFindBestInfo.getUri(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                File fileK = k(parcelFileDescriptorOpenFileDescriptor);
                if (fileK == null || !fileK.canRead()) {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        typefaceCreateFromInputStream = super.createFromInputStream(context, fileInputStream);
                        fileInputStream.close();
                    } finally {
                    }
                } else {
                    typefaceCreateFromInputStream = Typeface.createFromFile(fileK);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromInputStream;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final File k(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }
}
