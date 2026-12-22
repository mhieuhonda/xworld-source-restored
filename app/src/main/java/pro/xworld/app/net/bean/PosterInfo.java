package pro.xworld.app.net.bean;

import a2.k;
import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lpro/xworld/app/net/bean/PosterInfo;", "", "userId", "", SilentAuthInfo.KEY_AVATAR, "", "name", "profileUrl", "profileUrl2", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()J", "getAvatar", "()Ljava/lang/String;", "getName", "getProfileUrl", "getProfileUrl2", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PosterInfo {

    @SerializedName(SilentAuthInfo.KEY_AVATAR)
    private final String avatar;

    @SerializedName("name")
    private final String name;

    @SerializedName("profile_url")
    private final String profileUrl;

    @SerializedName("profile_url_v2")
    private final String profileUrl2;

    @SerializedName("user_id")
    private final long userId;

    public PosterInfo(long j10, String str, String str2, String str3, String str4) {
        this.userId = j10;
        this.avatar = str;
        this.name = str2;
        this.profileUrl = str3;
        this.profileUrl2 = str4;
    }

    public static /* synthetic */ PosterInfo copy$default(PosterInfo posterInfo, long j10, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = posterInfo.userId;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = posterInfo.avatar;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = posterInfo.name;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = posterInfo.profileUrl;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = posterInfo.profileUrl2;
        }
        return posterInfo.copy(j11, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProfileUrl() {
        return this.profileUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProfileUrl2() {
        return this.profileUrl2;
    }

    @NotNull
    public final PosterInfo copy(long userId, String avatar, String name, String profileUrl, String profileUrl2) {
        return new PosterInfo(userId, avatar, name, profileUrl, profileUrl2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PosterInfo)) {
            return false;
        }
        PosterInfo posterInfo = (PosterInfo) other;
        return this.userId == posterInfo.userId && Intrinsics.areEqual(this.avatar, posterInfo.avatar) && Intrinsics.areEqual(this.name, posterInfo.name) && Intrinsics.areEqual(this.profileUrl, posterInfo.profileUrl) && Intrinsics.areEqual(this.profileUrl2, posterInfo.profileUrl2);
    }

    public final String getAvatar() {
        return this.avatar;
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

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iA = k.a(this.userId) * 31;
        String str = this.avatar;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.profileUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.profileUrl2;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PosterInfo(userId=" + this.userId + ", avatar=" + this.avatar + ", name=" + this.name + ", profileUrl=" + this.profileUrl + ", profileUrl2=" + this.profileUrl2 + ')';
    }
}
