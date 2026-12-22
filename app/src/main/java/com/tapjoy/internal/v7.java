package com.tapjoy.internal;

import android.graphics.Point;
import android.os.SystemClock;
import androidx.constraintlayout.core.motion.utils.x;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vk.silentauth.SilentAuthInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class v7 extends p7 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u0<v7> f23273m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y7 f23274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y7 f23275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y7 f23276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Point f23277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y7 f23278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y7 f23279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k6 f23281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<r7> f23282i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<r7> f23283j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<String, Object> f23284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public w7 f23285l;

    public static class a implements u0<v7> {
        @Override // com.tapjoy.internal.u0
        public v7 a(z0 z0Var) {
            return new v7(z0Var);
        }
    }

    public v7() {
    }

    public boolean a() {
        return (this.f23276c == null || this.f23275b == null || this.f23279f == null) ? false : true;
    }

    public boolean b() {
        return (this.f23276c == null || this.f23274a == null || this.f23278e == null) ? false : true;
    }

    public v7(z0 z0Var) throws IOException {
        a1 a1Var = (a1) z0Var;
        a1Var.k();
        String strE = null;
        String strE2 = null;
        while (a1Var.o()) {
            String strT = a1Var.t();
            if (x.a.S_FRAME.equals(strT)) {
                a1Var.k();
                while (a1Var.o()) {
                    String strT2 = a1Var.t();
                    if (TJAdUnitConstants.String.PORTRAIT.equals(strT2)) {
                        this.f23274a = y7.f23434f.a(a1Var);
                    } else if (TJAdUnitConstants.String.LANDSCAPE.equals(strT2)) {
                        this.f23275b = y7.f23434f.a(a1Var);
                    } else if ("close_button".equals(strT2)) {
                        this.f23276c = y7.f23434f.a(a1Var);
                    } else if ("close_button_offset".equals(strT2)) {
                        this.f23277d = v0.f23247a.a(a1Var);
                    } else {
                        a1Var.B();
                    }
                }
                a1Var.n();
            } else if ("creative".equals(strT)) {
                a1Var.k();
                while (a1Var.o()) {
                    String strT3 = a1Var.t();
                    if (TJAdUnitConstants.String.PORTRAIT.equals(strT3)) {
                        this.f23278e = y7.f23434f.a(a1Var);
                    } else if (TJAdUnitConstants.String.LANDSCAPE.equals(strT3)) {
                        this.f23279f = y7.f23434f.a(a1Var);
                    } else {
                        a1Var.B();
                    }
                }
                a1Var.n();
            } else if ("url".equals(strT)) {
                this.f23280g = a1Var.e();
            } else if (Arrays.binarySearch(o7.f23026a, strT) >= 0) {
                this.f23281h = o7.a(strT, a1Var);
            } else if ("mappings".equals(strT)) {
                a1Var.k();
                while (a1Var.o()) {
                    String strT4 = a1Var.t();
                    if (TJAdUnitConstants.String.PORTRAIT.equals(strT4)) {
                        a1Var.a(this.f23282i, r7.f23147h);
                    } else if (TJAdUnitConstants.String.LANDSCAPE.equals(strT4)) {
                        a1Var.a(this.f23283j, r7.f23147h);
                    } else {
                        a1Var.B();
                    }
                }
                a1Var.n();
            } else if ("meta".equals(strT)) {
                this.f23284k = a1Var.d();
            } else if (SilentAuthInfo.KEY_TTL.equals(strT)) {
                a1Var.q();
                SystemClock.elapsedRealtime();
            } else if ("no_more_today".equals(strT)) {
                this.f23285l = w7.f23362d.a(a1Var);
            } else if ("ad_content".equals(strT)) {
                strE2 = a1Var.e();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strT)) {
                strE = a1Var.e();
            } else {
                a1Var.B();
            }
        }
        a1Var.n();
        if (this.f23280g == null) {
            this.f23280g = "";
        }
        ArrayList<r7> arrayList = this.f23282i;
        if (arrayList != null) {
            for (r7 r7Var : arrayList) {
                if (r7Var.f23153f == null) {
                    r7Var.f23153f = strE2;
                }
                if (r7Var.f23152e == null) {
                    r7Var.f23152e = strE;
                }
            }
        }
        ArrayList<r7> arrayList2 = this.f23283j;
        if (arrayList2 != null) {
            for (r7 r7Var2 : arrayList2) {
                if (r7Var2.f23153f == null) {
                    r7Var2.f23153f = strE2;
                }
                if (r7Var2.f23152e == null) {
                    r7Var2.f23152e = strE;
                }
            }
        }
    }
}
