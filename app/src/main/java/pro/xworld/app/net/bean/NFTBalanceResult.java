package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lpro/xworld/app/net/bean/NFTBalanceResult;", "", "result", "", TokenDetailActivity.TOKEN_NETWORK, "", "standard", "contract", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResult", "()I", "getNetwork", "()Ljava/lang/String;", "getStandard", "getContract", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NFTBalanceResult {

    @SerializedName("contract")
    private final String contract;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    private final String network;

    @SerializedName("result")
    private final int result;

    @SerializedName("standard")
    private final String standard;

    public NFTBalanceResult(int i10, String str, String str2, String str3) {
        this.result = i10;
        this.network = str;
        this.standard = str2;
        this.contract = str3;
    }

    public static /* synthetic */ NFTBalanceResult copy$default(NFTBalanceResult nFTBalanceResult, int i10, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nFTBalanceResult.result;
        }
        if ((i11 & 2) != 0) {
            str = nFTBalanceResult.network;
        }
        if ((i11 & 4) != 0) {
            str2 = nFTBalanceResult.standard;
        }
        if ((i11 & 8) != 0) {
            str3 = nFTBalanceResult.contract;
        }
        return nFTBalanceResult.copy(i10, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStandard() {
        return this.standard;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContract() {
        return this.contract;
    }

    @NotNull
    public final NFTBalanceResult copy(int result, String network, String standard, String contract) {
        return new NFTBalanceResult(result, network, standard, contract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NFTBalanceResult)) {
            return false;
        }
        NFTBalanceResult nFTBalanceResult = (NFTBalanceResult) other;
        return this.result == nFTBalanceResult.result && Intrinsics.areEqual(this.network, nFTBalanceResult.network) && Intrinsics.areEqual(this.standard, nFTBalanceResult.standard) && Intrinsics.areEqual(this.contract, nFTBalanceResult.contract);
    }

    public final String getContract() {
        return this.contract;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final int getResult() {
        return this.result;
    }

    public final String getStandard() {
        return this.standard;
    }

    public int hashCode() {
        int i10 = this.result * 31;
        String str = this.network;
        int iHashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.standard;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contract;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NFTBalanceResult(result=" + this.result + ", network=" + this.network + ", standard=" + this.standard + ", contract=" + this.contract + ')';
    }
}
