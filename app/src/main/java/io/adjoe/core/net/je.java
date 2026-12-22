package io.adjoe.core.net;

import android.content.pm.PackageInfo;
import com.facebook.internal.NativeProtocol;
import com.tapjoy.TapjoyConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class je implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26258f;

    public je(le provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        me meVar = (me) provider;
        this.f26253a = meVar.f26342g;
        this.f26254b = "production" + Cif.a();
        this.f26255c = meVar.f26343h;
        this.f26256d = meVar.f26344i.toString();
        PackageInfo packageInfo = meVar.f26345j;
        this.f26257e = packageInfo != null ? packageInfo.versionName : null;
        this.f26258f = "production";
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f26253a;
        if (str != null) {
            jSONObject.put("device_app_hash", str);
        }
        String str2 = this.f26254b;
        if (str2 != null) {
            jSONObject.put("build_type", str2);
        }
        String str3 = this.f26255c;
        if (str3 != null) {
            jSONObject.put("app_identifier", str3);
        }
        String str4 = this.f26256d;
        if (str4 != null) {
            jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, str4);
        }
        String str5 = this.f26257e;
        if (str5 != null) {
            jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, str5);
        }
        String str6 = this.f26258f;
        if (str6 != null) {
            jSONObject.put("app_build", str6);
        }
        return jSONObject;
    }
}
