package io.adjoe.passkey.api;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/passkey/api/LoginStartResponse;", "", "Lio/adjoe/passkey/api/RequestOptions;", "options", "", "sessionId", "<init>", "(Lio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;)V", "copy", "(Lio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginStartResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginStartResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestOptions f27347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27348b;

    public LoginStartResponse(@Json(name = "Options") @NotNull RequestOptions options, @Json(name = "SessionUUID") @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f27347a = options;
        this.f27348b = sessionId;
    }

    @NotNull
    public final LoginStartResponse copy(@Json(name = "Options") @NotNull RequestOptions options, @Json(name = "SessionUUID") @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new LoginStartResponse(options, sessionId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginStartResponse)) {
            return false;
        }
        LoginStartResponse loginStartResponse = (LoginStartResponse) obj;
        return Intrinsics.areEqual(this.f27347a, loginStartResponse.f27347a) && Intrinsics.areEqual(this.f27348b, loginStartResponse.f27348b);
    }

    public final int hashCode() {
        return this.f27348b.hashCode() + (RawJson.m4903hashCodeimpl(this.f27347a.f27378a) * 31);
    }

    public final String toString() {
        return "LoginStartResponse(options=" + this.f27347a + ", sessionId=" + this.f27348b + ')';
    }
}
