package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes6.dex */
public class j7 {
    public final e A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final e f22822B;
    public final j C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f22824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f22825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f22826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f22827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f22828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f22829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f22830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f22831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f22832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f22833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f22834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f22835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f22836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f22837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f f22838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f22839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f22840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f22841s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f22842t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f22843u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f22844v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j f22845w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j f22846x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final j f22847y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final j f22848z;

    public j7(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f22823a = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("fiverocks", 0);
        this.f22824b = sharedPreferences;
        this.f22825c = new j(sharedPreferences, "sdk", null);
        this.f22826d = new j(sharedPreferences, "ir", null);
        this.f22827e = new g(sharedPreferences, "fql", 0);
        this.f22828f = new g(sharedPreferences, "fq", 0);
        this.f22829g = new j(sharedPreferences, "push", null);
        this.f22830h = new g(sharedPreferences, "ss", 0);
        this.f22831i = new h(sharedPreferences, "std", 0L);
        this.f22832j = new h(sharedPreferences, "slt", 0L);
        this.f22833k = new h(sharedPreferences, "sld", 0L);
        this.f22834l = new j(sharedPreferences, "ptc", null);
        this.f22835m = new g(sharedPreferences, "pc", 0);
        this.f22836n = new f(sharedPreferences, "ptp", androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);
        this.f22837o = new h(sharedPreferences, "lpt", 0L);
        this.f22838p = new f(sharedPreferences, "plp", androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);
        this.f22839q = new j(sharedPreferences, "ui", null);
        this.f22840r = new g(sharedPreferences, "ul", -1);
        this.f22841s = new g(sharedPreferences, "uf", -1);
        this.f22842t = new j(sharedPreferences, TapjoyConstants.TJC_USER_VARIABLE_1, null);
        this.f22843u = new j(sharedPreferences, TapjoyConstants.TJC_USER_VARIABLE_2, null);
        this.f22844v = new j(sharedPreferences, TapjoyConstants.TJC_USER_VARIABLE_3, null);
        this.f22845w = new j(sharedPreferences, TapjoyConstants.TJC_USER_VARIABLE_4, null);
        this.f22846x = new j(sharedPreferences, TapjoyConstants.TJC_USER_VARIABLE_5, null);
        this.f22847y = new j(sharedPreferences, "utags", null);
        this.f22848z = new j(sharedPreferences, "idfa", null);
        this.A = new e(sharedPreferences, "idfa.optout", false);
        this.f22822B = new e(sharedPreferences, "push.optout", false);
        this.C = new j(sharedPreferences, ru.ok.android.sdk.d.PARAM_APP_ID, null);
    }

    public static j7 a(Context context) {
        return new j7(context);
    }

    public SharedPreferences.Editor a() {
        return this.f22824b.edit();
    }

    public void a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f22824b.edit();
        editorEdit.putBoolean("gcm.onServer", z10);
        editorEdit.apply();
    }
}
