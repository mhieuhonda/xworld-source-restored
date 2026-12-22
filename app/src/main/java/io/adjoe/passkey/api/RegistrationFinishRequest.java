package io.adjoe.passkey.api;

import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Lio/adjoe/passkey/api/RegistrationFinishRequest;", "", "", "rewardsConnectId", "sessionId", "Lio/adjoe/utils/joshi/RawJson;", "registrationResponseJson", "userId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "copy-1BeJD1M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationFinishRequest;", "copy", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationFinishRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27358d;

    public RegistrationFinishRequest(@Json(name = "RewardsConnectUUID") String rewardsConnectId, @Json(name = "SessionUUID") String sessionId, @Json(name = "WebauthnRequest") String registrationResponseJson, @Json(name = "UserUUID") String str, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter(rewardsConnectId, "rewardsConnectId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(registrationResponseJson, "registrationResponseJson");
        this.f27355a = rewardsConnectId;
        this.f27356b = sessionId;
        this.f27357c = registrationResponseJson;
        this.f27358d = str;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-1BeJD1M, reason: not valid java name */
    public final RegistrationFinishRequest m4886copy1BeJD1M(@Json(name = "RewardsConnectUUID") @NotNull String rewardsConnectId, @Json(name = "SessionUUID") @NotNull String sessionId, @Json(name = "WebauthnRequest") @NotNull String registrationResponseJson, @Json(name = "UserUUID") String userId) {
        Intrinsics.checkNotNullParameter(rewardsConnectId, "rewardsConnectId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(registrationResponseJson, "registrationResponseJson");
        return new RegistrationFinishRequest(rewardsConnectId, sessionId, registrationResponseJson, userId, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationFinishRequest)) {
            return false;
        }
        RegistrationFinishRequest registrationFinishRequest = (RegistrationFinishRequest) obj;
        return Intrinsics.areEqual(this.f27355a, registrationFinishRequest.f27355a) && Intrinsics.areEqual(this.f27356b, registrationFinishRequest.f27356b) && RawJson.m4902equalsimpl0(this.f27357c, registrationFinishRequest.f27357c) && Intrinsics.areEqual(this.f27358d, registrationFinishRequest.f27358d);
    }

    public final int hashCode() {
        int iM4903hashCodeimpl = (RawJson.m4903hashCodeimpl(this.f27357c) + AbstractC1104a0.a(this.f27356b, this.f27355a.hashCode() * 31, 31)) * 31;
        String str = this.f27358d;
        return iM4903hashCodeimpl + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RegistrationFinishRequest(rewardsConnectId=" + this.f27355a + ", sessionId=" + this.f27356b + ", registrationResponseJson=" + ((Object) RawJson.m4904toStringimpl(this.f27357c)) + ", userId=" + this.f27358d + ')';
    }
}
