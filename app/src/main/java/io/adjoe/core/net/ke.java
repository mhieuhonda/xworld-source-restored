package io.adjoe.core.net;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.tapjoy.TapjoyConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ke implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pe f26280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we f26281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final je f26282c;

    public ke(me provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f26280a = new pe(provider);
        this.f26281b = new we(provider);
        this.f26282c = new je(provider);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, this.f26280a.a());
        jSONObject.put("os", this.f26281b.a());
        jSONObject.put(TapjoyConstants.TJC_APP_PLACEMENT, this.f26282c.a());
        return jSONObject;
    }
}
