package io.adjoe.foundation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26928b;

    public J0(String requestJson, String sessionId) {
        Intrinsics.checkNotNullParameter(requestJson, "requestJson");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f26927a = requestJson;
        this.f26928b = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j02 = (J0) obj;
        return Intrinsics.areEqual(this.f26927a, j02.f26927a) && Intrinsics.areEqual(this.f26928b, j02.f26928b);
    }

    public final int hashCode() {
        return this.f26928b.hashCode() + (this.f26927a.hashCode() * 31);
    }

    public final String toString() {
        return "LoginOffer(requestJson=" + this.f26927a + ", sessionId=" + this.f26928b + ')';
    }
}
