package io.adjoe.core.net;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class we implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f26681d;

    public we(le provider) {
        String property;
        Intrinsics.checkNotNullParameter(provider, "provider");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.f26678a = RELEASE;
        String ID = Build.ID;
        Intrinsics.checkNotNullExpressionValue(ID, "ID");
        this.f26679b = ID;
        try {
            property = System.getProperty("os.version");
        } catch (Exception unused) {
            property = null;
        }
        this.f26680c = property;
        this.f26681d = Boolean.valueOf(((me) provider).f26341f);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "Android");
        String str = this.f26678a;
        if (str != null && str.length() != 0) {
            jSONObject.put("version", this.f26678a);
        }
        String str2 = this.f26679b;
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(r7.e.DEFAULT_BUILD_METHOD, this.f26679b);
        }
        String str3 = this.f26680c;
        if (str3 != null && str3.length() != 0) {
            jSONObject.put("kernel_version", this.f26680c);
        }
        Boolean bool = this.f26681d;
        if (bool != null) {
            jSONObject.put("rooted", bool.booleanValue());
        }
        return jSONObject;
    }
}
