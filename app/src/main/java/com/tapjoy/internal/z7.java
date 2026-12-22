package com.tapjoy.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vk.silentauth.SilentAuthInfo;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class z7 extends o7 implements o6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u0<z7> f23485f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23489e;

    public static class a implements u0<z7> {
        @Override // com.tapjoy.internal.u0
        public z7 a(z0 z0Var) throws IOException {
            a1 a1Var = (a1) z0Var;
            a1Var.k();
            String strW = null;
            String strW2 = null;
            int iR = 1;
            String strW3 = null;
            while (a1Var.o()) {
                String strT = a1Var.t();
                if ("id".equals(strT)) {
                    strW = a1Var.w();
                } else if ("name".equals(strT)) {
                    strW3 = a1Var.w();
                } else if (FirebaseAnalytics.Param.QUANTITY.equals(strT)) {
                    iR = a1Var.r();
                } else if (SilentAuthInfo.KEY_TOKEN.equals(strT)) {
                    strW2 = a1Var.w();
                } else {
                    a1Var.B();
                }
            }
            a1Var.n();
            return new z7(strW, strW3, iR, strW2);
        }
    }

    public z7(String str, String str2, int i10, String str3) {
        this.f23486b = str;
        this.f23487c = str2;
        this.f23488d = i10;
        this.f23489e = str3;
    }
}
