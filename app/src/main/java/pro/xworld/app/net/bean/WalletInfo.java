package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001>Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020*HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\"\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010#R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010&¨\u0006?"}, d2 = {"Lpro/xworld/app/net/bean/WalletInfo;", "Landroid/os/Parcelable;", TokenDetailActivity.TOKEN_NETWORK, "", "tractId", "", "tractName", ShareConstants.MEDIA_URI, TokenDetailActivity.TOKEN_LOGO, TokenDetailActivity.TOKEN_SYMBOL, "balance", "", "balance2usdt", "changePercent", "chainTag", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getNetwork", "()Ljava/lang/String;", "getTractId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTractName", "getUri", "getLogo", "getSymbol", "getBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBalance2usdt", "getChangePercent", "setChangePercent", "(Ljava/lang/Double;)V", "getChainTag", "setChainTag", "(Ljava/lang/String;)V", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lpro/xworld/app/net/bean/WalletInfo;", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("balance")
    private final Double balance;

    @SerializedName("balace2usdt")
    private final Double balance2usdt;

    @SerializedName("chain_tag")
    private String chainTag;

    @SerializedName("change_percent")
    private Double changePercent;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    private final String network;

    @SerializedName("gover_symbol")
    private final String symbol;

    @SerializedName("tract_id")
    private final Long tractId;

    @SerializedName("tract_name")
    private final String tractName;

    @SerializedName(ShareConstants.MEDIA_URI)
    private final String uri;

    /* JADX INFO: renamed from: pro.xworld.app.net.bean.WalletInfo$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/bean/WalletInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/net/bean/WalletInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/net/bean/WalletInfo;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<WalletInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public WalletInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WalletInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public WalletInfo[] newArray(int size) {
            return new WalletInfo[size];
        }
    }

    public WalletInfo(String str, Long l10, String str2, String str3, String str4, String str5, Double d10, Double d11, Double d12, String str6) {
        this.network = str;
        this.tractId = l10;
        this.tractName = str2;
        this.uri = str3;
        this.logo = str4;
        this.symbol = str5;
        this.balance = d10;
        this.balance2usdt = d11;
        this.changePercent = d12;
        this.chainTag = str6;
    }

    public static /* synthetic */ WalletInfo copy$default(WalletInfo walletInfo, String str, Long l10, String str2, String str3, String str4, String str5, Double d10, Double d11, Double d12, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletInfo.network;
        }
        if ((i10 & 2) != 0) {
            l10 = walletInfo.tractId;
        }
        if ((i10 & 4) != 0) {
            str2 = walletInfo.tractName;
        }
        if ((i10 & 8) != 0) {
            str3 = walletInfo.uri;
        }
        if ((i10 & 16) != 0) {
            str4 = walletInfo.logo;
        }
        if ((i10 & 32) != 0) {
            str5 = walletInfo.symbol;
        }
        if ((i10 & 64) != 0) {
            d10 = walletInfo.balance;
        }
        if ((i10 & 128) != 0) {
            d11 = walletInfo.balance2usdt;
        }
        if ((i10 & 256) != 0) {
            d12 = walletInfo.changePercent;
        }
        if ((i10 & 512) != 0) {
            str6 = walletInfo.chainTag;
        }
        Double d13 = d12;
        String str7 = str6;
        Double d14 = d10;
        Double d15 = d11;
        String str8 = str4;
        String str9 = str5;
        return walletInfo.copy(str, l10, str2, str3, str8, str9, d14, d15, d13, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getChainTag() {
        return this.chainTag;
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
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getBalance2usdt() {
        return this.balance2usdt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getChangePercent() {
        return this.changePercent;
    }

    @NotNull
    public final WalletInfo copy(String network, Long tractId, String tractName, String uri, String logo, String symbol, Double balance, Double balance2usdt, Double changePercent, String chainTag) {
        return new WalletInfo(network, tractId, tractName, uri, logo, symbol, balance, balance2usdt, changePercent, chainTag);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletInfo)) {
            return false;
        }
        WalletInfo walletInfo = (WalletInfo) other;
        return Intrinsics.areEqual(this.network, walletInfo.network) && Intrinsics.areEqual(this.tractId, walletInfo.tractId) && Intrinsics.areEqual(this.tractName, walletInfo.tractName) && Intrinsics.areEqual(this.uri, walletInfo.uri) && Intrinsics.areEqual(this.logo, walletInfo.logo) && Intrinsics.areEqual(this.symbol, walletInfo.symbol) && Intrinsics.areEqual((Object) this.balance, (Object) walletInfo.balance) && Intrinsics.areEqual((Object) this.balance2usdt, (Object) walletInfo.balance2usdt) && Intrinsics.areEqual((Object) this.changePercent, (Object) walletInfo.changePercent) && Intrinsics.areEqual(this.chainTag, walletInfo.chainTag);
    }

    public final Double getBalance() {
        return this.balance;
    }

    public final Double getBalance2usdt() {
        return this.balance2usdt;
    }

    public final String getChainTag() {
        return this.chainTag;
    }

    public final Double getChangePercent() {
        return this.changePercent;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getSymbol() {
        return this.symbol;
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
        String str5 = this.symbol;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d10 = this.balance;
        int iHashCode7 = (iHashCode6 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.balance2usdt;
        int iHashCode8 = (iHashCode7 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.changePercent;
        int iHashCode9 = (iHashCode8 + (d12 == null ? 0 : d12.hashCode())) * 31;
        String str6 = this.chainTag;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setChainTag(String str) {
        this.chainTag = str;
    }

    public final void setChangePercent(Double d10) {
        this.changePercent = d10;
    }

    @NotNull
    public String toString() {
        return "WalletInfo(network=" + this.network + ", tractId=" + this.tractId + ", tractName=" + this.tractName + ", uri=" + this.uri + ", logo=" + this.logo + ", symbol=" + this.symbol + ", balance=" + this.balance + ", balance2usdt=" + this.balance2usdt + ", changePercent=" + this.changePercent + ", chainTag=" + this.chainTag + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.network);
        parcel.writeValue(this.tractId);
        parcel.writeString(this.tractName);
        parcel.writeString(this.uri);
        parcel.writeString(this.logo);
        parcel.writeString(this.symbol);
        parcel.writeValue(this.balance);
        parcel.writeValue(this.balance2usdt);
        parcel.writeValue(this.changePercent);
        parcel.writeValue(this.chainTag);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WalletInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Object value = parcel.readValue(Long.TYPE.getClassLoader());
        Long l10 = value instanceof Long ? (Long) value : null;
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        Class cls = Double.TYPE;
        Object value2 = parcel.readValue(cls.getClassLoader());
        Double d10 = value2 instanceof Double ? (Double) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Double d11 = value3 instanceof Double ? (Double) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        this(string, l10, string2, string3, string4, string5, d10, d11, value4 instanceof Double ? (Double) value4 : null, parcel.readString());
    }
}
