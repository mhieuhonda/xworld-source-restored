package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class lg extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26312c;

    public lg(JSONObject jSONObject) {
        this.f26310a = jSONObject.getString("AppID");
        this.f26311b = jSONObject.getString("ClickURL");
        this.f26312c = jSONObject.getString("CreativeSetUUID");
    }
}
