package io.adjoe.passkey.api;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Lio/adjoe/passkey/api/LoginFinishRequest;", "", "", "sessionId", "advertiserUserId", "Lio/adjoe/utils/joshi/RawJson;", "loginResponseJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "copy-lll19KU", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginFinishRequest;", "copy", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginFinishRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27333c;

    public LoginFinishRequest(@Json(name = "SessionUUID") String sessionId, @Json(name = "AdvertiserUserUUID") String str, @Json(name = "WebauthnRequest") String loginResponseJson, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(loginResponseJson, "loginResponseJson");
        this.f27331a = sessionId;
        this.f27332b = str;
        this.f27333c = loginResponseJson;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-lll19KU, reason: not valid java name */
    public final LoginFinishRequest m4885copylll19KU(@Json(name = "SessionUUID") @NotNull String sessionId, @Json(name = "AdvertiserUserUUID") String advertiserUserId, @Json(name = "WebauthnRequest") @NotNull String loginResponseJson) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(loginResponseJson, "loginResponseJson");
        return new LoginFinishRequest(sessionId, advertiserUserId, loginResponseJson, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginFinishRequest)) {
            return false;
        }
        LoginFinishRequest loginFinishRequest = (LoginFinishRequest) obj;
        return Intrinsics.areEqual(this.f27331a, loginFinishRequest.f27331a) && Intrinsics.areEqual(this.f27332b, loginFinishRequest.f27332b) && RawJson.m4902equalsimpl0(this.f27333c, loginFinishRequest.f27333c);
    }

    public final int hashCode() {
        int iHashCode = this.f27331a.hashCode() * 31;
        String str = this.f27332b;
        return RawJson.m4903hashCodeimpl(this.f27333c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LoginFinishRequest(sessionId=" + this.f27331a + ", advertiserUserId=" + this.f27332b + ", loginResponseJson=" + ((Object) RawJson.m4904toStringimpl(this.f27333c)) + ')';
    }
}
