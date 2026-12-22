package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements WindowMetricsCalculator {

    @NotNull
    public static final f0 INSTANCE = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15687a;

    static {
        String simpleName = f0.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f15687a = simpleName;
    }

    public final DisplayCutout a(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (d0.a(obj)) {
                return e0.a(obj);
            }
        } catch (ClassNotFoundException e10) {
            Log.w(f15687a, e10);
        } catch (IllegalAccessException e11) {
            Log.w(f15687a, e11);
        } catch (InstantiationException e12) {
            Log.w(f15687a, e12);
        } catch (NoSuchFieldException e13) {
            Log.w(f15687a, e13);
        } catch (NoSuchMethodException e14) {
            Log.w(f15687a, e14);
        } catch (InvocationTargetException e15) {
            Log.w(f15687a, e15);
        }
        return null;
    }

    public final int b(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void c(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    @Override // androidx.window.layout.WindowMetricsCalculator
    @NotNull
    public b0 computeCurrentWindowMetrics(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i10 = Build.VERSION.SDK_INT;
        return new b0(i10 >= 30 ? f.INSTANCE.currentWindowBounds(activity) : i10 >= 29 ? computeWindowBoundsQ$window_release(activity) : i10 >= 28 ? computeWindowBoundsP$window_release(activity) : i10 >= 24 ? computeWindowBoundsN$window_release(activity) : computeWindowBoundsIceCreamSandwich$window_release(activity));
    }

    @Override // androidx.window.layout.WindowMetricsCalculator
    @NotNull
    public b0 computeMaximumWindowMetrics(@NotNull Activity activity) {
        Rect rect;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            rect = f.INSTANCE.maximumWindowBounds(activity);
        } else {
            Display display = activity.getWindowManager().getDefaultDisplay();
            Intrinsics.checkNotNullExpressionValue(display, "display");
            Point realSizeForDisplay$window_release = getRealSizeForDisplay$window_release(display);
            rect = new Rect(0, 0, realSizeForDisplay$window_release.x, realSizeForDisplay$window_release.y);
        }
        return new b0(rect);
    }

    @NotNull
    public final Rect computeWindowBoundsIceCreamSandwich$window_release(@NotNull Activity activity) {
        int i10;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "defaultDisplay");
        Point realSizeForDisplay$window_release = getRealSizeForDisplay$window_release(defaultDisplay);
        Rect rect = new Rect();
        int i11 = realSizeForDisplay$window_release.x;
        if (i11 == 0 || (i10 = realSizeForDisplay$window_release.y) == 0) {
            defaultDisplay.getRectSize(rect);
            return rect;
        }
        rect.right = i11;
        rect.bottom = i10;
        return rect;
    }

    @NotNull
    public final Rect computeWindowBoundsN$window_release(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!b.INSTANCE.isInMultiWindowMode(activity)) {
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "defaultDisplay");
            Point realSizeForDisplay$window_release = getRealSizeForDisplay$window_release(defaultDisplay);
            int iB = b(activity);
            int i10 = rect.bottom;
            if (i10 + iB == realSizeForDisplay$window_release.y) {
                rect.bottom = i10 + iB;
                return rect;
            }
            int i11 = rect.right;
            if (i11 + iB == realSizeForDisplay$window_release.x) {
                rect.right = i11 + iB;
            }
        }
        return rect;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    public final Rect computeWindowBoundsP$window_release(@NotNull Activity activity) {
        DisplayCutout displayCutoutA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (b.INSTANCE.isInMultiWindowMode(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e10) {
            Log.w(f15687a, e10);
            c(activity, rect);
        } catch (NoSuchFieldException e11) {
            Log.w(f15687a, e11);
            c(activity, rect);
        } catch (NoSuchMethodException e12) {
            Log.w(f15687a, e12);
            c(activity, rect);
        } catch (InvocationTargetException e13) {
            Log.w(f15687a, e13);
            c(activity, rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        g gVar = g.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(currentDisplay, "currentDisplay");
        gVar.getRealSize(currentDisplay, point);
        b bVar = b.INSTANCE;
        if (!bVar.isInMultiWindowMode(activity)) {
            int iB = b(activity);
            int i10 = rect.bottom;
            if (i10 + iB == point.y) {
                rect.bottom = i10 + iB;
            } else {
                int i11 = rect.right;
                if (i11 + iB == point.x) {
                    rect.right = i11 + iB;
                } else if (rect.left == iB) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !bVar.isInMultiWindowMode(activity) && (displayCutoutA = a(currentDisplay)) != null) {
            int i12 = rect.left;
            l lVar = l.INSTANCE;
            if (i12 == lVar.safeInsetLeft(displayCutoutA)) {
                rect.left = 0;
            }
            if (point.x - rect.right == lVar.safeInsetRight(displayCutoutA)) {
                rect.right += lVar.safeInsetRight(displayCutoutA);
            }
            if (rect.top == lVar.safeInsetTop(displayCutoutA)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == lVar.safeInsetBottom(displayCutoutA)) {
                rect.bottom += lVar.safeInsetBottom(displayCutoutA);
            }
        }
        return rect;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    public final Rect computeWindowBoundsQ$window_release(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (objInvoke != null) {
                return new Rect((Rect) objInvoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException e10) {
            Log.w(f15687a, e10);
            return computeWindowBoundsP$window_release(activity);
        } catch (NoSuchFieldException e11) {
            Log.w(f15687a, e11);
            return computeWindowBoundsP$window_release(activity);
        } catch (NoSuchMethodException e12) {
            Log.w(f15687a, e12);
            return computeWindowBoundsP$window_release(activity);
        } catch (InvocationTargetException e13) {
            Log.w(f15687a, e13);
            return computeWindowBoundsP$window_release(activity);
        }
    }

    @NotNull
    public final Point getRealSizeForDisplay$window_release(@NotNull Display display) {
        Intrinsics.checkNotNullParameter(display, "display");
        Point point = new Point();
        g.INSTANCE.getRealSize(display, point);
        return point;
    }
}
