package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lpro/xworld/app/net/bean/TokenSummary;", "", "xStockTotal", "", "aiagentTotal", "xStockLogo", "", "aiagentLogo", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getXStockTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAiagentTotal", "getXStockLogo", "()Ljava/lang/String;", "getAiagentLogo", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/TokenSummary;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TokenSummary {

    @SerializedName("aiagent_url")
    private final String aiagentLogo;

    @SerializedName("aiagent_total")
    private final Integer aiagentTotal;

    @SerializedName("xs_url")
    private final String xStockLogo;

    @SerializedName("xs_total")
    private final Integer xStockTotal;

    public TokenSummary(Integer num, Integer num2, String str, String str2) {
        this.xStockTotal = num;
        this.aiagentTotal = num2;
        this.xStockLogo = str;
        this.aiagentLogo = str2;
    }

    public static /* synthetic */ TokenSummary copy$default(TokenSummary tokenSummary, Integer num, Integer num2, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = tokenSummary.xStockTotal;
        }
        if ((i10 & 2) != 0) {
            num2 = tokenSummary.aiagentTotal;
        }
        if ((i10 & 4) != 0) {
            str = tokenSummary.xStockLogo;
        }
        if ((i10 & 8) != 0) {
            str2 = tokenSummary.aiagentLogo;
        }
        return tokenSummary.copy(num, num2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getXStockTotal() {
        return this.xStockTotal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAiagentTotal() {
        return this.aiagentTotal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getXStockLogo() {
        return this.xStockLogo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAiagentLogo() {
        return this.aiagentLogo;
    }

    @NotNull
    public final TokenSummary copy(Integer xStockTotal, Integer aiagentTotal, String xStockLogo, String aiagentLogo) {
        return new TokenSummary(xStockTotal, aiagentTotal, xStockLogo, aiagentLogo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenSummary)) {
            return false;
        }
        TokenSummary tokenSummary = (TokenSummary) other;
        return Intrinsics.areEqual(this.xStockTotal, tokenSummary.xStockTotal) && Intrinsics.areEqual(this.aiagentTotal, tokenSummary.aiagentTotal) && Intrinsics.areEqual(this.xStockLogo, tokenSummary.xStockLogo) && Intrinsics.areEqual(this.aiagentLogo, tokenSummary.aiagentLogo);
    }

    public final String getAiagentLogo() {
        return this.aiagentLogo;
    }

    public final Integer getAiagentTotal() {
        return this.aiagentTotal;
    }

    public final String getXStockLogo() {
        return this.xStockLogo;
    }

    public final Integer getXStockTotal() {
        return this.xStockTotal;
    }

    public int hashCode() {
        Integer num = this.xStockTotal;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.aiagentTotal;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.xStockLogo;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aiagentLogo;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenSummary(xStockTotal=" + this.xStockTotal + ", aiagentTotal=" + this.aiagentTotal + ", xStockLogo=" + this.xStockLogo + ", aiagentLogo=" + this.aiagentLogo + ')';
    }
}
