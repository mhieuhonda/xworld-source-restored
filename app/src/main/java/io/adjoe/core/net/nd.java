package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class nd extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f26369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26370c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(ed edVar, String str) {
        super(0);
        this.f26369b = edVar;
        this.f26370c = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        super.a(jSONObject);
        try {
            this.f26369b.a(new md(jSONObject));
        } catch (Exception e10) {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            u4 u4Var = new u4("s2s_tracking");
            u4Var.f26604e = "bad Response";
            String value = this.f26370c;
            Intrinsics.checkNotNullParameter("creativeSetUUID", "name");
            Intrinsics.checkNotNullParameter(value, "value");
            u4Var.f26601b.put("creativeSetUUID", value);
            String value2 = jSONObject.toString();
            Intrinsics.checkNotNullParameter("response", "name");
            Intrinsics.checkNotNullParameter(value2, "value");
            u4Var.f26601b.put("response", value2);
            u4Var.a();
            this.f26369b.onError(e10);
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        v4 v4VarA = null;
        try {
            super.a(x5Var);
            throw null;
        } catch (d1 e10) {
            if (e10.f25976a == 400) {
                try {
                    v4VarA = w4.a(x5Var.f26720b.getBytes());
                } catch (Exception unused) {
                }
                if (v4VarA != null && v4VarA.f26641a.equals("invalid campaign click request")) {
                    this.f26369b.onError(new d1(e10.f25976a, "invalid campaign click request", x5Var.getCause()));
                    return;
                }
            }
            this.f26369b.onError(e10);
        } catch (Exception e11) {
            this.f26369b.onError(e11);
        }
    }
}
