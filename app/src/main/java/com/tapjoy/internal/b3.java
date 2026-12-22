package com.tapjoy.internal;

import android.provider.Settings;
import com.tapjoy.internal.w2;

/* JADX INFO: loaded from: classes6.dex */
public class b3 implements a2, w2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b3 f22384f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22385a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c2 f22386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1 f22387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b2 f22388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v2 f22389e;

    public b3(c2 c2Var, z1 z1Var) {
        this.f22386b = c2Var;
        this.f22387c = z1Var;
    }

    public static b3 c() {
        if (f22384f == null) {
            f22384f = new b3(new c2(), new z1());
        }
        return f22384f;
    }

    public void a(boolean z10) {
        if (z10) {
            o3.f23005g.a();
        } else {
            o3.f23005g.b();
        }
    }

    public void b() {
        o3 o3Var = o3.f23005g;
        o3Var.b();
        o3Var.f23010a.clear();
        o3.f23006h.post(new n3(o3Var));
        w2 w2Var = w2.f23296d;
        w2Var.f23297a = false;
        w2Var.f23298b = false;
        w2Var.f23299c = null;
        b2 b2Var = this.f22388d;
        b2Var.f22379a.getContentResolver().unregisterContentObserver(b2Var);
    }

    public void a() {
        w2 w2Var = w2.f23296d;
        w2Var.f23299c = this;
        w2Var.f23297a = true;
        w2Var.f23298b = false;
        w2Var.a();
        o3.f23005g.a();
        b2 b2Var = this.f22388d;
        b2Var.f22383e = b2Var.a();
        b2Var.b();
        b2Var.f22379a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, b2Var);
    }
}
