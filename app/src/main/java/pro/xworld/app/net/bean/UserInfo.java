package pro.xworld.app.net.bean;

import androidx.compose.animation.core.q;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJh\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lpro/xworld/app/net/bean/UserInfo;", "", "userName", "", SilentAuthInfo.KEY_AVATAR, FirebaseAnalytics.Param.LEVEL, "", "remainExp", "", "nextLevelExp", "cWallet", "Lpro/xworld/app/net/bean/CWallet;", "userAsset", "Lpro/xworld/app/net/bean/UserAsset;", "createdAtUtc", "<init>", "(Ljava/lang/String;Ljava/lang/String;IDDLpro/xworld/app/net/bean/CWallet;Lpro/xworld/app/net/bean/UserAsset;Ljava/lang/Integer;)V", "getUserName", "()Ljava/lang/String;", "getAvatar", "getLevel", "()I", "getRemainExp", "()D", "getNextLevelExp", "getCWallet", "()Lpro/xworld/app/net/bean/CWallet;", "getUserAsset", "()Lpro/xworld/app/net/bean/UserAsset;", "getCreatedAtUtc", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;IDDLpro/xworld/app/net/bean/CWallet;Lpro/xworld/app/net/bean/UserAsset;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/UserInfo;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserInfo {

    @SerializedName("head_url")
    private final String avatar;

    @SerializedName("cwallet")
    private final CWallet cWallet;

    @SerializedName("created_at_utc")
    private final Integer createdAtUtc;

    @SerializedName(FirebaseAnalytics.Param.LEVEL)
    private final int level;

    @SerializedName("next_level_exp")
    private final double nextLevelExp;

    @SerializedName("remain_exp")
    private final double remainExp;

    @SerializedName("user_asset")
    private final UserAsset userAsset;

    @SerializedName("username")
    private final String userName;

    public UserInfo(String str, String str2, int i10, double d10, double d11, CWallet cWallet, UserAsset userAsset, Integer num) {
        this.userName = str;
        this.avatar = str2;
        this.level = i10;
        this.remainExp = d10;
        this.nextLevelExp = d11;
        this.cWallet = cWallet;
        this.userAsset = userAsset;
        this.createdAtUtc = num;
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, int i10, double d10, double d11, CWallet cWallet, UserAsset userAsset, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = userInfo.userName;
        }
        if ((i11 & 2) != 0) {
            str2 = userInfo.avatar;
        }
        if ((i11 & 4) != 0) {
            i10 = userInfo.level;
        }
        if ((i11 & 8) != 0) {
            d10 = userInfo.remainExp;
        }
        if ((i11 & 16) != 0) {
            d11 = userInfo.nextLevelExp;
        }
        if ((i11 & 32) != 0) {
            cWallet = userInfo.cWallet;
        }
        if ((i11 & 64) != 0) {
            userAsset = userInfo.userAsset;
        }
        if ((i11 & 128) != 0) {
            num = userInfo.createdAtUtc;
        }
        Integer num2 = num;
        CWallet cWallet2 = cWallet;
        double d12 = d11;
        double d13 = d10;
        int i12 = i10;
        return userInfo.copy(str, str2, i12, d13, d12, cWallet2, userAsset, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getRemainExp() {
        return this.remainExp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getNextLevelExp() {
        return this.nextLevelExp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CWallet getCWallet() {
        return this.cWallet;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserAsset getUserAsset() {
        return this.userAsset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    @NotNull
    public final UserInfo copy(String userName, String avatar, int level, double remainExp, double nextLevelExp, CWallet cWallet, UserAsset userAsset, Integer createdAtUtc) {
        return new UserInfo(userName, avatar, level, remainExp, nextLevelExp, cWallet, userAsset, createdAtUtc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.areEqual(this.userName, userInfo.userName) && Intrinsics.areEqual(this.avatar, userInfo.avatar) && this.level == userInfo.level && Double.compare(this.remainExp, userInfo.remainExp) == 0 && Double.compare(this.nextLevelExp, userInfo.nextLevelExp) == 0 && Intrinsics.areEqual(this.cWallet, userInfo.cWallet) && Intrinsics.areEqual(this.userAsset, userInfo.userAsset) && Intrinsics.areEqual(this.createdAtUtc, userInfo.createdAtUtc);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final CWallet getCWallet() {
        return this.cWallet;
    }

    public final Integer getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    public final int getLevel() {
        return this.level;
    }

    public final double getNextLevelExp() {
        return this.nextLevelExp;
    }

    public final double getRemainExp() {
        return this.remainExp;
    }

    public final UserAsset getUserAsset() {
        return this.userAsset;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatar;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.level) * 31) + q.a(this.remainExp)) * 31) + q.a(this.nextLevelExp)) * 31;
        CWallet cWallet = this.cWallet;
        int iHashCode3 = (iHashCode2 + (cWallet == null ? 0 : cWallet.hashCode())) * 31;
        UserAsset userAsset = this.userAsset;
        int iHashCode4 = (iHashCode3 + (userAsset == null ? 0 : userAsset.hashCode())) * 31;
        Integer num = this.createdAtUtc;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInfo(userName=" + this.userName + ", avatar=" + this.avatar + ", level=" + this.level + ", remainExp=" + this.remainExp + ", nextLevelExp=" + this.nextLevelExp + ", cWallet=" + this.cWallet + ", userAsset=" + this.userAsset + ", createdAtUtc=" + this.createdAtUtc + ')';
    }
}
