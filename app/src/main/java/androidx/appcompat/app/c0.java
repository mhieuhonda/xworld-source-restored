package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f779h;

    public static void a(Resources resources) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return;
        }
        if (i10 >= 24) {
            c(resources);
        } else {
            b(resources);
        }
    }

    public static void b(Resources resources) {
        Object obj;
        if (!f773b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f772a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e10);
            }
            f773b = true;
        }
        Field field = f772a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        d(obj);
    }

    public static void c(Resources resources) {
        Object obj;
        if (!f779h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f778g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
            }
            f779h = true;
        }
        Field field = f778g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e11) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f773b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f772a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
            }
            f773b = true;
        }
        Field field2 = f772a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e13) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
            }
        }
        if (obj2 != null) {
            d(obj2);
        }
    }

    public static void d(Object obj) {
        LongSparseArray longSparseArray;
        if (!f775d) {
            try {
                f774c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e10) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e10);
            }
            f775d = true;
        }
        Class cls = f774c;
        if (cls == null) {
            return;
        }
        if (!f777f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f776e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e11);
            }
            f777f = true;
        }
        Field field = f776e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e12) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e12);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
