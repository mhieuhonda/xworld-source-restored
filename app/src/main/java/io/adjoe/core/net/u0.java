package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lg f26595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f26596c;

    public u0(v0 v0Var, lg lgVar) {
        this.f26596c = v0Var;
        this.f26595b = lgVar;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("TrackingLink", null);
        if (strOptString != null) {
            xf.a(strOptString, this.f26596c.f26636d, this.f26595b.f26310a, null, null, null, pf.AUTO, false, null);
        }
    }
}
