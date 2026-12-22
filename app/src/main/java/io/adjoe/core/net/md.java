package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f26334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26335d;

    public md(JSONObject jSONObject) {
        this.f26332a = jSONObject.getString("ClickUUID");
        this.f26333b = jSONObject.getString("MarketLink");
        this.f26334c = Boolean.valueOf(jSONObject.optBoolean("OpenInBrowser", false));
        this.f26335d = jSONObject.optString("InlineInstallURL", null);
    }
}
