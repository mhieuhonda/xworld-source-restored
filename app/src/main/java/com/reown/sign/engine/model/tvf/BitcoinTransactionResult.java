package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/reown/sign/engine/model/tvf/BitcoinTransactionResult;", "", "", "txid", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/BitcoinTransactionResult;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTxid", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BitcoinTransactionResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String txid;

    public BitcoinTransactionResult(String str) {
        this.txid = str;
    }

    public static /* synthetic */ BitcoinTransactionResult copy$default(BitcoinTransactionResult bitcoinTransactionResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bitcoinTransactionResult.txid;
        }
        return bitcoinTransactionResult.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxid() {
        return this.txid;
    }

    @NotNull
    public final BitcoinTransactionResult copy(String txid) {
        return new BitcoinTransactionResult(txid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BitcoinTransactionResult) && Intrinsics.areEqual(this.txid, ((BitcoinTransactionResult) other).txid);
    }

    public final String getTxid() {
        return this.txid;
    }

    public int hashCode() {
        String str = this.txid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "BitcoinTransactionResult(txid=" + this.txid + ")";
    }
}
