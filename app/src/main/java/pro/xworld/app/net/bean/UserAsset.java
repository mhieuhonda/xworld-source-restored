package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r7.e;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/bean/UserAsset;", "", "usdt", "", "world", e.DEFAULT_BUILD_METHOD, "energy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUsdt", "()Ljava/lang/String;", "getWorld", "getBuild", "getEnergy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserAsset {

    @SerializedName("BUILD")
    private final String build;

    @SerializedName("ENERGY")
    private final String energy;

    @SerializedName("USDT")
    private final String usdt;

    @SerializedName("WORLD")
    private final String world;

    public UserAsset(String str, String str2, String str3, String str4) {
        this.usdt = str;
        this.world = str2;
        this.build = str3;
        this.energy = str4;
    }

    public static /* synthetic */ UserAsset copy$default(UserAsset userAsset, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userAsset.usdt;
        }
        if ((i10 & 2) != 0) {
            str2 = userAsset.world;
        }
        if ((i10 & 4) != 0) {
            str3 = userAsset.build;
        }
        if ((i10 & 8) != 0) {
            str4 = userAsset.energy;
        }
        return userAsset.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsdt() {
        return this.usdt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorld() {
        return this.world;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuild() {
        return this.build;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEnergy() {
        return this.energy;
    }

    @NotNull
    public final UserAsset copy(String usdt, String world, String build, String energy) {
        return new UserAsset(usdt, world, build, energy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAsset)) {
            return false;
        }
        UserAsset userAsset = (UserAsset) other;
        return Intrinsics.areEqual(this.usdt, userAsset.usdt) && Intrinsics.areEqual(this.world, userAsset.world) && Intrinsics.areEqual(this.build, userAsset.build) && Intrinsics.areEqual(this.energy, userAsset.energy);
    }

    public final String getBuild() {
        return this.build;
    }

    public final String getEnergy() {
        return this.energy;
    }

    public final String getUsdt() {
        return this.usdt;
    }

    public final String getWorld() {
        return this.world;
    }

    public int hashCode() {
        String str = this.usdt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.world;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.build;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.energy;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserAsset(usdt=" + this.usdt + ", world=" + this.world + ", build=" + this.build + ", energy=" + this.energy + ')';
    }
}
