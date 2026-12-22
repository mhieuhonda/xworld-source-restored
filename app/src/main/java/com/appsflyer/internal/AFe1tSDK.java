package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFe1tSDK {

    @NotNull
    final String AFInAppEventType;

    @NotNull
    final String valueOf;

    public AFe1tSDK(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.valueOf = str;
        this.AFInAppEventType = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFe1tSDK)) {
            return false;
        }
        AFe1tSDK aFe1tSDK = (AFe1tSDK) obj;
        return Intrinsics.areEqual(this.valueOf, aFe1tSDK.valueOf) && Intrinsics.areEqual(this.AFInAppEventType, aFe1tSDK.AFInAppEventType);
    }

    public final int hashCode() {
        return (this.valueOf.hashCode() * 31) + this.AFInAppEventType.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HostConfig(prefix=");
        sb2.append(this.valueOf);
        sb2.append(", host=");
        sb2.append(this.AFInAppEventType);
        sb2.append(')');
        return sb2.toString();
    }
}
