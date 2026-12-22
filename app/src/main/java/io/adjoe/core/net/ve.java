package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ve implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26653a;

    public ve(String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.f26653a = formatted;
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("formatted", this.f26653a);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
