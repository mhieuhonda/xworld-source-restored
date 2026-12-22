package com.reown.android.push.network.model;

import com.reown.android.internal.common.di.CoreNetworkModuleKt;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/reown/android/push/network/model/PushBody;", "", CoreNetworkModuleKt.KEY_CLIENT_ID, "", SilentAuthInfo.KEY_TOKEN, "type", "enableEncrypted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getClientId", "()Ljava/lang/String;", "getToken", "getType", "getEnableEncrypted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/push/network/model/PushBody;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PushBody {

    @NotNull
    private final String clientId;
    private final Boolean enableEncrypted;

    @NotNull
    private final String token;

    @NotNull
    private final String type;

    public PushBody(@Json(name = "client_id") @NotNull String clientId, @Json(name = SilentAuthInfo.KEY_TOKEN) @NotNull String token, @Json(name = "type") @NotNull String type, @Json(name = "always_raw") Boolean bool) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(type, "type");
        this.clientId = clientId;
        this.token = token;
        this.type = type;
        this.enableEncrypted = bool;
    }

    public static /* synthetic */ PushBody copy$default(PushBody pushBody, String str, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pushBody.clientId;
        }
        if ((i10 & 2) != 0) {
            str2 = pushBody.token;
        }
        if ((i10 & 4) != 0) {
            str3 = pushBody.type;
        }
        if ((i10 & 8) != 0) {
            bool = pushBody.enableEncrypted;
        }
        return pushBody.copy(str, str2, str3, bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getEnableEncrypted() {
        return this.enableEncrypted;
    }

    @NotNull
    public final PushBody copy(@Json(name = "client_id") @NotNull String clientId, @Json(name = SilentAuthInfo.KEY_TOKEN) @NotNull String token, @Json(name = "type") @NotNull String type, @Json(name = "always_raw") Boolean enableEncrypted) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PushBody(clientId, token, type, enableEncrypted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushBody)) {
            return false;
        }
        PushBody pushBody = (PushBody) other;
        return Intrinsics.areEqual(this.clientId, pushBody.clientId) && Intrinsics.areEqual(this.token, pushBody.token) && Intrinsics.areEqual(this.type, pushBody.type) && Intrinsics.areEqual(this.enableEncrypted, pushBody.enableEncrypted);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    public final Boolean getEnableEncrypted() {
        return this.enableEncrypted;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.clientId.hashCode() * 31) + this.token.hashCode()) * 31) + this.type.hashCode()) * 31;
        Boolean bool = this.enableEncrypted;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @NotNull
    public String toString() {
        return "PushBody(clientId=" + this.clientId + ", token=" + this.token + ", type=" + this.type + ", enableEncrypted=" + this.enableEncrypted + ")";
    }

    public /* synthetic */ PushBody(String str, String str2, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? "fcm" : str3, bool);
    }
}
