package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class xe implements m6 {
    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", "adjoe.java.android").put("version", "1.0.0");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
