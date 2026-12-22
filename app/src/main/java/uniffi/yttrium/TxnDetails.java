package uniffi.yttrium;

import com.alphawallet.app.C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0017\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J+\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Luniffi/yttrium/TxnDetails;", "", C.Key.TRANSACTION, "Luniffi/yttrium/FeeEstimatedTransaction;", "transactionHashToSign", "", "Luniffi/yttrium/B256;", "fee", "Luniffi/yttrium/TransactionFee;", "(Luniffi/yttrium/FeeEstimatedTransaction;Ljava/lang/String;Luniffi/yttrium/TransactionFee;)V", "getFee", "()Luniffi/yttrium/TransactionFee;", "setFee", "(Luniffi/yttrium/TransactionFee;)V", "getTransaction", "()Luniffi/yttrium/FeeEstimatedTransaction;", "setTransaction", "(Luniffi/yttrium/FeeEstimatedTransaction;)V", "getTransactionHashToSign", "()Ljava/lang/String;", "setTransactionHashToSign", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TxnDetails {

    @NotNull
    private TransactionFee fee;

    @NotNull
    private FeeEstimatedTransaction transaction;

    @NotNull
    private String transactionHashToSign;

    public TxnDetails(@NotNull FeeEstimatedTransaction transaction, @NotNull String transactionHashToSign, @NotNull TransactionFee fee) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(transactionHashToSign, "transactionHashToSign");
        Intrinsics.checkNotNullParameter(fee, "fee");
        this.transaction = transaction;
        this.transactionHashToSign = transactionHashToSign;
        this.fee = fee;
    }

    public static /* synthetic */ TxnDetails copy$default(TxnDetails txnDetails, FeeEstimatedTransaction feeEstimatedTransaction, String str, TransactionFee transactionFee, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            feeEstimatedTransaction = txnDetails.transaction;
        }
        if ((i10 & 2) != 0) {
            str = txnDetails.transactionHashToSign;
        }
        if ((i10 & 4) != 0) {
            transactionFee = txnDetails.fee;
        }
        return txnDetails.copy(feeEstimatedTransaction, str, transactionFee);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FeeEstimatedTransaction getTransaction() {
        return this.transaction;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransactionHashToSign() {
        return this.transactionHashToSign;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransactionFee getFee() {
        return this.fee;
    }

    @NotNull
    public final TxnDetails copy(@NotNull FeeEstimatedTransaction transaction, @NotNull String transactionHashToSign, @NotNull TransactionFee fee) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(transactionHashToSign, "transactionHashToSign");
        Intrinsics.checkNotNullParameter(fee, "fee");
        return new TxnDetails(transaction, transactionHashToSign, fee);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnDetails)) {
            return false;
        }
        TxnDetails txnDetails = (TxnDetails) other;
        return Intrinsics.areEqual(this.transaction, txnDetails.transaction) && Intrinsics.areEqual(this.transactionHashToSign, txnDetails.transactionHashToSign) && Intrinsics.areEqual(this.fee, txnDetails.fee);
    }

    @NotNull
    public final TransactionFee getFee() {
        return this.fee;
    }

    @NotNull
    public final FeeEstimatedTransaction getTransaction() {
        return this.transaction;
    }

    @NotNull
    public final String getTransactionHashToSign() {
        return this.transactionHashToSign;
    }

    public int hashCode() {
        return (((this.transaction.hashCode() * 31) + this.transactionHashToSign.hashCode()) * 31) + this.fee.hashCode();
    }

    public final void setFee(@NotNull TransactionFee transactionFee) {
        Intrinsics.checkNotNullParameter(transactionFee, "<set-?>");
        this.fee = transactionFee;
    }

    public final void setTransaction(@NotNull FeeEstimatedTransaction feeEstimatedTransaction) {
        Intrinsics.checkNotNullParameter(feeEstimatedTransaction, "<set-?>");
        this.transaction = feeEstimatedTransaction;
    }

    public final void setTransactionHashToSign(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transactionHashToSign = str;
    }

    @NotNull
    public String toString() {
        return "TxnDetails(transaction=" + this.transaction + ", transactionHashToSign=" + this.transactionHashToSign + ", fee=" + this.fee + ")";
    }
}
