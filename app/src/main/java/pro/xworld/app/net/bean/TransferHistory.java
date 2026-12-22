package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJz\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000eHÖ\u0001J\t\u00100\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lpro/xworld/app/net/bean/TransferHistory;", "", "fromUserId", "", "toUserId", "ctokenValue", "", "usdtValue", "utcSecond", "reason", "", "direction", "originReason", "tokenType", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getFromUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getToUserId", "getCtokenValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUsdtValue", "getUtcSecond", "getReason", "()Ljava/lang/String;", "getDirection", "getOriginReason", "getTokenType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/TransferHistory;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TransferHistory {

    @SerializedName("ctoken_value")
    private final Double ctokenValue;

    @SerializedName("direction")
    private final String direction;

    @SerializedName("from_user_id")
    private final Long fromUserId;

    @SerializedName("origin_reason")
    private final String originReason;

    @SerializedName("reason")
    private final String reason;

    @SerializedName("to_user_id")
    private final Long toUserId;

    @SerializedName("token_type")
    private final Integer tokenType;

    @SerializedName("usdt_value")
    private final Double usdtValue;

    @SerializedName("utc")
    private final Long utcSecond;

    public TransferHistory(Long l10, Long l11, Double d10, Double d11, Long l12, String str, String str2, String str3, Integer num) {
        this.fromUserId = l10;
        this.toUserId = l11;
        this.ctokenValue = d10;
        this.usdtValue = d11;
        this.utcSecond = l12;
        this.reason = str;
        this.direction = str2;
        this.originReason = str3;
        this.tokenType = num;
    }

    public static /* synthetic */ TransferHistory copy$default(TransferHistory transferHistory, Long l10, Long l11, Double d10, Double d11, Long l12, String str, String str2, String str3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = transferHistory.fromUserId;
        }
        if ((i10 & 2) != 0) {
            l11 = transferHistory.toUserId;
        }
        if ((i10 & 4) != 0) {
            d10 = transferHistory.ctokenValue;
        }
        if ((i10 & 8) != 0) {
            d11 = transferHistory.usdtValue;
        }
        if ((i10 & 16) != 0) {
            l12 = transferHistory.utcSecond;
        }
        if ((i10 & 32) != 0) {
            str = transferHistory.reason;
        }
        if ((i10 & 64) != 0) {
            str2 = transferHistory.direction;
        }
        if ((i10 & 128) != 0) {
            str3 = transferHistory.originReason;
        }
        if ((i10 & 256) != 0) {
            num = transferHistory.tokenType;
        }
        String str4 = str3;
        Integer num2 = num;
        String str5 = str;
        String str6 = str2;
        Long l13 = l12;
        Double d12 = d10;
        return transferHistory.copy(l10, l11, d12, d11, l13, str5, str6, str4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getFromUserId() {
        return this.fromUserId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getToUserId() {
        return this.toUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getCtokenValue() {
        return this.ctokenValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getUsdtValue() {
        return this.usdtValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getUtcSecond() {
        return this.utcSecond;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOriginReason() {
        return this.originReason;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTokenType() {
        return this.tokenType;
    }

    @NotNull
    public final TransferHistory copy(Long fromUserId, Long toUserId, Double ctokenValue, Double usdtValue, Long utcSecond, String reason, String direction, String originReason, Integer tokenType) {
        return new TransferHistory(fromUserId, toUserId, ctokenValue, usdtValue, utcSecond, reason, direction, originReason, tokenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferHistory)) {
            return false;
        }
        TransferHistory transferHistory = (TransferHistory) other;
        return Intrinsics.areEqual(this.fromUserId, transferHistory.fromUserId) && Intrinsics.areEqual(this.toUserId, transferHistory.toUserId) && Intrinsics.areEqual((Object) this.ctokenValue, (Object) transferHistory.ctokenValue) && Intrinsics.areEqual((Object) this.usdtValue, (Object) transferHistory.usdtValue) && Intrinsics.areEqual(this.utcSecond, transferHistory.utcSecond) && Intrinsics.areEqual(this.reason, transferHistory.reason) && Intrinsics.areEqual(this.direction, transferHistory.direction) && Intrinsics.areEqual(this.originReason, transferHistory.originReason) && Intrinsics.areEqual(this.tokenType, transferHistory.tokenType);
    }

    public final Double getCtokenValue() {
        return this.ctokenValue;
    }

    public final String getDirection() {
        return this.direction;
    }

    public final Long getFromUserId() {
        return this.fromUserId;
    }

    public final String getOriginReason() {
        return this.originReason;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Long getToUserId() {
        return this.toUserId;
    }

    public final Integer getTokenType() {
        return this.tokenType;
    }

    public final Double getUsdtValue() {
        return this.usdtValue;
    }

    public final Long getUtcSecond() {
        return this.utcSecond;
    }

    public int hashCode() {
        Long l10 = this.fromUserId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.toUserId;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Double d10 = this.ctokenValue;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.usdtValue;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Long l12 = this.utcSecond;
        int iHashCode5 = (iHashCode4 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str = this.reason;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.direction;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originReason;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.tokenType;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TransferHistory(fromUserId=" + this.fromUserId + ", toUserId=" + this.toUserId + ", ctokenValue=" + this.ctokenValue + ", usdtValue=" + this.usdtValue + ", utcSecond=" + this.utcSecond + ", reason=" + this.reason + ", direction=" + this.direction + ", originReason=" + this.originReason + ", tokenType=" + this.tokenType + ')';
    }
}
