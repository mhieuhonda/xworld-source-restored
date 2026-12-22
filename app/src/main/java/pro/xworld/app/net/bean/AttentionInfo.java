package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jl\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00060"}, d2 = {"Lpro/xworld/app/net/bean/AttentionInfo;", "", "userId", "", "name", "", SilentAuthInfo.KEY_AVATAR, "description", "status", "", "innerType", "profileUrl", "profileUrl2", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "getAvatar", "getDescription", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getInnerType", "()I", "setInnerType", "(I)V", "getProfileUrl", "getProfileUrl2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/AttentionInfo;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AttentionInfo {

    @SerializedName(SilentAuthInfo.KEY_AVATAR)
    private final String avatar;

    @SerializedName("description")
    private final String description;

    @SerializedName("inner_type")
    private int innerType;

    @SerializedName("name")
    private final String name;

    @SerializedName("profile_url")
    private final String profileUrl;

    @SerializedName("profile_url_v2")
    private final String profileUrl2;

    @SerializedName("status")
    private Integer status;

    @SerializedName("user_id")
    private final Long userId;

    public AttentionInfo(Long l10, String str, String str2, String str3, Integer num, int i10, String str4, String str5) {
        this.userId = l10;
        this.name = str;
        this.avatar = str2;
        this.description = str3;
        this.status = num;
        this.innerType = i10;
        this.profileUrl = str4;
        this.profileUrl2 = str5;
    }

    public static /* synthetic */ AttentionInfo copy$default(AttentionInfo attentionInfo, Long l10, String str, String str2, String str3, Integer num, int i10, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l10 = attentionInfo.userId;
        }
        if ((i11 & 2) != 0) {
            str = attentionInfo.name;
        }
        if ((i11 & 4) != 0) {
            str2 = attentionInfo.avatar;
        }
        if ((i11 & 8) != 0) {
            str3 = attentionInfo.description;
        }
        if ((i11 & 16) != 0) {
            num = attentionInfo.status;
        }
        if ((i11 & 32) != 0) {
            i10 = attentionInfo.innerType;
        }
        if ((i11 & 64) != 0) {
            str4 = attentionInfo.profileUrl;
        }
        if ((i11 & 128) != 0) {
            str5 = attentionInfo.profileUrl2;
        }
        String str6 = str4;
        String str7 = str5;
        Integer num2 = num;
        int i12 = i10;
        return attentionInfo.copy(l10, str, str2, str3, num2, i12, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getInnerType() {
        return this.innerType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProfileUrl() {
        return this.profileUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProfileUrl2() {
        return this.profileUrl2;
    }

    @NotNull
    public final AttentionInfo copy(Long userId, String name, String avatar, String description, Integer status, int innerType, String profileUrl, String profileUrl2) {
        return new AttentionInfo(userId, name, avatar, description, status, innerType, profileUrl, profileUrl2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttentionInfo)) {
            return false;
        }
        AttentionInfo attentionInfo = (AttentionInfo) other;
        return Intrinsics.areEqual(this.userId, attentionInfo.userId) && Intrinsics.areEqual(this.name, attentionInfo.name) && Intrinsics.areEqual(this.avatar, attentionInfo.avatar) && Intrinsics.areEqual(this.description, attentionInfo.description) && Intrinsics.areEqual(this.status, attentionInfo.status) && this.innerType == attentionInfo.innerType && Intrinsics.areEqual(this.profileUrl, attentionInfo.profileUrl) && Intrinsics.areEqual(this.profileUrl2, attentionInfo.profileUrl2);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getInnerType() {
        return this.innerType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfileUrl() {
        return this.profileUrl;
    }

    public final String getProfileUrl2() {
        return this.profileUrl2;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Long l10 = this.userId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatar;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.innerType) * 31;
        String str4 = this.profileUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.profileUrl2;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setInnerType(int i10) {
        this.innerType = i10;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    @NotNull
    public String toString() {
        return "AttentionInfo(userId=" + this.userId + ", name=" + this.name + ", avatar=" + this.avatar + ", description=" + this.description + ", status=" + this.status + ", innerType=" + this.innerType + ", profileUrl=" + this.profileUrl + ", profileUrl2=" + this.profileUrl2 + ')';
    }
}
