package io.adjoe.foundation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26970d;

    public U0(String requestJson, String rewardsConnectId, String sdkAppName, String sessionId) {
        Intrinsics.checkNotNullParameter(requestJson, "requestJson");
        Intrinsics.checkNotNullParameter(rewardsConnectId, "rewardsConnectId");
        Intrinsics.checkNotNullParameter(sdkAppName, "sdkAppName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f26967a = requestJson;
        this.f26968b = rewardsConnectId;
        this.f26969c = sdkAppName;
        this.f26970d = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u02 = (U0) obj;
        return Intrinsics.areEqual(this.f26967a, u02.f26967a) && Intrinsics.areEqual(this.f26968b, u02.f26968b) && Intrinsics.areEqual(this.f26969c, u02.f26969c) && Intrinsics.areEqual(this.f26970d, u02.f26970d);
    }

    public final int hashCode() {
        return this.f26970d.hashCode() + AbstractC1104a0.a(this.f26969c, AbstractC1104a0.a(this.f26968b, this.f26967a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Registration(requestJson=" + this.f26967a + ", rewardsConnectId=" + this.f26968b + ", sdkAppName=" + this.f26969c + ", sessionId=" + this.f26970d + ')';
    }
}
