package com.tapjoy.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class x7 extends o7 implements n6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u0<x7> f23396d = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23398c;

    public static class a implements u0<x7> {
        @Override // com.tapjoy.internal.u0
        public x7 a(z0 z0Var) throws IOException {
            a1 a1Var = (a1) z0Var;
            a1Var.k();
            String strA = "";
            String strA2 = strA;
            while (a1Var.o()) {
                String strT = a1Var.t();
                if (FirebaseAnalytics.Param.CAMPAIGN_ID.equals(strT)) {
                    strA = a1Var.a("");
                } else if ("product_id".equals(strT)) {
                    strA2 = a1Var.a("");
                } else {
                    a1Var.B();
                }
            }
            a1Var.n();
            return new x7(strA, strA2);
        }
    }

    public x7(String str, String str2) {
        this.f23397b = str;
        this.f23398c = str2;
    }
}
