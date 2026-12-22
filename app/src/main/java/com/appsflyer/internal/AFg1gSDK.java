package com.appsflyer.internal;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1gSDK {
    public final long AFInAppEventParameterName;
    public final long AFInAppEventType;

    @NonNull
    public final String AFKeystoreWrapper;
    public final AFh1zSDK AFLogger;
    public final Throwable afDebugLog;
    public final String afInfoLog;
    public final int valueOf;
    public final String values;

    public AFg1gSDK(String str, @NonNull String str2, long j10, long j11, int i10, AFh1zSDK aFh1zSDK, String str3, Throwable th2) {
        this.values = str;
        this.AFKeystoreWrapper = str2;
        this.AFInAppEventParameterName = j10;
        this.AFInAppEventType = j11;
        this.valueOf = i10;
        this.AFLogger = aFh1zSDK;
        this.afInfoLog = str3;
        this.afDebugLog = th2;
    }
}
