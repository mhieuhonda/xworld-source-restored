package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001b"}, d2 = {"Lpro/xworld/app/net/bean/NFTTokenResult;", "", "result", "", "", TokenDetailActivity.TOKEN_NETWORK, "", "standard", "contract", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResult", "()Ljava/util/List;", "getNetwork", "()Ljava/lang/String;", "getStandard", "getContract", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NFTTokenResult {

    @SerializedName("contract")
    private final String contract;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    private final String network;

    @SerializedName("result")
    private final List<Integer> result;

    @SerializedName("standard")
    private final String standard;

    public NFTTokenResult(List<Integer> list, String str, String str2, String str3) {
        this.result = list;
        this.network = str;
        this.standard = str2;
        this.contract = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NFTTokenResult copy$default(NFTTokenResult nFTTokenResult, List list, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = nFTTokenResult.result;
        }
        if ((i10 & 2) != 0) {
            str = nFTTokenResult.network;
        }
        if ((i10 & 4) != 0) {
            str2 = nFTTokenResult.standard;
        }
        if ((i10 & 8) != 0) {
            str3 = nFTTokenResult.contract;
        }
        return nFTTokenResult.copy(list, str, str2, str3);
    }

    public final List<Integer> component1() {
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
    public final NFTTokenResult copy(List<Integer> result, String network, String standard, String contract) {
        return new NFTTokenResult(result, network, standard, contract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NFTTokenResult)) {
            return false;
        }
        NFTTokenResult nFTTokenResult = (NFTTokenResult) other;
        return Intrinsics.areEqual(this.result, nFTTokenResult.result) && Intrinsics.areEqual(this.network, nFTTokenResult.network) && Intrinsics.areEqual(this.standard, nFTTokenResult.standard) && Intrinsics.areEqual(this.contract, nFTTokenResult.contract);
    }

    public final String getContract() {
        return this.contract;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final List<Integer> getResult() {
        return this.result;
    }

    public final String getStandard() {
        return this.standard;
    }

    public int hashCode() {
        List<Integer> list = this.result;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.network;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.standard;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contract;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NFTTokenResult(result=" + this.result + ", network=" + this.network + ", standard=" + this.standard + ", contract=" + this.contract + ')';
    }
}
