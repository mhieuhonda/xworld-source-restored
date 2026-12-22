package io.adjoe.logging.backend.dto;

import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0086\u0001\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "", "", "sdkHash", "wrapper", "sdkVersion", "osVersion", "platform", "appID", "deviceModel", "userUUID", "externalUserUUID", "rewardsConnectUUID", "deviceID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKMetaDataRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f27278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f27279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27280k;

    public SDKMetaDataRequest(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform, @Json(name = "AppID") @NotNull String appID, @Json(name = "DeviceModel") @NotNull String deviceModel, @Json(name = "UserUUID") String str, @Json(name = "ExternalUserUUID") String str2, @Json(name = "RewardsConnectUUID") String str3, @Json(name = "DeviceID") String str4) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        this.f27270a = sdkHash;
        this.f27271b = wrapper;
        this.f27272c = sdkVersion;
        this.f27273d = osVersion;
        this.f27274e = platform;
        this.f27275f = appID;
        this.f27276g = deviceModel;
        this.f27277h = str;
        this.f27278i = str2;
        this.f27279j = str3;
        this.f27280k = str4;
    }

    @NotNull
    public final SDKMetaDataRequest copy(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform, @Json(name = "AppID") @NotNull String appID, @Json(name = "DeviceModel") @NotNull String deviceModel, @Json(name = "UserUUID") String userUUID, @Json(name = "ExternalUserUUID") String externalUserUUID, @Json(name = "RewardsConnectUUID") String rewardsConnectUUID, @Json(name = "DeviceID") String deviceID) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        return new SDKMetaDataRequest(sdkHash, wrapper, sdkVersion, osVersion, platform, appID, deviceModel, userUUID, externalUserUUID, rewardsConnectUUID, deviceID);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKMetaDataRequest)) {
            return false;
        }
        SDKMetaDataRequest sDKMetaDataRequest = (SDKMetaDataRequest) obj;
        return Intrinsics.areEqual(this.f27270a, sDKMetaDataRequest.f27270a) && Intrinsics.areEqual(this.f27271b, sDKMetaDataRequest.f27271b) && Intrinsics.areEqual(this.f27272c, sDKMetaDataRequest.f27272c) && Intrinsics.areEqual(this.f27273d, sDKMetaDataRequest.f27273d) && Intrinsics.areEqual(this.f27274e, sDKMetaDataRequest.f27274e) && Intrinsics.areEqual(this.f27275f, sDKMetaDataRequest.f27275f) && Intrinsics.areEqual(this.f27276g, sDKMetaDataRequest.f27276g) && Intrinsics.areEqual(this.f27277h, sDKMetaDataRequest.f27277h) && Intrinsics.areEqual(this.f27278i, sDKMetaDataRequest.f27278i) && Intrinsics.areEqual(this.f27279j, sDKMetaDataRequest.f27279j) && Intrinsics.areEqual(this.f27280k, sDKMetaDataRequest.f27280k);
    }

    public final int hashCode() {
        int iA = AbstractC1104a0.a(this.f27276g, AbstractC1104a0.a(this.f27275f, AbstractC1104a0.a(this.f27274e, AbstractC1104a0.a(this.f27273d, AbstractC1104a0.a(this.f27272c, AbstractC1104a0.a(this.f27271b, this.f27270a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        String str = this.f27277h;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27278i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27279j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27280k;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "SDKMetaDataRequest(sdkHash=" + this.f27270a + ", wrapper=" + this.f27271b + ", sdkVersion=" + this.f27272c + ", osVersion=" + this.f27273d + ", platform=" + this.f27274e + ", appID=" + this.f27275f + ", deviceModel=" + this.f27276g + ", userUUID=" + this.f27277h + ", externalUserUUID=" + this.f27278i + ", rewardsConnectUUID=" + this.f27279j + ", deviceID=" + this.f27280k + ')';
    }
}
