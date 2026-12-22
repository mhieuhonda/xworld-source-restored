package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFg1jSDK extends AFg1pSDK {
    public AFg1jSDK() {
        this(null, null);
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final boolean afErrorLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final boolean afInfoLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final boolean afRDLog() {
        return false;
    }

    public AFg1jSDK(String str, Boolean bool) {
        super(str, null, Boolean.FALSE, null, bool);
    }
}
