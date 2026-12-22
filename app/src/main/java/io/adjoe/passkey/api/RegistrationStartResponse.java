package io.adjoe.passkey.api;

import androidx.compose.animation.f;
import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartResponse;", "", "", "isAlreadyRegistered", "Lio/adjoe/passkey/api/RequestOptions;", "options", "", "rewardsConnectId", "sdkAppName", "sessionId", "<init>", "(ZLio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(ZLio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationStartResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationStartResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestOptions f27370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27373e;

    public RegistrationStartResponse(@Json(name = "IsAlreadyRegistered") boolean z10, @Json(name = "Options") @NotNull RequestOptions options, @Json(name = "RewardsConnectUUID") @NotNull String rewardsConnectId, @Json(name = "SdkAppName") @NotNull String sdkAppName, @Json(name = "SessionUUID") @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(rewardsConnectId, "rewardsConnectId");
        Intrinsics.checkNotNullParameter(sdkAppName, "sdkAppName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f27369a = z10;
        this.f27370b = options;
        this.f27371c = rewardsConnectId;
        this.f27372d = sdkAppName;
        this.f27373e = sessionId;
    }

    @NotNull
    public final RegistrationStartResponse copy(@Json(name = "IsAlreadyRegistered") boolean isAlreadyRegistered, @Json(name = "Options") @NotNull RequestOptions options, @Json(name = "RewardsConnectUUID") @NotNull String rewardsConnectId, @Json(name = "SdkAppName") @NotNull String sdkAppName, @Json(name = "SessionUUID") @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(rewardsConnectId, "rewardsConnectId");
        Intrinsics.checkNotNullParameter(sdkAppName, "sdkAppName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new RegistrationStartResponse(isAlreadyRegistered, options, rewardsConnectId, sdkAppName, sessionId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationStartResponse)) {
            return false;
        }
        RegistrationStartResponse registrationStartResponse = (RegistrationStartResponse) obj;
        return this.f27369a == registrationStartResponse.f27369a && Intrinsics.areEqual(this.f27370b, registrationStartResponse.f27370b) && Intrinsics.areEqual(this.f27371c, registrationStartResponse.f27371c) && Intrinsics.areEqual(this.f27372d, registrationStartResponse.f27372d) && Intrinsics.areEqual(this.f27373e, registrationStartResponse.f27373e);
    }

    public final int hashCode() {
        return this.f27373e.hashCode() + AbstractC1104a0.a(this.f27372d, AbstractC1104a0.a(this.f27371c, (RawJson.m4903hashCodeimpl(this.f27370b.f27378a) + (f.a(this.f27369a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "RegistrationStartResponse(isAlreadyRegistered=" + this.f27369a + ", options=" + this.f27370b + ", rewardsConnectId=" + this.f27371c + ", sdkAppName=" + this.f27372d + ", sessionId=" + this.f27373e + ')';
    }
}
