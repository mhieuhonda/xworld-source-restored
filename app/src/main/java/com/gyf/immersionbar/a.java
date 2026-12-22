package com.gyf.immersionbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import com.gyf.immersionbar.g;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19346g;

    public a(Activity activity) {
        this.f19345f = activity.getResources().getConfiguration().orientation == 1;
        this.f19346g = j(activity);
        this.f19340a = c(activity, "status_bar_height");
        this.f19341b = b(activity);
        int iE = e(activity);
        this.f19343d = iE;
        this.f19344e = h(activity);
        this.f19342c = iE > 0;
    }

    public static int c(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize && (Build.VERSION.SDK_INT < 29 || str.equals("status_bar_height"))) {
                    return dimensionPixelSize2;
                }
                float f10 = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f10 >= 0.0f ? f10 + 0.5f : f10 - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    public static int f(Context context) {
        return c(context, context.getResources().getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    public static int i(Context context) {
        return c(context, "navigation_bar_width");
    }

    public int a() {
        return this.f19341b;
    }

    public final int b(Activity activity) {
        View viewFindViewById = activity.getWindow().findViewById(R$id.action_bar_container);
        int measuredHeight = viewFindViewById != null ? viewFindViewById.getMeasuredHeight() : 0;
        if (measuredHeight != 0) {
            return measuredHeight;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
    }

    public int d() {
        return this.f19343d;
    }

    public final int e(Context context) {
        if (l((Activity) context)) {
            return f(context);
        }
        return 0;
    }

    public int g() {
        return this.f19344e;
    }

    public final int h(Context context) {
        if (l((Activity) context)) {
            return c(context, "navigation_bar_width");
        }
        return 0;
    }

    public final float j(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        float f10 = displayMetrics.widthPixels;
        float f11 = displayMetrics.density;
        return Math.min(f10 / f11, displayMetrics.heightPixels / f11);
    }

    public int k() {
        return this.f19340a;
    }

    public final boolean l(Activity activity) {
        g.a gestureBean = g.getGestureBean(activity);
        if (!gestureBean.checkNavigation && gestureBean.isGesture) {
            return false;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        int i11 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i11 - displayMetrics2.widthPixels > 0 || i10 - displayMetrics2.heightPixels > 0;
    }

    public boolean m() {
        return this.f19342c;
    }

    public boolean n() {
        return this.f19346g >= 600.0f || this.f19345f;
    }
}
