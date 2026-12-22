package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Luniffi/yttrium/TransactionFee;", "", "fee", "Luniffi/yttrium/Amount;", "localFee", "(Luniffi/yttrium/Amount;Luniffi/yttrium/Amount;)V", "getFee", "()Luniffi/yttrium/Amount;", "setFee", "(Luniffi/yttrium/Amount;)V", "getLocalFee", "setLocalFee", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TransactionFee {

    @NotNull
    private Amount fee;

    @NotNull
    private Amount localFee;

    public TransactionFee(@NotNull Amount fee, @NotNull Amount localFee) {
        Intrinsics.checkNotNullParameter(fee, "fee");
        Intrinsics.checkNotNullParameter(localFee, "localFee");
        this.fee = fee;
        this.localFee = localFee;
    }

    public static /* synthetic */ TransactionFee copy$default(TransactionFee transactionFee, Amount amount, Amount amount2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            amount = transactionFee.fee;
        }
        if ((i10 & 2) != 0) {
            amount2 = transactionFee.localFee;
        }
        return transactionFee.copy(amount, amount2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Amount getFee() {
        return this.fee;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Amount getLocalFee() {
        return this.localFee;
    }

    @NotNull
    public final TransactionFee copy(@NotNull Amount fee, @NotNull Amount localFee) {
        Intrinsics.checkNotNullParameter(fee, "fee");
        Intrinsics.checkNotNullParameter(localFee, "localFee");
        return new TransactionFee(fee, localFee);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionFee)) {
            return false;
        }
        TransactionFee transactionFee = (TransactionFee) other;
        return Intrinsics.areEqual(this.fee, transactionFee.fee) && Intrinsics.areEqual(this.localFee, transactionFee.localFee);
    }

    @NotNull
    public final Amount getFee() {
        return this.fee;
    }

    @NotNull
    public final Amount getLocalFee() {
        return this.localFee;
    }

    public int hashCode() {
        return (this.fee.hashCode() * 31) + this.localFee.hashCode();
    }

    public final void setFee(@NotNull Amount amount) {
        Intrinsics.checkNotNullParameter(amount, "<set-?>");
        this.fee = amount;
    }

    public final void setLocalFee(@NotNull Amount amount) {
        Intrinsics.checkNotNullParameter(amount, "<set-?>");
        this.localFee = amount;
    }

    @NotNull
    public String toString() {
        return "TransactionFee(fee=" + this.fee + ", localFee=" + this.localFee + ")";
    }
}
