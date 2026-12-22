package io.adjoe.protection;

import androidx.annotation.NonNull;
import io.adjoe.protection.core.r;
import io.adjoe.protection.core.w;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f27502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f27503b;

    public class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w.a f27504a = new w.a();

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            this.f27504a.a(jSONObject);
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            this.f27504a.a(exc);
        }
    }

    public class b implements io.adjoe.protection.core.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f27505a;

        public b(c cVar) {
            this.f27505a = cVar;
        }

        @Override // io.adjoe.protection.core.g
        public final void a(r rVar) {
            if (this.f27505a == null) {
                return;
            }
            String strB = rVar.b();
            if (rVar.a() != null) {
                this.f27505a.a(rVar.a());
                return;
            }
            if (strB == null) {
                this.f27505a.a(new Exception("Empty body"));
                return;
            }
            if (!rVar.c()) {
                this.f27505a.a(rVar.a());
                return;
            }
            c cVar = this.f27505a;
            if (!(cVar instanceof d)) {
                cVar.a();
                return;
            }
            try {
                ((d) cVar).a(new JSONObject(strB));
            } catch (Exception e10) {
                this.f27505a.a(e10);
            }
        }

        @Override // io.adjoe.protection.core.g
        public final void onError(Exception exc) {
            c cVar = this.f27505a;
            if (cVar == null) {
                return;
            }
            cVar.a(exc);
        }
    }

    public static class c {
        public void a() {
        }

        public void a(Exception exc) {
        }
    }

    public static class d extends c {
        public void a(JSONObject jSONObject) {
        }
    }

    private e(String str) {
        f27502a = str;
    }

    public static e a(String str) {
        if (f27503b == null || !str.equals(f27502a)) {
            f27503b = new e(str);
        }
        return f27503b;
    }

    public final void b(String str, m mVar) {
        try {
            a("POST", n.b(str, mVar.a()).toString(), "/v0/log/warning", null);
        } catch (Exception unused) {
        }
    }

    public final void c(@NonNull String str, c cVar) {
        a("POST", str, "/v0/integrity", cVar);
    }

    public final void d(@NonNull String str, c cVar) {
        a("POST", str, "/v0/user/create", cVar);
    }

    public final void e(String str, c cVar) {
        a("POST", str, "/v0/user/device/update", cVar);
    }

    public final void a(@NonNull d dVar) {
        a("GET", null, "/v0/register-challenge", dVar);
    }

    public final void b(@NonNull String str, @NonNull d dVar) {
        a("POST", str, "/v0/passport-verification/session", dVar);
    }

    public final void a() {
        a("GET", null, "/v0/vpn/detection", new a());
    }

    public final void b(@NonNull String str, c cVar) {
        a("POST", str, "/v0/passport-verification/verify", cVar);
    }

    public final void a(String str, m mVar) {
        try {
            a("POST", n.a(str, mVar.a()).toString(), "/v0/log/info", null);
        } catch (Exception unused) {
        }
    }

    public final void a(String str, m mVar, Throwable th2) {
        try {
            a("POST", n.a(str, mVar.a(), th2).toString(), "/v0/log/error", null);
        } catch (Exception unused) {
        }
    }

    public final void a(@NonNull String str, @NonNull d dVar) {
        a("POST", str, "/v0/passport-verification/init", dVar);
    }

    public final void a(@NonNull String str, c cVar) {
        a("POST", str, "/v0/passport-verification/status", cVar);
    }

    private void a(String str, String str2, String str3, c cVar) {
        io.adjoe.protection.core.k kVar = new io.adjoe.protection.core.k(str, "https://prod.fraud.adjoe.zone" + str3, str2);
        kVar.a("X-API-KEY", f27502a);
        kVar.a("Date", i.a(new Date()));
        kVar.a();
        kVar.b();
        io.adjoe.protection.core.d.a(kVar, new b(cVar));
    }
}
