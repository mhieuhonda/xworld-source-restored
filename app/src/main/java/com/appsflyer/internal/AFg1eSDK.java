package com.appsflyer.internal;

import com.vk.silentauth.SilentAuthInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1eSDK {
    public final int AFInAppEventParameterName;
    public final int AFInAppEventType;
    public final long valueOf;
    public final String values;

    public AFg1eSDK(String str, int i10, int i11, long j10) {
        this.values = str;
        this.AFInAppEventType = i10;
        this.AFInAppEventParameterName = i11;
        this.valueOf = j10;
    }

    public final String AFInAppEventType() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_ver", this.values);
            jSONObject.put("min", this.AFInAppEventType);
            jSONObject.put("expire", this.AFInAppEventParameterName);
            jSONObject.put(SilentAuthInfo.KEY_TTL, this.valueOf);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFg1eSDK.class == obj.getClass()) {
            AFg1eSDK aFg1eSDK = (AFg1eSDK) obj;
            if (this.AFInAppEventType == aFg1eSDK.AFInAppEventType && this.AFInAppEventParameterName == aFg1eSDK.AFInAppEventParameterName && this.valueOf == aFg1eSDK.valueOf && (str = this.values) != null && str.equals(aFg1eSDK.values)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.values;
        return ((((((str != null ? str.hashCode() : 0) * 31) + this.AFInAppEventType) * 31) + this.AFInAppEventParameterName) * 31) + ((int) this.valueOf);
    }
}
