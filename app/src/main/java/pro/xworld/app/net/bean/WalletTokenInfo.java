package pro.xworld.app.net.bean;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\fHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u0006."}, d2 = {"Lpro/xworld/app/net/bean/WalletTokenInfo;", "", TokenDetailActivity.TOKEN_NETWORK, "", "tractId", "", "tractName", ShareConstants.MEDIA_URI, TokenDetailActivity.TOKEN_LOGO, "tokenSymbol", "goverSymbol", "aiAgentId", "", "showName", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getNetwork", "()Ljava/lang/String;", "getTractId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTractName", "getUri", "getLogo", "getTokenSymbol", "getGoverSymbol", "getAiAgentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lpro/xworld/app/net/bean/WalletTokenInfo;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletTokenInfo {

    @SerializedName("aiagent_id")
    private final Integer aiAgentId;

    @SerializedName("gover_symbol")
    private final String goverSymbol;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    private final String network;

    @SerializedName("show_name")
    private final String showName;

    @SerializedName("token_symbol")
    private final String tokenSymbol;

    @SerializedName("tract_id")
    private final Long tractId;

    @SerializedName("tract_name")
    private final String tractName;

    @SerializedName(ShareConstants.MEDIA_URI)
    private final String uri;

    public WalletTokenInfo(String str, Long l10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        this.network = str;
        this.tractId = l10;
        this.tractName = str2;
        this.uri = str3;
        this.logo = str4;
        this.tokenSymbol = str5;
        this.goverSymbol = str6;
        this.aiAgentId = num;
        this.showName = str7;
    }

    public static /* synthetic */ WalletTokenInfo copy$default(WalletTokenInfo walletTokenInfo, String str, Long l10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletTokenInfo.network;
        }
        if ((i10 & 2) != 0) {
            l10 = walletTokenInfo.tractId;
        }
        if ((i10 & 4) != 0) {
            str2 = walletTokenInfo.tractName;
        }
        if ((i10 & 8) != 0) {
            str3 = walletTokenInfo.uri;
        }
        if ((i10 & 16) != 0) {
            str4 = walletTokenInfo.logo;
        }
        if ((i10 & 32) != 0) {
            str5 = walletTokenInfo.tokenSymbol;
        }
        if ((i10 & 64) != 0) {
            str6 = walletTokenInfo.goverSymbol;
        }
        if ((i10 & 128) != 0) {
            num = walletTokenInfo.aiAgentId;
        }
        if ((i10 & 256) != 0) {
            str7 = walletTokenInfo.showName;
        }
        Integer num2 = num;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        String str12 = str2;
        return walletTokenInfo.copy(str, l10, str12, str3, str11, str9, str10, num2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTractId() {
        return this.tractId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTractName() {
        return this.tractName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenSymbol() {
        return this.tokenSymbol;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGoverSymbol() {
        return this.goverSymbol;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShowName() {
        return this.showName;
    }

    @NotNull
    public final WalletTokenInfo copy(String network, Long tractId, String tractName, String uri, String logo, String tokenSymbol, String goverSymbol, Integer aiAgentId, String showName) {
        return new WalletTokenInfo(network, tractId, tractName, uri, logo, tokenSymbol, goverSymbol, aiAgentId, showName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletTokenInfo)) {
            return false;
        }
        WalletTokenInfo walletTokenInfo = (WalletTokenInfo) other;
        return Intrinsics.areEqual(this.network, walletTokenInfo.network) && Intrinsics.areEqual(this.tractId, walletTokenInfo.tractId) && Intrinsics.areEqual(this.tractName, walletTokenInfo.tractName) && Intrinsics.areEqual(this.uri, walletTokenInfo.uri) && Intrinsics.areEqual(this.logo, walletTokenInfo.logo) && Intrinsics.areEqual(this.tokenSymbol, walletTokenInfo.tokenSymbol) && Intrinsics.areEqual(this.goverSymbol, walletTokenInfo.goverSymbol) && Intrinsics.areEqual(this.aiAgentId, walletTokenInfo.aiAgentId) && Intrinsics.areEqual(this.showName, walletTokenInfo.showName);
    }

    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    public final String getGoverSymbol() {
        return this.goverSymbol;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final String getTokenSymbol() {
        return this.tokenSymbol;
    }

    public final Long getTractId() {
        return this.tractId;
    }

    public final String getTractName() {
        return this.tractName;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.network;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.tractId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.tractName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uri;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logo;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tokenSymbol;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.goverSymbol;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.aiAgentId;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.showName;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WalletTokenInfo(network=" + this.network + ", tractId=" + this.tractId + ", tractName=" + this.tractName + ", uri=" + this.uri + ", logo=" + this.logo + ", tokenSymbol=" + this.tokenSymbol + ", goverSymbol=" + this.goverSymbol + ", aiAgentId=" + this.aiAgentId + ", showName=" + this.showName + ')';
    }

    public /* synthetic */ WalletTokenInfo(String str, Long l10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l10, str2, str3, str4, str5, str6, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : str7);
    }
}
