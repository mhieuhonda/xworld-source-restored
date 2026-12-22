package com.reown.android.internal.common.model.params;

import com.reown.android.internal.common.model.type.ClientParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/model/params/ChatNotifyResponseAuthParams;", "", "ResponseAuth", "Auth", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ChatNotifyResponseAuthParams {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/ChatNotifyResponseAuthParams$Auth;", "Lcom/reown/android/internal/common/model/type/ClientParams;", "auth", "", "<init>", "(Ljava/lang/String;)V", "getAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Auth implements ClientParams {

        @NotNull
        private final String auth;

        public Auth(@Json(name = "auth") @NotNull String auth) {
            Intrinsics.checkNotNullParameter(auth, "auth");
            this.auth = auth;
        }

        public static /* synthetic */ Auth copy$default(Auth auth, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = auth.auth;
            }
            return auth.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAuth() {
            return this.auth;
        }

        @NotNull
        public final Auth copy(@Json(name = "auth") @NotNull String auth) {
            Intrinsics.checkNotNullParameter(auth, "auth");
            return new Auth(auth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Auth) && Intrinsics.areEqual(this.auth, ((Auth) other).auth);
        }

        @NotNull
        public final String getAuth() {
            return this.auth;
        }

        public int hashCode() {
            return this.auth.hashCode();
        }

        @NotNull
        public String toString() {
            return "Auth(auth=" + this.auth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/ChatNotifyResponseAuthParams$ResponseAuth;", "Lcom/reown/android/internal/common/model/type/ClientParams;", "responseAuth", "", "<init>", "(Ljava/lang/String;)V", "getResponseAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResponseAuth implements ClientParams {

        @NotNull
        private final String responseAuth;

        public ResponseAuth(@Json(name = "responseAuth") @NotNull String responseAuth) {
            Intrinsics.checkNotNullParameter(responseAuth, "responseAuth");
            this.responseAuth = responseAuth;
        }

        public static /* synthetic */ ResponseAuth copy$default(ResponseAuth responseAuth, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = responseAuth.responseAuth;
            }
            return responseAuth.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResponseAuth() {
            return this.responseAuth;
        }

        @NotNull
        public final ResponseAuth copy(@Json(name = "responseAuth") @NotNull String responseAuth) {
            Intrinsics.checkNotNullParameter(responseAuth, "responseAuth");
            return new ResponseAuth(responseAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResponseAuth) && Intrinsics.areEqual(this.responseAuth, ((ResponseAuth) other).responseAuth);
        }

        @NotNull
        public final String getResponseAuth() {
            return this.responseAuth;
        }

        public int hashCode() {
            return this.responseAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResponseAuth(responseAuth=" + this.responseAuth + ")";
        }
    }
}
