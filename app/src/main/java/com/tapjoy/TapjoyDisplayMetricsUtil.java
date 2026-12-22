package com.tapjoy;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyDisplayMetricsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Configuration f22279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DisplayMetrics f22280c = new DisplayMetrics();

    public TapjoyDisplayMetricsUtil(Context context) {
        this.f22278a = context;
        ((WindowManager) this.f22278a.getSystemService("window")).getDefaultDisplay().getMetrics(this.f22280c);
        this.f22279b = this.f22278a.getResources().getConfiguration();
    }

    public int getScreenDensityDPI() {
        return this.f22280c.densityDpi;
    }

    public float getScreenDensityScale() {
        return this.f22280c.density;
    }

    public int getScreenLayoutSize() {
        return this.f22279b.screenLayout & 15;
    }
}
