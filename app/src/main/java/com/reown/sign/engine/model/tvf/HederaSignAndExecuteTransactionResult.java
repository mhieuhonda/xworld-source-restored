package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/reown/sign/engine/model/tvf/HederaSignAndExecuteTransactionResult;", "", "", "nodeId", "transactionHash", "transactionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/HederaSignAndExecuteTransactionResult;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getNodeId", "b", "getTransactionHash", "c", "getTransactionId", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HederaSignAndExecuteTransactionResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String nodeId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String transactionHash;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String transactionId;

    public HederaSignAndExecuteTransactionResult(String str, String str2, String str3) {
        this.nodeId = str;
        this.transactionHash = str2;
        this.transactionId = str3;
    }

    public static /* synthetic */ HederaSignAndExecuteTransactionResult copy$default(HederaSignAndExecuteTransactionResult hederaSignAndExecuteTransactionResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hederaSignAndExecuteTransactionResult.nodeId;
        }
        if ((i10 & 2) != 0) {
            str2 = hederaSignAndExecuteTransactionResult.transactionHash;
        }
        if ((i10 & 4) != 0) {
            str3 = hederaSignAndExecuteTransactionResult.transactionId;
        }
        return hederaSignAndExecuteTransactionResult.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNodeId() {
        return this.nodeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransactionHash() {
        return this.transactionHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    @NotNull
    public final HederaSignAndExecuteTransactionResult copy(String nodeId, String transactionHash, String transactionId) {
        return new HederaSignAndExecuteTransactionResult(nodeId, transactionHash, transactionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HederaSignAndExecuteTransactionResult)) {
            return false;
        }
        HederaSignAndExecuteTransactionResult hederaSignAndExecuteTransactionResult = (HederaSignAndExecuteTransactionResult) other;
        return Intrinsics.areEqual(this.nodeId, hederaSignAndExecuteTransactionResult.nodeId) && Intrinsics.areEqual(this.transactionHash, hederaSignAndExecuteTransactionResult.transactionHash) && Intrinsics.areEqual(this.transactionId, hederaSignAndExecuteTransactionResult.transactionId);
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final String getTransactionHash() {
        return this.transactionHash;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        String str = this.nodeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transactionHash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transactionId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HederaSignAndExecuteTransactionResult(nodeId=" + this.nodeId + ", transactionHash=" + this.transactionHash + ", transactionId=" + this.transactionId + ")";
    }
}
