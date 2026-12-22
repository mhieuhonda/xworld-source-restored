package com.tapjoy.internal;

import android.os.SystemClock;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.internal.e5;
import com.tapjoy.internal.w4;
import com.tapjoy.internal.y4;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c7 f23391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w6 f23392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23393c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y4.a f23394d = new y4.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23395e;

    public x6(c7 c7Var, w6 w6Var) {
        this.f23391a = c7Var;
        this.f23392b = w6Var;
    }

    public void a() {
        a(a(z4.APP, "install"));
    }

    public void b() {
        a(a(z4.APP, TapjoyConstants.TJC_REFERRER));
    }

    public void c() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f23395e;
        this.f23391a.a(jElapsedRealtime);
        w4.a aVarA = a(z4.APP, "session");
        aVarA.f23333i = Long.valueOf(jElapsedRealtime);
        a(aVarA);
        this.f23395e = 0L;
        this.f23391a.a(aVarA.f23329e.longValue(), jElapsedRealtime);
        w6 w6Var = this.f23392b;
        if (w6Var.f23360d != null) {
            w6Var.a();
            new v6(w6Var, 300L).run();
        }
        w6Var.f23357a.flush();
    }

    public void d() {
    }

    public void a(String str, String str2, double d10, String str3, String str4, String str5) {
        this.f23391a.a(str2, d10);
        w4.a aVarA = a(z4.APP, FirebaseAnalytics.Event.PURCHASE);
        e5.a aVar = new e5.a();
        aVar.f22590c = str;
        aVar.f22593f = str2;
        aVar.f22592e = Double.valueOf(d10);
        if (str5 != null) {
            aVar.f22600m = str5;
        }
        if (str3 != null) {
            aVar.f22602o = str3;
        }
        if (str4 != null) {
            aVar.f22603p = str4;
        }
        aVarA.f23340p = aVar.b();
        a(aVarA);
        this.f23391a.a(aVarA.f23329e.longValue(), d10);
    }

    public void b(String str) {
        w4.a aVarA = a(z4.APP, "push_show");
        aVarA.f23343s = new d5(null, null, str);
        a(aVarA);
    }

    public void a(String str) {
        w4.a aVarA = a(z4.APP, "push_ignore");
        aVarA.f23343s = new d5(null, null, str);
        a(aVarA);
    }

    public void a(String str, String str2, String str3, String str4, Map<String, Long> map) {
        w4.a aVarA = a(z4.CUSTOM, str2);
        aVarA.f23344t = str;
        aVarA.f23345u = str3;
        aVarA.f23346v = str4;
        if (map != null) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                aVarA.f23347w.add(new a5(entry.getKey(), entry.getValue(), x8.f23400e));
            }
        }
        a(aVarA);
    }

    public void a(Map<String, Object> map) {
        w4.a aVarA = a(z4.CAMPAIGN, TJAdUnitConstants.String.AD_IMPRESSION);
        if (map != null) {
            aVarA.f23342r = t0.a(map);
        }
        a(aVarA);
    }

    public void a(Map<String, Object> map, long j10) {
        w4.a aVarA = a(z4.CAMPAIGN, ViewHierarchyConstants.VIEW_KEY);
        aVarA.f23333i = Long.valueOf(j10);
        if (map != null) {
            aVarA.f23342r = t0.a(map);
        }
        a(aVarA);
    }

    public void a(Map<String, Object> map, String str) {
        w4.a aVarA = a(z4.CAMPAIGN, TJAdUnitConstants.String.CLICK);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("region", str);
        aVarA.f23342r = t0.a(linkedHashMap);
        a(aVarA);
    }

    public final w4.a a(z4 z4Var, String str) {
        c5 c5VarA = this.f23391a.a();
        w4.a aVar = new w4.a();
        aVar.f23331g = c7.f22493f;
        aVar.f23327c = z4Var;
        aVar.f23328d = str;
        if (p.f23037a) {
            aVar.f23329e = Long.valueOf(p.a());
            aVar.f23330f = Long.valueOf(System.currentTimeMillis());
        } else {
            aVar.f23329e = Long.valueOf(System.currentTimeMillis());
            aVar.f23332h = Long.valueOf(SystemClock.elapsedRealtime());
        }
        aVar.f23334j = c5VarA.f22462c;
        aVar.f23335k = c5VarA.f22463d;
        aVar.f23336l = c5VarA.f22464e;
        return aVar;
    }

    public final synchronized void a(w4.a aVar) {
        try {
            if (aVar.f23327c != z4.USAGES) {
                int i10 = this.f23393c;
                this.f23393c = i10 + 1;
                aVar.f23338n = Integer.valueOf(i10);
                y4.a aVar2 = this.f23394d;
                if (aVar2.f23419c != null) {
                    aVar.f23339o = aVar2.b();
                }
                y4.a aVar3 = this.f23394d;
                aVar3.f23419c = aVar.f23327c;
                aVar3.f23420d = aVar.f23328d;
                aVar3.f23421e = aVar.f23344t;
            }
            this.f23392b.a(aVar.b());
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
