package io.adjoe.core.net;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class z6 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26837b;

    public z6(JSONObject jSONObject) throws JSONException {
        this.f26836a = jSONObject.getString("AppID");
        jSONObject.getString("Title");
        this.f26837b = jSONObject.getString("Message");
    }
}
