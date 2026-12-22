package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class p1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26401c;

    public p1(JSONObject jSONObject) {
        this.f26399a = jSONObject.getString("BundleURL");
        this.f26400b = jSONObject.getInt("BundleVersion");
        this.f26401c = jSONObject.getString("BundleCheckSum");
    }
}
