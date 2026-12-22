package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import b5.h;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import v4.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f12469a = new ConcurrentHashMap();

    public class a implements d {
        public a() {
        }

        @Override // androidx.core.graphics.m.d
        public int getWeight(h.b bVar) {
            return bVar.getWeight();
        }

        @Override // androidx.core.graphics.m.d
        public boolean isItalic(h.b bVar) {
            return bVar.isItalic();
        }
    }

    public class b implements d {
        public b() {
        }

        @Override // androidx.core.graphics.m.d
        public int getWeight(e.d dVar) {
            return dVar.getWeight();
        }

        @Override // androidx.core.graphics.m.d
        public boolean isItalic(e.d dVar) {
            return dVar.isItalic();
        }
    }

    public class c implements d {
        public c() {
        }

        @Override // androidx.core.graphics.m.d
        public int getWeight(e.d dVar) {
            return dVar.getWeight();
        }

        @Override // androidx.core.graphics.m.d
        public boolean isItalic(e.d dVar) {
            return dVar.isItalic();
        }
    }

    public interface d {
        int getWeight(Object obj);

        boolean isItalic(Object obj);
    }

    public static Object f(Object[] objArr, int i10, d dVar) {
        return g(objArr, (i10 & 1) == 0 ? 400 : 700, (i10 & 2) != 0, dVar);
    }

    public static Object g(Object[] objArr, int i10, boolean z10, d dVar) {
        Object obj = null;
        int i11 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(dVar.getWeight(obj2) - i10) * 2) + (dVar.isItalic(obj2) == z10 ? 0 : 1);
            if (obj == null || i11 > iAbs) {
                obj = obj2;
                i11 = iAbs;
            }
        }
        return obj;
    }

    public static long i(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e10) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e10);
            return 0L;
        } catch (NoSuchFieldException e11) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e11);
            return 0L;
        }
    }

    public final void a(Typeface typeface, e.c cVar) {
        long jI = i(typeface);
        if (jI != 0) {
            this.f12469a.put(Long.valueOf(jI), cVar);
        }
    }

    public Typeface b(Context context, e.c cVar, Resources resources, int i10, boolean z10) {
        e.d dVarE = e(cVar, i10, z10);
        if (dVarE == null) {
            return null;
        }
        Typeface typefaceCreateFromResourcesFontFile = g.createFromResourcesFontFile(context, resources, dVarE.getResourceId(), dVarE.getFileName(), 0, 0);
        a(typefaceCreateFromResourcesFontFile, cVar);
        return typefaceCreateFromResourcesFontFile;
    }

    public Typeface c(Context context, Typeface typeface, int i10, boolean z10) {
        Typeface typefaceA;
        try {
            typefaceA = o.a(this, context, typeface, i10, z10);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? typeface : typefaceA;
    }

    public Typeface createFromFontFamilyFilesResourceEntry(Context context, e.c cVar, Resources resources, int i10) {
        e.d dVarD = d(cVar, i10);
        if (dVarD == null) {
            return null;
        }
        Typeface typefaceCreateFromResourcesFontFile = g.createFromResourcesFontFile(context, resources, dVarD.getResourceId(), dVarD.getFileName(), 0, i10);
        a(typefaceCreateFromResourcesFontFile, cVar);
        return typefaceCreateFromResourcesFontFile;
    }

    public Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, @NonNull h.b[] bVarArr, int i10) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(findBestInfo(bVarArr, i10).getUri());
            try {
                Typeface typefaceCreateFromInputStream = createFromInputStream(context, inputStreamOpenInputStream);
                n.closeQuietly(inputStreamOpenInputStream);
                return typefaceCreateFromInputStream;
            } catch (IOException unused) {
                n.closeQuietly(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                n.closeQuietly(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public Typeface createFromInputStream(Context context, InputStream inputStream) {
        File tempFile = n.getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (n.copyToFile(tempFile, inputStream)) {
                return Typeface.createFromFile(tempFile.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            tempFile.delete();
        }
    }

    public Typeface createFromResourcesFontFile(Context context, Resources resources, int i10, String str, int i11) {
        File tempFile = n.getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (n.copyToFile(tempFile, resources, i10)) {
                return Typeface.createFromFile(tempFile.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            tempFile.delete();
        }
    }

    public final e.d d(e.c cVar, int i10) {
        return (e.d) f(cVar.getEntries(), i10, new b());
    }

    public final e.d e(e.c cVar, int i10, boolean z10) {
        return (e.d) g(cVar.getEntries(), i10, z10, new c());
    }

    public h.b findBestInfo(h.b[] bVarArr, int i10) {
        return (h.b) f(bVarArr, i10, new a());
    }

    public e.c h(Typeface typeface) {
        long jI = i(typeface);
        if (jI == 0) {
            return null;
        }
        return (e.c) this.f12469a.get(Long.valueOf(jI));
    }
}
