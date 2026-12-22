package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lpro/xworld/app/net/bean/LatestPower;", "", "petNftId", "", "world", "", "userId", "headUrl", "", "username", "<init>", "(Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getPetNftId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWorld", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getUserId", "getHeadUrl", "()Ljava/lang/String;", "getUsername", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/LatestPower;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LatestPower {

    @SerializedName("head_url")
    private final String headUrl;

    @SerializedName("pet_nft_id")
    private final Long petNftId;

    @SerializedName("user_id")
    private final Long userId;

    @SerializedName("username")
    private final String username;

    @SerializedName("world")
    private final Float world;

    public LatestPower(Long l10, Float f10, Long l11, String str, String str2) {
        this.petNftId = l10;
        this.world = f10;
        this.userId = l11;
        this.headUrl = str;
        this.username = str2;
    }

    public static /* synthetic */ LatestPower copy$default(LatestPower latestPower, Long l10, Float f10, Long l11, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = latestPower.petNftId;
        }
        if ((i10 & 2) != 0) {
            f10 = latestPower.world;
        }
        if ((i10 & 4) != 0) {
            l11 = latestPower.userId;
        }
        if ((i10 & 8) != 0) {
            str = latestPower.headUrl;
        }
        if ((i10 & 16) != 0) {
            str2 = latestPower.username;
        }
        String str3 = str2;
        Long l12 = l11;
        return latestPower.copy(l10, f10, l12, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getPetNftId() {
        return this.petNftId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getWorld() {
        return this.world;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeadUrl() {
        return this.headUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final LatestPower copy(Long petNftId, Float world, Long userId, String headUrl, String username) {
        return new LatestPower(petNftId, world, userId, headUrl, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestPower)) {
            return false;
        }
        LatestPower latestPower = (LatestPower) other;
        return Intrinsics.areEqual(this.petNftId, latestPower.petNftId) && Intrinsics.areEqual((Object) this.world, (Object) latestPower.world) && Intrinsics.areEqual(this.userId, latestPower.userId) && Intrinsics.areEqual(this.headUrl, latestPower.headUrl) && Intrinsics.areEqual(this.username, latestPower.username);
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final Long getPetNftId() {
        return this.petNftId;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public final Float getWorld() {
        return this.world;
    }

    public int hashCode() {
        Long l10 = this.petNftId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Float f10 = this.world;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        Long l11 = this.userId;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.headUrl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.username;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LatestPower(petNftId=" + this.petNftId + ", world=" + this.world + ", userId=" + this.userId + ", headUrl=" + this.headUrl + ", username=" + this.username + ')';
    }
}
