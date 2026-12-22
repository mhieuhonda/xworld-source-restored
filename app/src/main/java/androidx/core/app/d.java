package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f12247a = new Handler(Looper.getMainLooper());
    protected static final Class<?> activityThreadClass;
    protected static final Field mainThreadField;
    protected static final Method performStopActivity2ParamsMethod;
    protected static final Method performStopActivity3ParamsMethod;
    protected static final Method requestRelaunchActivityMethod;
    protected static final Field tokenField;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0171d f12248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f12249b;

        public a(C0171d c0171d, Object obj) {
            this.f12248a = c0171d;
            this.f12249b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12248a.f12254a = this.f12249b;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f12250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C0171d f12251b;

        public b(Application application, C0171d c0171d) {
            this.f12250a = application;
            this.f12251b = c0171d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12250a.unregisterActivityLifecycleCallbacks(this.f12251b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f12253b;

        public c(Object obj, Object obj2) {
            this.f12252a = obj;
            this.f12253b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.performStopActivity3ParamsMethod;
                if (method != null) {
                    method.invoke(this.f12252a, this.f12253b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.performStopActivity2ParamsMethod.invoke(this.f12252a, this.f12253b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    public static final class C0171d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f12254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f12255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12257d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12258e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12259f = false;

        public C0171d(Activity activity) {
            this.f12255b = activity;
            this.f12256c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f12255b == activity) {
                this.f12255b = null;
                this.f12258e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f12258e || this.f12259f || this.f12257d || !d.queueOnStopIfNecessary(this.f12254a, this.f12256c, activity)) {
                return;
            }
            this.f12259f = true;
            this.f12254a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f12255b == activity) {
                this.f12257d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsA = a();
        activityThreadClass = clsA;
        mainThreadField = b();
        tokenField = f();
        performStopActivity3ParamsMethod = d(clsA);
        performStopActivity2ParamsMethod = c(clsA);
        requestRelaunchActivityMethod = e(clsA);
    }

    public static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    public static boolean h(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && requestRelaunchActivityMethod == null) {
            return false;
        }
        if (performStopActivity2ParamsMethod == null && performStopActivity3ParamsMethod == null) {
            return false;
        }
        try {
            Object obj2 = tokenField.get(activity);
            if (obj2 == null || (obj = mainThreadField.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0171d c0171d = new C0171d(activity);
            application.registerActivityLifecycleCallbacks(c0171d);
            Handler handler = f12247a;
            handler.post(new a(c0171d, obj2));
            try {
                if (g()) {
                    Method method = requestRelaunchActivityMethod;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0171d));
                return true;
            } catch (Throwable th2) {
                f12247a.post(new b(application, c0171d));
                throw th2;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean queueOnStopIfNecessary(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = tokenField.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f12247a.postAtFrontOfQueue(new c(mainThreadField.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }
}
