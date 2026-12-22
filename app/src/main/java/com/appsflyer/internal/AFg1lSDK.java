package com.appsflyer.internal;

import com.appsflyer.AFInAppEventType;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1lSDK extends AFg1jSDK {
    public AFg1lSDK() {
        super(AFInAppEventType.PURCHASE, Boolean.TRUE);
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final AFa1oSDK AFInAppEventType(String str) {
        return super.AFInAppEventType(AFa1oSDK.AFInAppEventParameterName(str));
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final AFe1kSDK AFInAppEventType() {
        return AFe1kSDK.PURCHASE_VALIDATE;
    }
}
