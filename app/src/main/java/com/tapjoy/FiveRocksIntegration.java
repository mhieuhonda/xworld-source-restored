package com.tapjoy;

import com.tapjoy.internal.j4;
import com.tapjoy.internal.n0;
import com.tapjoy.internal.z6;

/* JADX INFO: loaded from: classes6.dex */
public class FiveRocksIntegration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static n0<String, TJPlacement> f21880a = new n0<>();

    public static void a() {
        z6 z6Var = z6.f23466r;
        if (!z6Var.f23471c) {
            z6Var.f23471c = true;
        }
        z6.f23466r.a(new j4());
    }

    public static void addPlacementCallback(String str, TJPlacement tJPlacement) {
        synchronized (f21880a) {
            f21880a.put(str, tJPlacement);
        }
    }
}
