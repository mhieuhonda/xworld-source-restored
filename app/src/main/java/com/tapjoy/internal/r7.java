package com.tapjoy.internal;

import android.graphics.Rect;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class r7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u0<r7> f23147h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f23148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k6 f23154g;

    public static class a implements u0<r7> {
        @Override // com.tapjoy.internal.u0
        public r7 a(z0 z0Var) throws IOException {
            a1 a1Var = (a1) z0Var;
            a1Var.k();
            Rect rect = null;
            String strW = null;
            String strE = null;
            String strE2 = null;
            o7 o7VarA = null;
            boolean zP = false;
            String strW2 = "";
            while (a1Var.o()) {
                String strT = a1Var.t();
                if ("region".equals(strT)) {
                    rect = (Rect) a1Var.a(v0.f23248b);
                } else if ("value".equals(strT)) {
                    strW = a1Var.w();
                } else if ("dismiss".equals(strT)) {
                    zP = a1Var.p();
                } else if ("url".equals(strT)) {
                    strW2 = a1Var.w();
                } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strT)) {
                    strE = a1Var.e();
                } else if ("ad_content".equals(strT)) {
                    strE2 = a1Var.e();
                } else if (o7.a(strT)) {
                    o7VarA = o7.a(strT, a1Var);
                } else {
                    a1Var.B();
                }
            }
            a1Var.n();
            return new r7(rect, strW, zP, strW2, strE, strE2, o7VarA);
        }
    }

    public r7(Rect rect, String str, boolean z10, String str2, String str3, String str4, k6 k6Var) {
        this.f23148a = rect;
        this.f23149b = str;
        this.f23150c = z10;
        this.f23151d = str2;
        this.f23152e = str3;
        this.f23153f = str4;
        this.f23154g = k6Var;
    }
}
