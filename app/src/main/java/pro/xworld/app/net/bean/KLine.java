package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lpro/xworld/app/net/bean/KLine;", "", TJAdUnitConstants.String.CLOSE, "", "kvalue", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getClose", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getKvalue", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lpro/xworld/app/net/bean/KLine;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class KLine {

    @SerializedName(TJAdUnitConstants.String.CLOSE)
    private final Double close;

    @SerializedName("kvalue")
    private final Double kvalue;

    public KLine(Double d10, Double d11) {
        this.close = d10;
        this.kvalue = d11;
    }

    public static /* synthetic */ KLine copy$default(KLine kLine, Double d10, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = kLine.close;
        }
        if ((i10 & 2) != 0) {
            d11 = kLine.kvalue;
        }
        return kLine.copy(d10, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getKvalue() {
        return this.kvalue;
    }

    @NotNull
    public final KLine copy(Double close, Double kvalue) {
        return new KLine(close, kvalue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KLine)) {
            return false;
        }
        KLine kLine = (KLine) other;
        return Intrinsics.areEqual((Object) this.close, (Object) kLine.close) && Intrinsics.areEqual((Object) this.kvalue, (Object) kLine.kvalue);
    }

    public final Double getClose() {
        return this.close;
    }

    public final Double getKvalue() {
        return this.kvalue;
    }

    public int hashCode() {
        Double d10 = this.close;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.kvalue;
        return iHashCode + (d11 != null ? d11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KLine(close=" + this.close + ", kvalue=" + this.kvalue + ')';
    }
}
