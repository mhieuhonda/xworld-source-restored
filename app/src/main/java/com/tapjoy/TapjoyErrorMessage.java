package com.tapjoy;

import com.tapjoy.internal.w1;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyErrorMessage {
    public static final String ASSET_ERROR = "asset error";
    public static final String NETWORK_ERROR = "network error";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ErrorType f22281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22282b;

    public enum ErrorType {
        INTERNAL_ERROR,
        SDK_ERROR,
        SERVER_ERROR,
        INTEGRATION_ERROR,
        NETWORK_ERROR
    }

    public TapjoyErrorMessage(ErrorType errorType, String str) {
        this.f22281a = errorType;
        this.f22282b = str;
    }

    public ErrorType getType() {
        return this.f22281a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sbA = w1.a("Type=");
        sbA.append(this.f22281a.toString());
        sb2.append(sbA.toString());
        sb2.append(";Message=" + this.f22282b);
        return sb2.toString();
    }
}
