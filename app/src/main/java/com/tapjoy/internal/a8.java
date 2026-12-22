package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes6.dex */
public class a8 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u0<a8> f22360m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c8 f22361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c8 f22362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c8 f22363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c8 f22364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f22369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y7 f22371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y7 f22372l;

    public static class a implements u0<a8> {
        @Override // com.tapjoy.internal.u0
        public a8 a(z0 z0Var) {
            return new a8(z0Var);
        }
    }

    public a8(z0 z0Var) throws IOException {
        this.f22365e = 9;
        this.f22366f = 10;
        this.f22370j = false;
        a1 a1Var = (a1) z0Var;
        a1Var.k();
        while (a1Var.o()) {
            String strT = a1Var.t();
            if ("x".equals(strT)) {
                this.f22361a = c8.a(a1Var.w());
            } else if ("y".equals(strT)) {
                this.f22362b = c8.a(a1Var.w());
            } else if ("width".equals(strT)) {
                this.f22363c = c8.a(a1Var.w());
            } else if ("height".equals(strT)) {
                this.f22364d = c8.a(a1Var.w());
            } else if ("url".equals(strT)) {
                this.f22367g = a1Var.w();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strT)) {
                this.f22368h = a1Var.w();
            } else if ("ad_content".equals(strT)) {
                this.f22369i = a1Var.w();
            } else if ("dismiss".equals(strT)) {
                this.f22370j = a1Var.p();
            } else if ("value".equals(strT)) {
                a1Var.w();
            } else if (RichContent.RICH_TYPE_IMAGE.equals(strT)) {
                this.f22371k = (y7) a1Var.a(y7.f23434f);
            } else if ("image_clicked".equals(strT)) {
                this.f22372l = (y7) a1Var.a(y7.f23434f);
            } else if ("align".equals(strT)) {
                String strW = a1Var.w();
                if ("left".equals(strW)) {
                    this.f22365e = 9;
                } else if (TJAdUnitConstants.String.RIGHT.equals(strW)) {
                    this.f22365e = 11;
                } else if ("center".equals(strW)) {
                    this.f22365e = 14;
                } else {
                    a1Var.B();
                }
            } else if ("valign".equals(strT)) {
                String strW2 = a1Var.w();
                if ("top".equals(strW2)) {
                    this.f22366f = 10;
                } else if ("middle".equals(strW2)) {
                    this.f22366f = 15;
                } else if (TJAdUnitConstants.String.BOTTOM.equals(strW2)) {
                    this.f22366f = 12;
                } else {
                    a1Var.B();
                }
            } else {
                a1Var.B();
            }
        }
        a1Var.n();
    }
}
