package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.vk.silentauth.SilentAuthInfo;
import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1hSDK {
    public final AFg1dSDK AFInAppEventParameterName;
    public final AFg1eSDK valueOf;

    public AFg1hSDK(@NonNull JSONObject jSONObject) {
        AFg1eSDK aFg1eSDK;
        AFg1dSDK aFg1dSDK = null;
        if (jSONObject.has("exc_mngr")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.getJSONArray("exc_mngr").optJSONObject(0).optJSONObject("data");
                Objects.requireNonNull(jSONObjectOptJSONObject);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("v1");
                aFg1eSDK = new AFg1eSDK(jSONObjectOptJSONObject2.getString("sdk_ver"), jSONObjectOptJSONObject2.optInt("min", -1), jSONObjectOptJSONObject2.optInt("expire", -1), jSONObjectOptJSONObject2.optLong(SilentAuthInfo.KEY_TTL, -1L));
            } catch (NullPointerException | JSONException unused) {
                aFg1eSDK = null;
            }
        } else {
            aFg1eSDK = null;
        }
        if (jSONObject.has("meta_data")) {
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.getJSONArray("meta_data").optJSONObject(0).optJSONObject("data");
                Objects.requireNonNull(jSONObjectOptJSONObject3);
                aFg1dSDK = new AFg1dSDK(jSONObjectOptJSONObject3.optJSONObject("v1").optDouble("send_rate", 1.0d));
            } catch (NullPointerException | JSONException unused2) {
            }
        }
        this.valueOf = aFg1eSDK;
        this.AFInAppEventParameterName = aFg1dSDK;
    }

    public final boolean equals(Object obj) {
        AFg1dSDK aFg1dSDK;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFg1hSDK.class == obj.getClass()) {
            AFg1hSDK aFg1hSDK = (AFg1hSDK) obj;
            AFg1eSDK aFg1eSDK = this.valueOf;
            if (aFg1eSDK != null && aFg1eSDK.equals(aFg1hSDK.valueOf) && (aFg1dSDK = this.AFInAppEventParameterName) != null && aFg1dSDK.equals(aFg1hSDK.AFInAppEventParameterName)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        AFg1eSDK aFg1eSDK = this.valueOf;
        if (aFg1eSDK != null) {
            return aFg1eSDK.hashCode();
        }
        return 0;
    }
}
