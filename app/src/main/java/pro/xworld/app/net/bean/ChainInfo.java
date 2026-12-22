package pro.xworld.app.net.bean;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/ChainInfo;", "", TokenDetailActivity.TOKEN_NETWORK, "", "tractId", "", "chainId", TokenDetailActivity.TOKEN_LOGO, ShareConstants.MEDIA_URI, "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getNetwork", "()Ljava/lang/String;", "getTractId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChainId", "getLogo", "getUri", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/ChainInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ChainInfo {

    @SerializedName("chainId")
    private final Long chainId;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    private final String network;

    @SerializedName("tract_id")
    private final Long tractId;

    @SerializedName(ShareConstants.MEDIA_URI)
    private final String uri;

    public ChainInfo(String str, Long l10, Long l11, String str2, String str3) {
        this.network = str;
        this.tractId = l10;
        this.chainId = l11;
        this.logo = str2;
        this.uri = str3;
    }

    public static /* synthetic */ ChainInfo copy$default(ChainInfo chainInfo, String str, Long l10, Long l11, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chainInfo.network;
        }
        if ((i10 & 2) != 0) {
            l10 = chainInfo.tractId;
        }
        if ((i10 & 4) != 0) {
            l11 = chainInfo.chainId;
        }
        if ((i10 & 8) != 0) {
            str2 = chainInfo.logo;
        }
        if ((i10 & 16) != 0) {
            str3 = chainInfo.uri;
        }
        String str4 = str3;
        Long l12 = l11;
        return chainInfo.copy(str, l10, l12, str2, str4);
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
    public final Long getChainId() {
        return this.chainId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    public final ChainInfo copy(String network, Long tractId, Long chainId, String logo, String uri) {
        return new ChainInfo(network, tractId, chainId, logo, uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChainInfo)) {
            return false;
        }
        ChainInfo chainInfo = (ChainInfo) other;
        return Intrinsics.areEqual(this.network, chainInfo.network) && Intrinsics.areEqual(this.tractId, chainInfo.tractId) && Intrinsics.areEqual(this.chainId, chainInfo.chainId) && Intrinsics.areEqual(this.logo, chainInfo.logo) && Intrinsics.areEqual(this.uri, chainInfo.uri);
    }

    public final Long getChainId() {
        return this.chainId;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final Long getTractId() {
        return this.tractId;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.network;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.tractId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.chainId;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.logo;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uri;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChainInfo(network=" + this.network + ", tractId=" + this.tractId + ", chainId=" + this.chainId + ", logo=" + this.logo + ", uri=" + this.uri + ')';
    }
}
