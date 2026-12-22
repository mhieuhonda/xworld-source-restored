package io.adjoe.passkey.api;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/passkey/api/LoginStartRequest;", "", "", "userId", "advertiserUserId", "externalUserId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginStartRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginStartRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27344c;

    public LoginStartRequest(@Json(name = "UserUUID") String str, @Json(name = "AdvertiserUserUUID") String str2, @Json(name = "ExternalUserID") String str3) {
        this.f27342a = str;
        this.f27343b = str2;
        this.f27344c = str3;
    }

    @NotNull
    public final LoginStartRequest copy(@Json(name = "UserUUID") String userId, @Json(name = "AdvertiserUserUUID") String advertiserUserId, @Json(name = "ExternalUserID") String externalUserId) {
        return new LoginStartRequest(userId, advertiserUserId, externalUserId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginStartRequest)) {
            return false;
        }
        LoginStartRequest loginStartRequest = (LoginStartRequest) obj;
        return Intrinsics.areEqual(this.f27342a, loginStartRequest.f27342a) && Intrinsics.areEqual(this.f27343b, loginStartRequest.f27343b) && Intrinsics.areEqual(this.f27344c, loginStartRequest.f27344c);
    }

    public final int hashCode() {
        String str = this.f27342a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27343b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27344c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "LoginStartRequest(userId=" + this.f27342a + ", advertiserUserId=" + this.f27343b + ", externalUserId=" + this.f27344c + ')';
    }
}
