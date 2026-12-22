package v4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public static final int ID_NULL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f47065a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f47066b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f47067c = new Object();

    public static class a {
        public static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        public static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    public static class b {
        public static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        @NonNull
        public static ColorStateList b(@NonNull Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    public static class c {
        public static float a(@NonNull Resources resources, int i10) {
            return resources.getFloat(i10);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f47068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f47069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47070c;

        public d(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f47068a = colorStateList;
            this.f47069b = configuration;
            this.f47070c = theme == null ? 0 : theme.hashCode();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f47071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources.Theme f47072b;

        public e(Resources resources, Resources.Theme theme) {
            this.f47071a = resources;
            this.f47072b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f47071a.equals(eVar.f47071a) && androidx.core.util.d.equals(this.f47072b, eVar.f47072b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return androidx.core.util.d.hash(this.f47071a, this.f47072b);
        }
    }

    public static abstract class f {
        @NonNull
        public static Handler getHandler(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void callbackFailAsync(final int i10, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: v4.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47078a.onFontRetrievalFailed(i10);
                }
            });
        }

        public final void callbackSuccessAsync(@NonNull final Typeface typeface, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: v4.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47076a.onFontRetrieved(typeface);
                }
            });
        }

        public abstract void onFontRetrievalFailed(int i10);

        public abstract void onFontRetrieved(@NonNull Typeface typeface);
    }

    public static final class g {

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Object f47073a = new Object();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static Method f47074b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static boolean f47075c;

            /* JADX WARN: Removed duplicated region for block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void a(android.content.res.Resources.Theme r6) {
                /*
                    java.lang.Object r0 = v4.h.g.a.f47073a
                    monitor-enter(r0)
                    boolean r1 = v4.h.g.a.f47075c     // Catch: java.lang.Throwable -> L17
                    r2 = 0
                    if (r1 != 0) goto L23
                    r1 = 1
                    java.lang.Class<android.content.res.Resources$Theme> r3 = android.content.res.Resources.Theme.class
                    java.lang.String r4 = "rebase"
                    java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r2)     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    v4.h.g.a.f47074b = r3     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    r3.setAccessible(r1)     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    goto L21
                L17:
                    r6 = move-exception
                    goto L39
                L19:
                    r3 = move-exception
                    java.lang.String r4 = "ResourcesCompat"
                    java.lang.String r5 = "Failed to retrieve rebase() method"
                    android.util.Log.i(r4, r5, r3)     // Catch: java.lang.Throwable -> L17
                L21:
                    v4.h.g.a.f47075c = r1     // Catch: java.lang.Throwable -> L17
                L23:
                    java.lang.reflect.Method r1 = v4.h.g.a.f47074b     // Catch: java.lang.Throwable -> L17
                    if (r1 == 0) goto L37
                    r1.invoke(r6, r2)     // Catch: java.lang.Throwable -> L17 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
                    goto L37
                L2b:
                    r6 = move-exception
                    goto L2e
                L2d:
                    r6 = move-exception
                L2e:
                    java.lang.String r1 = "ResourcesCompat"
                    java.lang.String r3 = "Failed to invoke rebase() method via reflection"
                    android.util.Log.i(r1, r3, r6)     // Catch: java.lang.Throwable -> L17
                    v4.h.g.a.f47074b = r2     // Catch: java.lang.Throwable -> L17
                L37:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    return
                L39:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: v4.h.g.a.a(android.content.res.Resources$Theme):void");
            }
        }

        public static class b {
            public static void a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void rebase(@NonNull Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.a(theme);
            } else {
                a.a(theme);
            }
        }
    }

    public static void a(e eVar, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f47067c) {
            try {
                WeakHashMap weakHashMap = f47066b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(eVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(eVar, sparseArray);
                }
                sparseArray.append(i10, new d(colorStateList, eVar.f47071a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f47070c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList b(v4.h.e r5, int r6) {
        /*
            java.lang.Object r0 = v4.h.f47067c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = v4.h.f47066b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            v4.h$d r2 = (v4.h.d) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f47069b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f47071a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f47072b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f47070c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f47070c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f47068a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v4.h.b(v4.h$e, int):android.content.res.ColorStateList");
    }

    public static TypedValue c() {
        ThreadLocal threadLocal = f47065a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static void clearCachesForTheme(@NonNull Resources.Theme theme) {
        synchronized (f47067c) {
            try {
                Iterator it = f47066b.keySet().iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (eVar != null && theme.equals(eVar.f47072b)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ColorStateList d(Resources resources, int i10, Resources.Theme theme) {
        if (e(resources, i10)) {
            return null;
        }
        try {
            return v4.c.createFromXml(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    public static boolean e(Resources resources, int i10) {
        TypedValue typedValueC = c();
        resources.getValue(i10, typedValueC, true);
        int i11 = typedValueC.type;
        return i11 >= 28 && i11 <= 31;
    }

    public static Typeface f(Context context, int i10, TypedValue typedValue, int i11, f fVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceG = g(context, resources, typedValue, i10, i11, fVar, handler, z10, z11);
        if (typefaceG != null || fVar != null || z11) {
            return typefaceG;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface g(android.content.Context r13, android.content.res.Resources r14, android.util.TypedValue r15, int r16, int r17, v4.h.f r18, android.os.Handler r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v4.h.g(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, v4.h$f, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }

    public static Typeface getCachedFont(@NonNull Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    public static int getColor(@NonNull Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return b.a(resources, i10, theme);
    }

    public static ColorStateList getColorStateList(@NonNull Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        e eVar = new e(resources, theme);
        ColorStateList colorStateListB = b(eVar, i10);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListD = d(resources, i10, theme);
        if (colorStateListD == null) {
            return b.b(resources, i10, theme);
        }
        a(eVar, i10, colorStateListD, theme);
        return colorStateListD;
    }

    public static Drawable getDrawable(@NonNull Resources resources, int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return a.a(resources, i10, theme);
    }

    public static Drawable getDrawableForDensity(@NonNull Resources resources, int i10, int i11, Resources.Theme theme) throws Resources.NotFoundException {
        return a.b(resources, i10, i11, theme);
    }

    public static float getFloat(@NonNull Resources resources, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return c.a(resources, i10);
        }
        TypedValue typedValueC = c();
        resources.getValue(i10, typedValueC, true);
        if (typedValueC.type == 4) {
            return typedValueC.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i10) + " type #0x" + Integer.toHexString(typedValueC.type) + " is not valid");
    }

    public static Typeface getFont(@NonNull Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    public static void getFont(@NonNull Context context, int i10, @NonNull f fVar, Handler handler) throws Resources.NotFoundException {
        androidx.core.util.i.checkNotNull(fVar);
        if (context.isRestricted()) {
            fVar.callbackFailAsync(-4, handler);
        } else {
            f(context, i10, new TypedValue(), 0, fVar, handler, false, false);
        }
    }

    public static Typeface getFont(@NonNull Context context, int i10, @NonNull TypedValue typedValue, int i11, f fVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i10, typedValue, i11, fVar, null, true, false);
    }
}
