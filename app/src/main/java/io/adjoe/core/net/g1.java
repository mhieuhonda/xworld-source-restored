package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26111a = 1;

    public g1() {
    }

    public void a(x5 x5Var) {
        v4 v4VarA;
        (this.f26111a == 2 ? ((JoeLogger) e7.f26033a.getValue()).critical("Received a HTTP error") : ((JoeLogger) e7.f26033a.getValue()).warn("Received a HTTP error")).withData(ru.ok.android.sdk.d.PARAM_CODE, Integer.valueOf(x5Var.f26719a)).withTag(c1.f25927n).withError(x5Var).log();
        cf cfVar = (cf) z3.Z.getValue();
        int i10 = x5Var.f26719a;
        if (i10 == -998) {
            throw new d1(806, x5Var.getMessage(), x5Var.getCause());
        }
        if (i10 != 403) {
            if (i10 != 406) {
                throw new d1(x5Var.f26719a, x5Var.getMessage(), x5Var.getCause());
            }
            cfVar.a("m", 1);
            throw new d1("Not available for this user", 406);
        }
        try {
            v4VarA = w4.a(x5Var.f26720b.getBytes());
        } catch (Exception unused) {
            v4VarA = null;
        }
        String str = (v4VarA == null || !v4VarA.f26641a.equals("SDKHash is incorrect")) ? "Invalid api key or disabled SDK" : "Mismatched App ID and SDK hash";
        cfVar.a("w", Boolean.TRUE);
        throw new d1(str, 403);
    }

    public g1(int i10) {
    }

    public void a(String str) {
        ((JoeLogger) e7.f26033a.getValue()).debug("String").withTag(c1.f25927n).withData("response", str).log();
    }

    public void a(JSONArray jSONArray) {
        ((JoeLogger) e7.f26033a.getValue()).debug("JSONArray").withTag(c1.f25927n).withData("response", jSONArray).log();
    }

    public void a(JSONObject jSONObject) {
        ((JoeLogger) e7.f26033a.getValue()).debug("JSONObject").withTag(c1.f25927n).withData("response", jSONObject).log();
    }
}
