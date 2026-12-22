package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lpro/xworld/app/net/bean/PetInfo;", "", "petNftId", "", "levelInfo", "Lpro/xworld/app/net/bean/LevelInfo;", "rarity", "accu", "Lpro/xworld/app/net/bean/Accu;", TokenDetailActivity.TOKEN_LOGO, "", "<init>", "(ILpro/xworld/app/net/bean/LevelInfo;ILpro/xworld/app/net/bean/Accu;Ljava/lang/String;)V", "getPetNftId", "()I", "getLevelInfo", "()Lpro/xworld/app/net/bean/LevelInfo;", "getRarity", "getAccu", "()Lpro/xworld/app/net/bean/Accu;", "getLogo", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetInfo {

    @SerializedName("accu")
    private final Accu accu;

    @SerializedName("level_info")
    private final LevelInfo levelInfo;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("pet_nft_id")
    private final int petNftId;

    @SerializedName("rarity")
    private final int rarity;

    public PetInfo(int i10, LevelInfo levelInfo, int i11, Accu accu, String str) {
        this.petNftId = i10;
        this.levelInfo = levelInfo;
        this.rarity = i11;
        this.accu = accu;
        this.logo = str;
    }

    public static /* synthetic */ PetInfo copy$default(PetInfo petInfo, int i10, LevelInfo levelInfo, int i11, Accu accu, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = petInfo.petNftId;
        }
        if ((i12 & 2) != 0) {
            levelInfo = petInfo.levelInfo;
        }
        if ((i12 & 4) != 0) {
            i11 = petInfo.rarity;
        }
        if ((i12 & 8) != 0) {
            accu = petInfo.accu;
        }
        if ((i12 & 16) != 0) {
            str = petInfo.logo;
        }
        String str2 = str;
        int i13 = i11;
        return petInfo.copy(i10, levelInfo, i13, accu, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPetNftId() {
        return this.petNftId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LevelInfo getLevelInfo() {
        return this.levelInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRarity() {
        return this.rarity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Accu getAccu() {
        return this.accu;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final PetInfo copy(int petNftId, LevelInfo levelInfo, int rarity, Accu accu, String logo) {
        return new PetInfo(petNftId, levelInfo, rarity, accu, logo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetInfo)) {
            return false;
        }
        PetInfo petInfo = (PetInfo) other;
        return this.petNftId == petInfo.petNftId && Intrinsics.areEqual(this.levelInfo, petInfo.levelInfo) && this.rarity == petInfo.rarity && Intrinsics.areEqual(this.accu, petInfo.accu) && Intrinsics.areEqual(this.logo, petInfo.logo);
    }

    public final Accu getAccu() {
        return this.accu;
    }

    public final LevelInfo getLevelInfo() {
        return this.levelInfo;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final int getPetNftId() {
        return this.petNftId;
    }

    public final int getRarity() {
        return this.rarity;
    }

    public int hashCode() {
        int i10 = this.petNftId * 31;
        LevelInfo levelInfo = this.levelInfo;
        int iHashCode = (((i10 + (levelInfo == null ? 0 : levelInfo.hashCode())) * 31) + this.rarity) * 31;
        Accu accu = this.accu;
        int iHashCode2 = (iHashCode + (accu == null ? 0 : accu.hashCode())) * 31;
        String str = this.logo;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PetInfo(petNftId=" + this.petNftId + ", levelInfo=" + this.levelInfo + ", rarity=" + this.rarity + ", accu=" + this.accu + ", logo=" + this.logo + ')';
    }
}
