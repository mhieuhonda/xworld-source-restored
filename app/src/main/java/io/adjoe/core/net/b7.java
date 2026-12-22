package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b7 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25884c;

    public b7(JSONObject jSONObject) {
        this.f25882a = jSONObject.getString("AppID");
        this.f25883b = jSONObject.getInt("Coins");
        this.f25884c = jSONObject.optString("AppName", "");
    }
}
