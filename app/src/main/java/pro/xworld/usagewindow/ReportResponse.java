package pro.xworld.usagewindow;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lpro/xworld/usagewindow/ReportResponse;", "", "xbBaseContribute", "", "xbNftExtraContribute", "tokenLogo", "Lpro/xworld/usagewindow/TokenLogo;", "<init>", "(FFLpro/xworld/usagewindow/TokenLogo;)V", "getXbBaseContribute", "()F", "getXbNftExtraContribute", "getTokenLogo", "()Lpro/xworld/usagewindow/TokenLogo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReportResponse {

    @SerializedName("token_logo")
    private final TokenLogo tokenLogo;

    @SerializedName("xb_base_contribute")
    private final float xbBaseContribute;

    @SerializedName("xb_nft_extra_contribute")
    private final float xbNftExtraContribute;

    public ReportResponse(float f10, float f11, TokenLogo tokenLogo) {
        this.xbBaseContribute = f10;
        this.xbNftExtraContribute = f11;
        this.tokenLogo = tokenLogo;
    }

    public static /* synthetic */ ReportResponse copy$default(ReportResponse reportResponse, float f10, float f11, TokenLogo tokenLogo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = reportResponse.xbBaseContribute;
        }
        if ((i10 & 2) != 0) {
            f11 = reportResponse.xbNftExtraContribute;
        }
        if ((i10 & 4) != 0) {
            tokenLogo = reportResponse.tokenLogo;
        }
        return reportResponse.copy(f10, f11, tokenLogo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getXbBaseContribute() {
        return this.xbBaseContribute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getXbNftExtraContribute() {
        return this.xbNftExtraContribute;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TokenLogo getTokenLogo() {
        return this.tokenLogo;
    }

    @NotNull
    public final ReportResponse copy(float xbBaseContribute, float xbNftExtraContribute, TokenLogo tokenLogo) {
        return new ReportResponse(xbBaseContribute, xbNftExtraContribute, tokenLogo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportResponse)) {
            return false;
        }
        ReportResponse reportResponse = (ReportResponse) other;
        return Float.compare(this.xbBaseContribute, reportResponse.xbBaseContribute) == 0 && Float.compare(this.xbNftExtraContribute, reportResponse.xbNftExtraContribute) == 0 && Intrinsics.areEqual(this.tokenLogo, reportResponse.tokenLogo);
    }

    public final TokenLogo getTokenLogo() {
        return this.tokenLogo;
    }

    public final float getXbBaseContribute() {
        return this.xbBaseContribute;
    }

    public final float getXbNftExtraContribute() {
        return this.xbNftExtraContribute;
    }

    public int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.xbBaseContribute) * 31) + Float.floatToIntBits(this.xbNftExtraContribute)) * 31;
        TokenLogo tokenLogo = this.tokenLogo;
        return iFloatToIntBits + (tokenLogo == null ? 0 : tokenLogo.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReportResponse(xbBaseContribute=" + this.xbBaseContribute + ", xbNftExtraContribute=" + this.xbNftExtraContribute + ", tokenLogo=" + this.tokenLogo + ')';
    }

    public /* synthetic */ ReportResponse(float f10, float f11, TokenLogo tokenLogo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11, tokenLogo);
    }
}
