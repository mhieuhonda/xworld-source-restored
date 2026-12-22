package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/PrepareResponseNotRequired;", "", "initialTransaction", "Luniffi/yttrium/Transaction;", "transactions", "", "(Luniffi/yttrium/Transaction;Ljava/util/List;)V", "getInitialTransaction", "()Luniffi/yttrium/Transaction;", "setInitialTransaction", "(Luniffi/yttrium/Transaction;)V", "getTransactions", "()Ljava/util/List;", "setTransactions", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PrepareResponseNotRequired {

    @NotNull
    private Transaction initialTransaction;

    @NotNull
    private List<Transaction> transactions;

    public PrepareResponseNotRequired(@NotNull Transaction initialTransaction, @NotNull List<Transaction> transactions) {
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        this.initialTransaction = initialTransaction;
        this.transactions = transactions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrepareResponseNotRequired copy$default(PrepareResponseNotRequired prepareResponseNotRequired, Transaction transaction, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            transaction = prepareResponseNotRequired.initialTransaction;
        }
        if ((i10 & 2) != 0) {
            list = prepareResponseNotRequired.transactions;
        }
        return prepareResponseNotRequired.copy(transaction, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Transaction getInitialTransaction() {
        return this.initialTransaction;
    }

    @NotNull
    public final List<Transaction> component2() {
        return this.transactions;
    }

    @NotNull
    public final PrepareResponseNotRequired copy(@NotNull Transaction initialTransaction, @NotNull List<Transaction> transactions) {
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        return new PrepareResponseNotRequired(initialTransaction, transactions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareResponseNotRequired)) {
            return false;
        }
        PrepareResponseNotRequired prepareResponseNotRequired = (PrepareResponseNotRequired) other;
        return Intrinsics.areEqual(this.initialTransaction, prepareResponseNotRequired.initialTransaction) && Intrinsics.areEqual(this.transactions, prepareResponseNotRequired.transactions);
    }

    @NotNull
    public final Transaction getInitialTransaction() {
        return this.initialTransaction;
    }

    @NotNull
    public final List<Transaction> getTransactions() {
        return this.transactions;
    }

    public int hashCode() {
        return (this.initialTransaction.hashCode() * 31) + this.transactions.hashCode();
    }

    public final void setInitialTransaction(@NotNull Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "<set-?>");
        this.initialTransaction = transaction;
    }

    public final void setTransactions(@NotNull List<Transaction> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.transactions = list;
    }

    @NotNull
    public String toString() {
        return "PrepareResponseNotRequired(initialTransaction=" + this.initialTransaction + ", transactions=" + this.transactions + ")";
    }
}
