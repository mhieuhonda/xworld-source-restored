package io.adjoe.passkey.api;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/passkey/api/LoginFinishResponse;", "", "", "message", "rewardsConnectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginFinishResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginFinishResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27339b;

    public LoginFinishResponse(String str, @Json(name = "RewardsConnectUUID") String str2) {
        this.f27338a = str;
        this.f27339b = str2;
    }

    @NotNull
    public final LoginFinishResponse copy(String message, @Json(name = "RewardsConnectUUID") String rewardsConnectId) {
        return new LoginFinishResponse(message, rewardsConnectId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginFinishResponse)) {
            return false;
        }
        LoginFinishResponse loginFinishResponse = (LoginFinishResponse) obj;
        return Intrinsics.areEqual(this.f27338a, loginFinishResponse.f27338a) && Intrinsics.areEqual(this.f27339b, loginFinishResponse.f27339b);
    }

    public final int hashCode() {
        String str = this.f27338a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27339b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "LoginFinishResponse(message=" + this.f27338a + ", rewardsConnectId=" + this.f27339b + ')';
    }
}
