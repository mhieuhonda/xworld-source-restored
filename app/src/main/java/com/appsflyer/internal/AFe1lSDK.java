package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH×\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\fX\u0007¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\r\u001a\u00020\tX\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010"}, d2 = {"Lcom/appsflyer/internal/AFe1lSDK;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/appsflyer/internal/AFe1mSDK;", "valueOf", "Lcom/appsflyer/internal/AFe1mSDK;", "AFInAppEventParameterName", "Ljava/lang/String;", "AFKeystoreWrapper", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/AFe1mSDK;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class AFe1lSDK {

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    @NotNull
    public final String valueOf;
    public final String AFKeystoreWrapper;

    /* JADX INFO: renamed from: valueOf, reason: from kotlin metadata */
    @NotNull
    public final AFe1mSDK AFInAppEventParameterName;

    public AFe1lSDK(@NotNull String str, String str2, @NotNull AFe1mSDK aFe1mSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFe1mSDK, "");
        this.valueOf = str;
        this.AFKeystoreWrapper = str2;
        this.AFInAppEventParameterName = aFe1mSDK;
    }

    public final boolean equals(Object p02) {
        if (this == p02) {
            return true;
        }
        if (!(p02 instanceof AFe1lSDK)) {
            return false;
        }
        AFe1lSDK aFe1lSDK = (AFe1lSDK) p02;
        return Intrinsics.areEqual(this.valueOf, aFe1lSDK.valueOf) && Intrinsics.areEqual(this.AFKeystoreWrapper, aFe1lSDK.AFKeystoreWrapper) && this.AFInAppEventParameterName == aFe1lSDK.AFInAppEventParameterName;
    }

    public final int hashCode() {
        int iHashCode = this.valueOf.hashCode() * 31;
        String str = this.AFKeystoreWrapper;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.AFInAppEventParameterName.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AFe1lSDK(valueOf=");
        sb2.append(this.valueOf);
        sb2.append(", AFKeystoreWrapper=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", AFInAppEventParameterName=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(')');
        return sb2.toString();
    }
}
