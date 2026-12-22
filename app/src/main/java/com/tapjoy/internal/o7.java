package com.tapjoy.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o7 implements k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f23026a;

    static {
        String[] strArr = {"reward", FirebaseAnalytics.Event.PURCHASE, "custom_action"};
        f23026a = strArr;
        Arrays.sort(strArr);
    }

    public void a(l6 l6Var) {
        if (this instanceof n6) {
            x7 x7Var = (x7) this;
            ((i4) l6Var).a(x7Var.f23397b, x7Var.f23398c);
        } else if (this instanceof o6) {
            z7 z7Var = (z7) this;
            ((i4) l6Var).a(z7Var.f23486b, z7Var.f23487c, z7Var.f23488d, z7Var.f23489e);
        }
    }

    public static boolean a(String str) {
        return Arrays.binarySearch(f23026a, str) >= 0;
    }

    public static o7 a(String str, z0 z0Var) {
        if ("reward".equals(str)) {
            return (o7) z0Var.b(z7.f23485f);
        }
        if (FirebaseAnalytics.Event.PURCHASE.equals(str)) {
            return (o7) z0Var.b(x7.f23396d);
        }
        return null;
    }
}
