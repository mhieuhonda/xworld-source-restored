package pro.xworld.app.net.bean;

import bf.a;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJj\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lpro/xworld/app/net/bean/PetInfo2;", "", "maxLevel", "", "coin", "", "historyCoin", "backupUtc", "buildAcc", "", TokenDetailActivity.TOKEN_LOGO, a.PATH_ATTR, "haveMpet", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getMaxLevel", "()I", "getCoin", "()Ljava/lang/String;", "getHistoryCoin", "getBackupUtc", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBuildAcc", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLogo", "getPath", "getHaveMpet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/PetInfo2;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetInfo2 {

    @SerializedName("backup_utc")
    private final Integer backupUtc;

    @SerializedName("build_acc")
    private final Double buildAcc;

    @SerializedName("coin")
    private final String coin;

    @SerializedName("have_mpet")
    private final Boolean haveMpet;

    @SerializedName("history_coin")
    @NotNull
    private final String historyCoin;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("max_level")
    private final int maxLevel;

    @SerializedName(a.PATH_ATTR)
    private final String path;

    public PetInfo2(int i10, String str, @NotNull String historyCoin, Integer num, Double d10, String str2, String str3, Boolean bool) {
        Intrinsics.checkNotNullParameter(historyCoin, "historyCoin");
        this.maxLevel = i10;
        this.coin = str;
        this.historyCoin = historyCoin;
        this.backupUtc = num;
        this.buildAcc = d10;
        this.logo = str2;
        this.path = str3;
        this.haveMpet = bool;
    }

    public static /* synthetic */ PetInfo2 copy$default(PetInfo2 petInfo2, int i10, String str, String str2, Integer num, Double d10, String str3, String str4, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = petInfo2.maxLevel;
        }
        if ((i11 & 2) != 0) {
            str = petInfo2.coin;
        }
        if ((i11 & 4) != 0) {
            str2 = petInfo2.historyCoin;
        }
        if ((i11 & 8) != 0) {
            num = petInfo2.backupUtc;
        }
        if ((i11 & 16) != 0) {
            d10 = petInfo2.buildAcc;
        }
        if ((i11 & 32) != 0) {
            str3 = petInfo2.logo;
        }
        if ((i11 & 64) != 0) {
            str4 = petInfo2.path;
        }
        if ((i11 & 128) != 0) {
            bool = petInfo2.haveMpet;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        Double d11 = d10;
        String str6 = str3;
        return petInfo2.copy(i10, str, str2, num, d11, str6, str5, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxLevel() {
        return this.maxLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoin() {
        return this.coin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHistoryCoin() {
        return this.historyCoin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBackupUtc() {
        return this.backupUtc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getBuildAcc() {
        return this.buildAcc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getHaveMpet() {
        return this.haveMpet;
    }

    @NotNull
    public final PetInfo2 copy(int maxLevel, String coin, @NotNull String historyCoin, Integer backupUtc, Double buildAcc, String logo, String path, Boolean haveMpet) {
        Intrinsics.checkNotNullParameter(historyCoin, "historyCoin");
        return new PetInfo2(maxLevel, coin, historyCoin, backupUtc, buildAcc, logo, path, haveMpet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetInfo2)) {
            return false;
        }
        PetInfo2 petInfo2 = (PetInfo2) other;
        return this.maxLevel == petInfo2.maxLevel && Intrinsics.areEqual(this.coin, petInfo2.coin) && Intrinsics.areEqual(this.historyCoin, petInfo2.historyCoin) && Intrinsics.areEqual(this.backupUtc, petInfo2.backupUtc) && Intrinsics.areEqual((Object) this.buildAcc, (Object) petInfo2.buildAcc) && Intrinsics.areEqual(this.logo, petInfo2.logo) && Intrinsics.areEqual(this.path, petInfo2.path) && Intrinsics.areEqual(this.haveMpet, petInfo2.haveMpet);
    }

    public final Integer getBackupUtc() {
        return this.backupUtc;
    }

    public final Double getBuildAcc() {
        return this.buildAcc;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final Boolean getHaveMpet() {
        return this.haveMpet;
    }

    @NotNull
    public final String getHistoryCoin() {
        return this.historyCoin;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final int getMaxLevel() {
        return this.maxLevel;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        int i10 = this.maxLevel * 31;
        String str = this.coin;
        int iHashCode = (((i10 + (str == null ? 0 : str.hashCode())) * 31) + this.historyCoin.hashCode()) * 31;
        Integer num = this.backupUtc;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d10 = this.buildAcc;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.logo;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.haveMpet;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PetInfo2(maxLevel=" + this.maxLevel + ", coin=" + this.coin + ", historyCoin=" + this.historyCoin + ", backupUtc=" + this.backupUtc + ", buildAcc=" + this.buildAcc + ", logo=" + this.logo + ", path=" + this.path + ", haveMpet=" + this.haveMpet + ')';
    }
}
