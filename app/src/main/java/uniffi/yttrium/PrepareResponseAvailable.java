package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J7\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Luniffi/yttrium/PrepareResponseAvailable;", "", "orchestrationId", "", "initialTransaction", "Luniffi/yttrium/Transaction;", "transactions", "", "Luniffi/yttrium/Transactions;", "metadata", "Luniffi/yttrium/Metadata;", "(Ljava/lang/String;Luniffi/yttrium/Transaction;Ljava/util/List;Luniffi/yttrium/Metadata;)V", "getInitialTransaction", "()Luniffi/yttrium/Transaction;", "setInitialTransaction", "(Luniffi/yttrium/Transaction;)V", "getMetadata", "()Luniffi/yttrium/Metadata;", "setMetadata", "(Luniffi/yttrium/Metadata;)V", "getOrchestrationId", "()Ljava/lang/String;", "setOrchestrationId", "(Ljava/lang/String;)V", "getTransactions", "()Ljava/util/List;", "setTransactions", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PrepareResponseAvailable {

    @NotNull
    private Transaction initialTransaction;

    @NotNull
    private Metadata metadata;

    @NotNull
    private String orchestrationId;

    @NotNull
    private List<? extends Transactions> transactions;

    public PrepareResponseAvailable(@NotNull String orchestrationId, @NotNull Transaction initialTransaction, @NotNull List<? extends Transactions> transactions, @NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(orchestrationId, "orchestrationId");
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.orchestrationId = orchestrationId;
        this.initialTransaction = initialTransaction;
        this.transactions = transactions;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrepareResponseAvailable copy$default(PrepareResponseAvailable prepareResponseAvailable, String str, Transaction transaction, List list, Metadata metadata, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = prepareResponseAvailable.orchestrationId;
        }
        if ((i10 & 2) != 0) {
            transaction = prepareResponseAvailable.initialTransaction;
        }
        if ((i10 & 4) != 0) {
            list = prepareResponseAvailable.transactions;
        }
        if ((i10 & 8) != 0) {
            metadata = prepareResponseAvailable.metadata;
        }
        return prepareResponseAvailable.copy(str, transaction, list, metadata);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrchestrationId() {
        return this.orchestrationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Transaction getInitialTransaction() {
        return this.initialTransaction;
    }

    @NotNull
    public final List<Transactions> component3() {
        return this.transactions;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final PrepareResponseAvailable copy(@NotNull String orchestrationId, @NotNull Transaction initialTransaction, @NotNull List<? extends Transactions> transactions, @NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(orchestrationId, "orchestrationId");
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new PrepareResponseAvailable(orchestrationId, initialTransaction, transactions, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareResponseAvailable)) {
            return false;
        }
        PrepareResponseAvailable prepareResponseAvailable = (PrepareResponseAvailable) other;
        return Intrinsics.areEqual(this.orchestrationId, prepareResponseAvailable.orchestrationId) && Intrinsics.areEqual(this.initialTransaction, prepareResponseAvailable.initialTransaction) && Intrinsics.areEqual(this.transactions, prepareResponseAvailable.transactions) && Intrinsics.areEqual(this.metadata, prepareResponseAvailable.metadata);
    }

    @NotNull
    public final Transaction getInitialTransaction() {
        return this.initialTransaction;
    }

    @NotNull
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getOrchestrationId() {
        return this.orchestrationId;
    }

    @NotNull
    public final List<Transactions> getTransactions() {
        return this.transactions;
    }

    public int hashCode() {
        return (((((this.orchestrationId.hashCode() * 31) + this.initialTransaction.hashCode()) * 31) + this.transactions.hashCode()) * 31) + this.metadata.hashCode();
    }

    public final void setInitialTransaction(@NotNull Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "<set-?>");
        this.initialTransaction = transaction;
    }

    public final void setMetadata(@NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(metadata, "<set-?>");
        this.metadata = metadata;
    }

    public final void setOrchestrationId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orchestrationId = str;
    }

    public final void setTransactions(@NotNull List<? extends Transactions> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.transactions = list;
    }

    @NotNull
    public String toString() {
        return "PrepareResponseAvailable(orchestrationId=" + this.orchestrationId + ", initialTransaction=" + this.initialTransaction + ", transactions=" + this.transactions + ", metadata=" + this.metadata + ")";
    }
}
