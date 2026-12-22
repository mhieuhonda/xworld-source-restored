package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1kSDK extends AFa1oSDK {
    @Override // com.appsflyer.internal.AFa1oSDK
    public final AFe1kSDK AFInAppEventType() {
        return this.afInfoLog == 1 ? AFe1kSDK.CONVERSION : AFe1kSDK.LAUNCH;
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final boolean afDebugLog() {
        return true;
    }
}
