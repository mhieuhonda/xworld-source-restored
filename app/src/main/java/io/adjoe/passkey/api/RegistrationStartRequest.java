package io.adjoe.passkey.api;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartRequest;", "", "", "userId", "externalUserId", "rewardsConnectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationStartRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationStartRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27365c;

    public RegistrationStartRequest(@Json(name = "UserUUID") String str, @Json(name = "ExternalUserID") String str2, @Json(name = "RewardsConnectUUID") String str3) {
        this.f27363a = str;
        this.f27364b = str2;
        this.f27365c = str3;
    }

    @NotNull
    public final RegistrationStartRequest copy(@Json(name = "UserUUID") String userId, @Json(name = "ExternalUserID") String externalUserId, @Json(name = "RewardsConnectUUID") String rewardsConnectId) {
        return new RegistrationStartRequest(userId, externalUserId, rewardsConnectId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationStartRequest)) {
            return false;
        }
        RegistrationStartRequest registrationStartRequest = (RegistrationStartRequest) obj;
        return Intrinsics.areEqual(this.f27363a, registrationStartRequest.f27363a) && Intrinsics.areEqual(this.f27364b, registrationStartRequest.f27364b) && Intrinsics.areEqual(this.f27365c, registrationStartRequest.f27365c);
    }

    public final int hashCode() {
        String str = this.f27363a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27364b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27365c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "RegistrationStartRequest(userId=" + this.f27363a + ", externalUserId=" + this.f27364b + ", rewardsConnectId=" + this.f27365c + ')';
    }

    public /* synthetic */ RegistrationStartRequest(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3);
    }
}
