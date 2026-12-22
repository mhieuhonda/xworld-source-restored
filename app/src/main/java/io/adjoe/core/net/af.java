package io.adjoe.core.net;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class af implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f25864c;

    public af(me provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        cf cfVar = provider.f26336a;
        cfVar.getClass();
        Intrinsics.checkNotNullParameter("f", v8.a.DID_METHOD_KEY);
        Intrinsics.checkNotNullParameter("unknown", "defaultValue");
        this.f25862a = cfVar.f25970a.get("f", "unknown");
        cf cfVar2 = provider.f26336a;
        cfVar2.getClass();
        Intrinsics.checkNotNullParameter("c", v8.a.DID_METHOD_KEY);
        Intrinsics.checkNotNullParameter("unknown", "defaultValue");
        this.f25863b = cfVar2.f25970a.get("c", "unknown");
        this.f25864c = new HashMap();
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", this.f25862a).put("username", this.f25863b);
        for (Map.Entry entry : this.f25864c.entrySet()) {
            jSONObjectPut.put((String) entry.getKey(), (String) entry.getValue());
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }
}
