package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1rSDK extends AFa1oSDK {
    public final AFe1kSDK afWarnLog;

    @Deprecated
    public AFg1rSDK() {
        this.afWarnLog = null;
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final AFe1kSDK AFInAppEventType() {
        AFe1kSDK aFe1kSDK = this.afWarnLog;
        return aFe1kSDK != null ? aFe1kSDK : AFe1kSDK.CACHED_EVENT;
    }

    public AFg1rSDK(String str, byte[] bArr, String str2, AFe1kSDK aFe1kSDK) {
        super(null, str, Boolean.FALSE);
        this.values = str2;
        valueOf(bArr);
        this.afWarnLog = aFe1kSDK;
    }
}
