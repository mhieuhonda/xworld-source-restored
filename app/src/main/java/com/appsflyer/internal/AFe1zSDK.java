package com.appsflyer.internal;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AFe1zSDK {
    public boolean AFInAppEventParameterName;

    @NonNull
    final Map<String, String> AFInAppEventType;

    @NonNull
    public final String AFKeystoreWrapper;
    private boolean AFLogger;
    private final boolean afDebugLog;
    public int afErrorLog;
    private final byte[] afInfoLog;
    private final boolean afRDLog;

    @NonNull
    final String valueOf;
    public boolean values;

    public AFe1zSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10) {
        this(str, bArr, str2, map, z10, true);
    }

    public final boolean AFInAppEventParameterName() {
        return this.AFLogger;
    }

    public final boolean AFInAppEventType() {
        return this.values;
    }

    public final byte[] AFKeystoreWrapper() {
        return this.afInfoLog;
    }

    public final boolean afInfoLog() {
        return this.AFInAppEventParameterName;
    }

    public final boolean valueOf() {
        return this.afDebugLog;
    }

    public final boolean values() {
        return this.afRDLog;
    }

    public AFe1zSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10, boolean z11) {
        this.AFLogger = true;
        this.values = false;
        this.AFInAppEventParameterName = true;
        this.afErrorLog = -1;
        this.AFKeystoreWrapper = str;
        this.afInfoLog = bArr;
        this.valueOf = str2;
        this.AFInAppEventType = map;
        this.afDebugLog = z10;
        this.afRDLog = z11;
    }

    public AFe1zSDK(@NonNull String str, @NonNull String str2) {
        this(str, null, str2, new HashMap(), false);
    }
}
