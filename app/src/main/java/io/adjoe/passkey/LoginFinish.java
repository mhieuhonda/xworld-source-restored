package io.adjoe.passkey;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/adjoe/passkey/LoginFinish;", "", "message", "", "rewardsConnectId", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getRewardsConnectId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginFinish {
    private final String message;
    private final String rewardsConnectId;

    public LoginFinish(String str, String str2) {
        this.message = str;
        this.rewardsConnectId = str2;
    }

    public static /* synthetic */ LoginFinish copy$default(LoginFinish loginFinish, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginFinish.message;
        }
        if ((i10 & 2) != 0) {
            str2 = loginFinish.rewardsConnectId;
        }
        return loginFinish.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRewardsConnectId() {
        return this.rewardsConnectId;
    }

    @NotNull
    public final LoginFinish copy(String message, String rewardsConnectId) {
        return new LoginFinish(message, rewardsConnectId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginFinish)) {
            return false;
        }
        LoginFinish loginFinish = (LoginFinish) other;
        return Intrinsics.areEqual(this.message, loginFinish.message) && Intrinsics.areEqual(this.rewardsConnectId, loginFinish.rewardsConnectId);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRewardsConnectId() {
        return this.rewardsConnectId;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rewardsConnectId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoginFinish(message=" + this.message + ", rewardsConnectId=" + this.rewardsConnectId + ')';
    }
}
