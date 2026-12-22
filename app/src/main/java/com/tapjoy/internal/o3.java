package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tapjoy.internal.d3;
import com.tapjoy.internal.p3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class o3 implements d3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static o3 f23005g = new o3();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Handler f23006h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f23007i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Runnable f23008j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Runnable f23009k = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23011b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23015f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<d> f23010a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p3 f23013d = new p3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e3 f23012c = new e3();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w3 f23014e = new w3(new s3());

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            o3 o3Var = o3.f23005g;
            o3Var.f23011b = 0;
            o3Var.f23015f = System.nanoTime();
            o3Var.f23013d.c();
            long jNanoTime = System.nanoTime();
            f3 f3Var = o3Var.f23012c.f22573b;
            if (o3Var.f23013d.b().size() > 0) {
                for (String str : o3Var.f23013d.b()) {
                    JSONObject jSONObjectA = f3Var.a(null);
                    View view = o3Var.f23013d.f23048c.get(str);
                    g3 g3Var = o3Var.f23012c.f22572a;
                    String str2 = o3Var.f23013d.f23052g.get(str);
                    if (str2 != null) {
                        JSONObject jSONObjectA2 = g3Var.a(view);
                        h3.a(jSONObjectA2, str);
                        try {
                            jSONObjectA2.put("notVisibleReason", str2);
                        } catch (JSONException e10) {
                            com.tapjoy.internal.a.a("Error with setting not visible reason", (Exception) e10);
                        }
                        h3.a(jSONObjectA, jSONObjectA2);
                    }
                    h3.a(jSONObjectA);
                    HashSet hashSet = new HashSet();
                    hashSet.add(str);
                    w3 w3Var = o3Var.f23014e;
                    w3Var.f23301b.a(new u3(w3Var, hashSet, jSONObjectA, jNanoTime));
                }
            }
            if (o3Var.f23013d.a().size() > 0) {
                JSONObject jSONObjectA3 = f3Var.a(null);
                o3Var.a(null, f3Var, jSONObjectA3, x3.PARENT_VIEW);
                h3.a(jSONObjectA3);
                w3 w3Var2 = o3Var.f23014e;
                w3Var2.f23301b.a(new v3(w3Var2, o3Var.f23013d.a(), jSONObjectA3, jNanoTime));
            } else {
                o3Var.f23014e.a();
            }
            p3 p3Var = o3Var.f23013d;
            p3Var.f23046a.clear();
            p3Var.f23047b.clear();
            p3Var.f23048c.clear();
            p3Var.f23049d.clear();
            p3Var.f23050e.clear();
            p3Var.f23051f.clear();
            p3Var.f23052g.clear();
            p3Var.f23053h = false;
            long jNanoTime2 = System.nanoTime() - o3Var.f23015f;
            if (o3Var.f23010a.size() > 0) {
                for (d dVar : o3Var.f23010a) {
                    dVar.b(o3Var.f23011b, TimeUnit.NANOSECONDS.toMillis(jNanoTime2));
                    if (dVar instanceof c) {
                        ((c) dVar).a(o3Var.f23011b, jNanoTime2);
                    }
                }
            }
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Handler handler = o3.f23007i;
            if (handler != null) {
                handler.post(o3.f23008j);
                o3.f23007i.postDelayed(o3.f23009k, 200L);
            }
        }
    }

    public interface c extends d {
        void a(int i10, long j10);
    }

    public interface d {
        void b(int i10, long j10);
    }

    public final void a(View view, d3 d3Var, JSONObject jSONObject, x3 x3Var) {
        d3Var.a(view, jSONObject, this, x3Var == x3.PARENT_VIEW);
    }

    public void b() {
        Handler handler = f23007i;
        if (handler != null) {
            handler.removeCallbacks(f23009k);
            f23007i = null;
        }
    }

    public void a() {
        if (f23007i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f23007i = handler;
            handler.post(f23008j);
            f23007i.postDelayed(f23009k, 200L);
        }
    }

    public void a(View view, d3 d3Var, JSONObject jSONObject) {
        String str;
        if (com.tapjoy.internal.a.b(view) == null) {
            p3 p3Var = this.f23013d;
            x3 x3Var = p3Var.f23049d.contains(view) ? x3.PARENT_VIEW : p3Var.f23053h ? x3.OBSTRUCTION_VIEW : x3.UNDERLYING_VIEW;
            if (x3Var == x3.UNDERLYING_VIEW) {
                return;
            }
            JSONObject jSONObjectA = d3Var.a(view);
            h3.a(jSONObject, jSONObjectA);
            p3 p3Var2 = this.f23013d;
            if (p3Var2.f23046a.size() == 0) {
                str = null;
            } else {
                String str2 = p3Var2.f23046a.get(view);
                if (str2 != null) {
                    p3Var2.f23046a.remove(view);
                }
                str = str2;
            }
            if (str != null) {
                h3.a(jSONObjectA, str);
                this.f23013d.f23053h = true;
            } else {
                p3 p3Var3 = this.f23013d;
                p3.a aVar = p3Var3.f23047b.get(view);
                if (aVar != null) {
                    p3Var3.f23047b.remove(view);
                }
                if (aVar != null) {
                    h3.a(jSONObjectA, aVar);
                }
                d3Var.a(view, jSONObjectA, this, x3Var == x3.PARENT_VIEW);
            }
            this.f23011b++;
        }
    }
}
