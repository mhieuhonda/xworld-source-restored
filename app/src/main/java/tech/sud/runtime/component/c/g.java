package tech.sud.runtime.component.c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import java.util.List;
import tech.sud.runtime.component.c.b;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f46221a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f46222b = -1;

    /* JADX INFO: renamed from: tech.sud.runtime.component.c.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f46223a;

        static {
            int[] iArr = new int[b.a.values().length];
            f46223a = iArr;
            try {
                iArr[b.a.huawei.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46223a[b.a.xiaomi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46223a[b.a.oppo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46223a[b.a.vivo.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46223a[b.a.smartisan.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static boolean a(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return b(context);
        }
        if (i10 < 26) {
            return false;
        }
        int i11 = AnonymousClass1.f46223a[b.a().ordinal()];
        if (i11 == 1) {
            return c(context);
        }
        if (i11 == 2) {
            return a();
        }
        if (i11 == 3) {
            return f(context);
        }
        if (i11 == 4) {
            return g(context);
        }
        if (i11 != 5) {
            return false;
        }
        return h(context);
    }

    public static int b() {
        return 82;
    }

    public static int c() {
        return 104;
    }

    public static boolean d(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "display_notch_status", 0) != 1;
    }

    public static boolean e(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "force_black", 0) != 1;
    }

    public static boolean f(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean g(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean h(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("smartisanos.api.DisplayUtilsSmt");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 1)).booleanValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static int[] i(Context context) {
        DisplayCutout displayCutout;
        List boundingRects;
        Rect rect;
        int[] iArr = {0, 0};
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            WindowInsets rootWindowInsets = ((Activity) context).getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && boundingRects.size() > 0 && (rect = (Rect) boundingRects.get(0)) != null) {
                iArr[0] = rect.width();
                iArr[1] = rect.height();
                return iArr;
            }
        } else if (i10 >= 26) {
            int i11 = AnonymousClass1.f46223a[b.a().ordinal()];
            if (i11 == 1) {
                int[] iArrJ = j(context);
                iArr[0] = iArrJ[0];
                iArr[1] = iArrJ[1];
            } else {
                if (i11 == 2) {
                    iArr[0] = k(context);
                    iArr[1] = l(context);
                    return iArr;
                }
                if (i11 == 3 || i11 == 4) {
                    iArr[1] = m(context);
                    return iArr;
                }
                if (i11 == 5) {
                    iArr[0] = c();
                    iArr[1] = b();
                    return iArr;
                }
            }
        }
        return iArr;
    }

    public static int[] j(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return iArr;
        }
    }

    public static int k(Context context) {
        int identifier;
        if (f46221a == -1 && (identifier = context.getResources().getIdentifier("notch_width", "dimen", "android")) > 0) {
            f46221a = context.getResources().getDimensionPixelSize(identifier);
        }
        return f46221a;
    }

    public static int l(Context context) {
        int identifier;
        if (f46222b == -1 && (identifier = context.getResources().getIdentifier("notch_height", "dimen", "android")) > 0) {
            f46222b = context.getResources().getDimensionPixelSize(identifier);
        }
        return f46222b;
    }

    public static int m(Context context) {
        int identifier;
        if (f46222b == -1 && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            f46222b = context.getResources().getDimensionPixelSize(identifier);
        }
        return f46222b;
    }

    public static void n(Context context) {
        Window window = ((Activity) context).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 2;
        window.setAttributes(attributes);
    }

    public static void o(Context context) {
        Window window = ((Activity) context).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
    }

    public static void p(Context context) {
        try {
            Window.class.getMethod("addExtraFlags", Integer.TYPE).invoke(((Activity) context).getWindow(), 1792);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void q(Context context) {
        Window window = ((Activity) context).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            Class<?> cls = Class.forName("com.huawei.android.view.LayoutParamsEx");
            cls.getMethod("addHwFlags", Integer.TYPE).invoke(cls.getConstructor(WindowManager.LayoutParams.class).newInstance(attributes), 65536);
            ((Activity) context).getWindowManager().updateViewLayout(window.getDecorView(), window.getDecorView().getLayoutParams());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean b(Context context) {
        DisplayCutout displayCutout;
        WindowInsets rootWindowInsets = ((Activity) context).getWindow().getDecorView().getRootWindowInsets();
        return (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || displayCutout.getBoundingRects() == null) ? false : true;
    }

    public static boolean c(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean a() {
        return j.a().a("ro.miui.notch").equals("1");
    }
}
