package pro.xworld.app.net.bean;

import a2.k;
import androidx.camera.video.b;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015JH\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lpro/xworld/app/net/bean/PoolInfo;", "", "endTime", "", "value", "", "usdtValue", "prizeValue", "", "poolId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V", "getEndTime", "()J", "getValue", "()Ljava/lang/String;", "getUsdtValue", "getPrizeValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPoolId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)Lpro/xworld/app/net/bean/PoolInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PoolInfo {

    @SerializedName("end_time")
    private final long endTime;

    @SerializedName("pool_id")
    private final Long poolId;

    @SerializedName("estimate_usdt_value")
    private final Double prizeValue;

    @SerializedName("ctoken_kther_usdt_value")
    private final String usdtValue;

    @SerializedName("value")
    private final String value;

    public PoolInfo(long j10, String str, String str2, Double d10, Long l10) {
        this.endTime = j10;
        this.value = str;
        this.usdtValue = str2;
        this.prizeValue = d10;
        this.poolId = l10;
    }

    public static /* synthetic */ PoolInfo copy$default(PoolInfo poolInfo, long j10, String str, String str2, Double d10, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = poolInfo.endTime;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = poolInfo.value;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = poolInfo.usdtValue;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            d10 = poolInfo.prizeValue;
        }
        Double d11 = d10;
        if ((i10 & 16) != 0) {
            l10 = poolInfo.poolId;
        }
        return poolInfo.copy(j11, str3, str4, d11, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsdtValue() {
        return this.usdtValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPrizeValue() {
        return this.prizeValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getPoolId() {
        return this.poolId;
    }

    @NotNull
    public final PoolInfo copy(long endTime, String value, String usdtValue, Double prizeValue, Long poolId) {
        return new PoolInfo(endTime, value, usdtValue, prizeValue, poolId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoolInfo)) {
            return false;
        }
        PoolInfo poolInfo = (PoolInfo) other;
        return this.endTime == poolInfo.endTime && Intrinsics.areEqual(this.value, poolInfo.value) && Intrinsics.areEqual(this.usdtValue, poolInfo.usdtValue) && Intrinsics.areEqual((Object) this.prizeValue, (Object) poolInfo.prizeValue) && Intrinsics.areEqual(this.poolId, poolInfo.poolId);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final Long getPoolId() {
        return this.poolId;
    }

    /* JADX INFO: renamed from: getPrizeValue, reason: collision with other method in class */
    public final Double m5985getPrizeValue() {
        return this.prizeValue;
    }

    /* JADX INFO: renamed from: getUsdtValue, reason: collision with other method in class */
    public final String m5986getUsdtValue() {
        return this.usdtValue;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iA = k.a(this.endTime) * 31;
        String str = this.value;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.usdtValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.prizeValue;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l10 = this.poolId;
        return iHashCode3 + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PoolInfo(endTime=" + this.endTime + ", value=" + this.value + ", usdtValue=" + this.usdtValue + ", prizeValue=" + this.prizeValue + ", poolId=" + this.poolId + ')';
    }

    public final double getPrizeValue() {
        Double d10 = this.prizeValue;
        return d10 != null ? d10.doubleValue() : b.AUDIO_AMPLITUDE_NONE;
    }

    public final double getUsdtValue() {
        Double doubleOrNull;
        String str = this.usdtValue;
        return (str == null || (doubleOrNull = x.toDoubleOrNull(str)) == null) ? b.AUDIO_AMPLITUDE_NONE : doubleOrNull.doubleValue();
    }
}
