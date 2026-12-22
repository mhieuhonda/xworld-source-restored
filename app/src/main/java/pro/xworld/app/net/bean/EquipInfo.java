package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u009e\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\"\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b$\u0010\u0015R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b%\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u00069"}, d2 = {"Lpro/xworld/app/net/bean/EquipInfo;", "", FirebaseAnalytics.Param.LEVEL, "", TokenDetailActivity.TOKEN_LOGO, "", "equipMpet", "", "equipPet", "haveMpet", "havePet", "petNftId", "", "haveBox", "boxLogo", "rarity", "petCanUpgrade", "buildAcc", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLogo", "()Ljava/lang/String;", "getEquipMpet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEquipPet", "getHaveMpet", "getHavePet", "getPetNftId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getHaveBox", "getBoxLogo", "getRarity", "getPetCanUpgrade", "getBuildAcc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lpro/xworld/app/net/bean/EquipInfo;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EquipInfo {

    @SerializedName("luckydrop_logo")
    private final String boxLogo;

    @SerializedName("build_acc")
    private final String buildAcc;

    @SerializedName("equip_mpet")
    private final Boolean equipMpet;

    @SerializedName("equip_pet")
    private final Boolean equipPet;

    @SerializedName("have_luckydrop")
    private final Boolean haveBox;

    @SerializedName("have_mpet")
    private final Boolean haveMpet;

    @SerializedName("have_pet")
    private final Boolean havePet;

    @SerializedName(FirebaseAnalytics.Param.LEVEL)
    private final Integer level;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("pet_can_upgrade")
    private final Boolean petCanUpgrade;

    @SerializedName("pet_nft_id")
    private final Long petNftId;

    @SerializedName("rarity")
    private final Integer rarity;

    public EquipInfo(Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l10, Boolean bool5, String str2, Integer num2, Boolean bool6, String str3) {
        this.level = num;
        this.logo = str;
        this.equipMpet = bool;
        this.equipPet = bool2;
        this.haveMpet = bool3;
        this.havePet = bool4;
        this.petNftId = l10;
        this.haveBox = bool5;
        this.boxLogo = str2;
        this.rarity = num2;
        this.petCanUpgrade = bool6;
        this.buildAcc = str3;
    }

    public static /* synthetic */ EquipInfo copy$default(EquipInfo equipInfo, Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l10, Boolean bool5, String str2, Integer num2, Boolean bool6, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = equipInfo.level;
        }
        if ((i10 & 2) != 0) {
            str = equipInfo.logo;
        }
        if ((i10 & 4) != 0) {
            bool = equipInfo.equipMpet;
        }
        if ((i10 & 8) != 0) {
            bool2 = equipInfo.equipPet;
        }
        if ((i10 & 16) != 0) {
            bool3 = equipInfo.haveMpet;
        }
        if ((i10 & 32) != 0) {
            bool4 = equipInfo.havePet;
        }
        if ((i10 & 64) != 0) {
            l10 = equipInfo.petNftId;
        }
        if ((i10 & 128) != 0) {
            bool5 = equipInfo.haveBox;
        }
        if ((i10 & 256) != 0) {
            str2 = equipInfo.boxLogo;
        }
        if ((i10 & 512) != 0) {
            num2 = equipInfo.rarity;
        }
        if ((i10 & 1024) != 0) {
            bool6 = equipInfo.petCanUpgrade;
        }
        if ((i10 & 2048) != 0) {
            str3 = equipInfo.buildAcc;
        }
        Boolean bool7 = bool6;
        String str4 = str3;
        String str5 = str2;
        Integer num3 = num2;
        Long l11 = l10;
        Boolean bool8 = bool5;
        Boolean bool9 = bool3;
        Boolean bool10 = bool4;
        return equipInfo.copy(num, str, bool, bool2, bool9, bool10, l11, bool8, str5, num3, bool7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getRarity() {
        return this.rarity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getPetCanUpgrade() {
        return this.petCanUpgrade;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBuildAcc() {
        return this.buildAcc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEquipMpet() {
        return this.equipMpet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getEquipPet() {
        return this.equipPet;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHaveMpet() {
        return this.haveMpet;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHavePet() {
        return this.havePet;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getPetNftId() {
        return this.petNftId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getHaveBox() {
        return this.haveBox;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBoxLogo() {
        return this.boxLogo;
    }

    @NotNull
    public final EquipInfo copy(Integer level, String logo, Boolean equipMpet, Boolean equipPet, Boolean haveMpet, Boolean havePet, Long petNftId, Boolean haveBox, String boxLogo, Integer rarity, Boolean petCanUpgrade, String buildAcc) {
        return new EquipInfo(level, logo, equipMpet, equipPet, haveMpet, havePet, petNftId, haveBox, boxLogo, rarity, petCanUpgrade, buildAcc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EquipInfo)) {
            return false;
        }
        EquipInfo equipInfo = (EquipInfo) other;
        return Intrinsics.areEqual(this.level, equipInfo.level) && Intrinsics.areEqual(this.logo, equipInfo.logo) && Intrinsics.areEqual(this.equipMpet, equipInfo.equipMpet) && Intrinsics.areEqual(this.equipPet, equipInfo.equipPet) && Intrinsics.areEqual(this.haveMpet, equipInfo.haveMpet) && Intrinsics.areEqual(this.havePet, equipInfo.havePet) && Intrinsics.areEqual(this.petNftId, equipInfo.petNftId) && Intrinsics.areEqual(this.haveBox, equipInfo.haveBox) && Intrinsics.areEqual(this.boxLogo, equipInfo.boxLogo) && Intrinsics.areEqual(this.rarity, equipInfo.rarity) && Intrinsics.areEqual(this.petCanUpgrade, equipInfo.petCanUpgrade) && Intrinsics.areEqual(this.buildAcc, equipInfo.buildAcc);
    }

    public final String getBoxLogo() {
        return this.boxLogo;
    }

    public final String getBuildAcc() {
        return this.buildAcc;
    }

    public final Boolean getEquipMpet() {
        return this.equipMpet;
    }

    public final Boolean getEquipPet() {
        return this.equipPet;
    }

    public final Boolean getHaveBox() {
        return this.haveBox;
    }

    public final Boolean getHaveMpet() {
        return this.haveMpet;
    }

    public final Boolean getHavePet() {
        return this.havePet;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Boolean getPetCanUpgrade() {
        return this.petCanUpgrade;
    }

    public final Long getPetNftId() {
        return this.petNftId;
    }

    public final Integer getRarity() {
        return this.rarity;
    }

    public int hashCode() {
        Integer num = this.level;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.logo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.equipMpet;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.equipPet;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.haveMpet;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.havePet;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l10 = this.petNftId;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Boolean bool5 = this.haveBox;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str2 = this.boxLogo;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.rarity;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool6 = this.petCanUpgrade;
        int iHashCode11 = (iHashCode10 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str3 = this.buildAcc;
        return iHashCode11 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EquipInfo(level=" + this.level + ", logo=" + this.logo + ", equipMpet=" + this.equipMpet + ", equipPet=" + this.equipPet + ", haveMpet=" + this.haveMpet + ", havePet=" + this.havePet + ", petNftId=" + this.petNftId + ", haveBox=" + this.haveBox + ", boxLogo=" + this.boxLogo + ", rarity=" + this.rarity + ", petCanUpgrade=" + this.petCanUpgrade + ", buildAcc=" + this.buildAcc + ')';
    }
}
