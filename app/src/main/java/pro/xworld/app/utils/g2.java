package pro.xworld.app.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.a3;
import java.lang.reflect.Field;
import pro.xworld.app.WorldApplication;

/* JADX INFO: loaded from: classes8.dex */
public class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f41446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f41447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f41448c;

    static {
        try {
            f41446a = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException e10) {
            e10.printStackTrace();
        }
        try {
            f41447b = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException e11) {
            e11.printStackTrace();
        }
    }

    public static void a(Window window, int i10) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f41446a;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i10) {
                    f41446a.set(attributes, Integer.valueOf(i10));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            }
        }
    }

    public static void b(View view, boolean z10) {
        int systemUiVisibility = view.getSystemUiVisibility();
        int i10 = z10 ? f41447b | systemUiVisibility : (~f41447b) & systemUiVisibility;
        if (i10 != systemUiVisibility) {
            view.setSystemUiVisibility(i10);
        }
    }

    public static void c(Window window, boolean z10) {
        if (z10) {
            window.getDecorView().setSystemUiVisibility(9216);
        } else {
            window.getDecorView().setSystemUiVisibility(1024);
        }
    }

    public static void d(Window window) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL);
        window.getDecorView().setSystemUiVisibility(1280);
        window.setStatusBarColor(0);
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? resources.getDimensionPixelSize(identifier) : (int) Math.ceil(24 * resources.getDisplayMetrics().density);
    }

    public static int getStatusBarHeight1(Activity activity) {
        int i10;
        if (activity != null) {
            a3 rootWindowInsets = androidx.core.view.q1.getRootWindowInsets(activity.getWindow().getDecorView());
            if (rootWindowInsets != null && rootWindowInsets.hasInsets() && (i10 = rootWindowInsets.getInsetsIgnoringVisibility(a3.m.statusBars()).top) > 0) {
                return i10;
            }
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return resources.getDimensionPixelSize(identifier);
            }
        }
        return (int) Math.ceil(24 * WorldApplication.INSTANCE.instance().getResources().getDisplayMetrics().density);
    }

    public static void setDarkMode(Window window) {
        if (h1.isFlyme()) {
            setFlymeStatusBarDarkMode(window, true);
        } else if (h1.isOppo()) {
            setOppoStatusBarDarkMode(window, true);
        } else {
            c(window, true);
        }
    }

    public static void setFlymeStatusBarDarkMode(Window window, boolean z10) {
        b(window.getDecorView(), z10);
        a(window, 0);
    }

    public static void setLightMode(Window window) {
        if (h1.isFlyme()) {
            setFlymeStatusBarDarkMode(window, false);
        } else if (h1.isOppo()) {
            setOppoStatusBarDarkMode(window, false);
        } else {
            c(window, false);
        }
    }

    public static void setMainDarkMode(Window window) {
        if (f41448c == 1) {
            return;
        }
        setDarkMode(window);
        f41448c = 1;
    }

    public static void setMainLightMode(Window window) {
        if (f41448c == 2) {
            return;
        }
        setLightMode(window);
        f41448c = 2;
    }

    public static void setOppoStatusBarDarkMode(Window window, boolean z10) {
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    public static boolean setStatusBarLightMode(Activity activity, boolean z10) {
        View decorView = activity.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z10) {
            decorView.setSystemUiVisibility(systemUiVisibility | 8192);
            return true;
        }
        decorView.setSystemUiVisibility(systemUiVisibility & (-8193));
        return true;
    }

    public static void transparentStatusBar(Window window) {
        if (h1.isMiui() || h1.isFlyme() || h1.isOppo()) {
            d(window);
        } else {
            d(window);
        }
    }
}
