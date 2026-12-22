package pro.xworld.app.net.bean;

import androidx.camera.video.b;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.m2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001c\u001a\u00020\u0005J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lpro/xworld/app/net/bean/LatestTrade;", "", "aiAgentId", "", "direction", "", "usdt", "", "userId", "headUrl", "username", "sTrade", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAiAgentId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDirection", "()Ljava/lang/String;", "getUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUserId", "getHeadUrl", "getUsername", "getSTrade", "setSTrade", "(Ljava/lang/String;)V", "getTradeStr", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/LatestTrade;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LatestTrade {

    @SerializedName("aiagent_id")
    private final Long aiAgentId;

    @SerializedName("direction")
    private final String direction;

    @SerializedName("head_url")
    private final String headUrl;
    private transient String sTrade;

    @SerializedName("usdt")
    private final Double usdt;

    @SerializedName("user_id")
    private final Long userId;

    @SerializedName("username")
    private final String username;

    public LatestTrade(Long l10, String str, Double d10, Long l11, String str2, String str3, String str4) {
        this.aiAgentId = l10;
        this.direction = str;
        this.usdt = d10;
        this.userId = l11;
        this.headUrl = str2;
        this.username = str3;
        this.sTrade = str4;
    }

    public static /* synthetic */ LatestTrade copy$default(LatestTrade latestTrade, Long l10, String str, Double d10, Long l11, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = latestTrade.aiAgentId;
        }
        if ((i10 & 2) != 0) {
            str = latestTrade.direction;
        }
        if ((i10 & 4) != 0) {
            d10 = latestTrade.usdt;
        }
        if ((i10 & 8) != 0) {
            l11 = latestTrade.userId;
        }
        if ((i10 & 16) != 0) {
            str2 = latestTrade.headUrl;
        }
        if ((i10 & 32) != 0) {
            str3 = latestTrade.username;
        }
        if ((i10 & 64) != 0) {
            str4 = latestTrade.sTrade;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        Double d11 = d10;
        return latestTrade.copy(l10, str, d11, l11, str7, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getAiAgentId() {
        return this.aiAgentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getUsdt() {
        return this.usdt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeadUrl() {
        return this.headUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSTrade() {
        return this.sTrade;
    }

    @NotNull
    public final LatestTrade copy(Long aiAgentId, String direction, Double usdt, Long userId, String headUrl, String username, String sTrade) {
        return new LatestTrade(aiAgentId, direction, usdt, userId, headUrl, username, sTrade);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestTrade)) {
            return false;
        }
        LatestTrade latestTrade = (LatestTrade) other;
        return Intrinsics.areEqual(this.aiAgentId, latestTrade.aiAgentId) && Intrinsics.areEqual(this.direction, latestTrade.direction) && Intrinsics.areEqual((Object) this.usdt, (Object) latestTrade.usdt) && Intrinsics.areEqual(this.userId, latestTrade.userId) && Intrinsics.areEqual(this.headUrl, latestTrade.headUrl) && Intrinsics.areEqual(this.username, latestTrade.username) && Intrinsics.areEqual(this.sTrade, latestTrade.sTrade);
    }

    public final Long getAiAgentId() {
        return this.aiAgentId;
    }

    public final String getDirection() {
        return this.direction;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final String getSTrade() {
        return this.sTrade;
    }

    @NotNull
    public final String getTradeStr() {
        String str = this.sTrade;
        if (str == null || str.length() == 0) {
            Double d10 = this.usdt;
            this.sTrade = '$' + m2.humanWalletNum(d10 != null ? d10.doubleValue() : b.AUDIO_AMPLITUDE_NONE, 2);
        }
        String str2 = this.sTrade;
        return str2 == null ? "" : str2;
    }

    public final Double getUsdt() {
        return this.usdt;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        Long l10 = this.aiAgentId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.direction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d10 = this.usdt;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l11 = this.userId;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.headUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sTrade;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setSTrade(String str) {
        this.sTrade = str;
    }

    @NotNull
    public String toString() {
        return "LatestTrade(aiAgentId=" + this.aiAgentId + ", direction=" + this.direction + ", usdt=" + this.usdt + ", userId=" + this.userId + ", headUrl=" + this.headUrl + ", username=" + this.username + ", sTrade=" + this.sTrade + ')';
    }

    public /* synthetic */ LatestTrade(Long l10, String str, Double d10, Long l11, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, str, d10, l11, str2, str3, (i10 & 64) != 0 ? null : str4);
    }
}
