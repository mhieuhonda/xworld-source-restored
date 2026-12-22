package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1aSDK {
    public final Map<String, Object> values = new HashMap();
    public Map<String, Object> AFInAppEventParameterName = new HashMap();

    public final void valueOf(Map<String, Object> map) {
        if (!this.values.isEmpty()) {
            map.put("partner_data", this.values);
        }
        if (this.AFInAppEventParameterName.isEmpty()) {
            return;
        }
        AFb1tSDK.values(map).put("partner_data", this.AFInAppEventParameterName);
        this.AFInAppEventParameterName = new HashMap();
    }
}
