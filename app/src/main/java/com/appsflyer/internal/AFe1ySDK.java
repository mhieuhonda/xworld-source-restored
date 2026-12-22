package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public class AFe1ySDK {
    public final long AFInAppEventParameterName;

    public AFe1ySDK(long j10) {
        this.AFInAppEventParameterName = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.AFInAppEventParameterName == ((AFe1ySDK) obj).AFInAppEventParameterName;
    }

    public int hashCode() {
        long j10 = this.AFInAppEventParameterName;
        return (int) (j10 ^ (j10 >>> 32));
    }
}
