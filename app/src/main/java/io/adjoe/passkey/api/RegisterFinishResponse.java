package io.adjoe.passkey.api;

import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/passkey/api/RegisterFinishResponse;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegisterFinishResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27352a;

    public RegisterFinishResponse(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f27352a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RegisterFinishResponse) && Intrinsics.areEqual(this.f27352a, ((RegisterFinishResponse) obj).f27352a);
    }

    public final int hashCode() {
        return this.f27352a.hashCode();
    }

    public final String toString() {
        return "RegisterFinishResponse(message=" + this.f27352a + ')';
    }
}
