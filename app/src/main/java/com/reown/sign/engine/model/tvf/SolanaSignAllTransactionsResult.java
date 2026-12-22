package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/reown/sign/engine/model/tvf/SolanaSignAllTransactionsResult;", "", "", "", "transactions", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/reown/sign/engine/model/tvf/SolanaSignAllTransactionsResult;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getTransactions", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SolanaSignAllTransactionsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final List transactions;

    public SolanaSignAllTransactionsResult(@NotNull List<String> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        this.transactions = transactions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SolanaSignAllTransactionsResult copy$default(SolanaSignAllTransactionsResult solanaSignAllTransactionsResult, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = solanaSignAllTransactionsResult.transactions;
        }
        return solanaSignAllTransactionsResult.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.transactions;
    }

    @NotNull
    public final SolanaSignAllTransactionsResult copy(@NotNull List<String> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        return new SolanaSignAllTransactionsResult(transactions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SolanaSignAllTransactionsResult) && Intrinsics.areEqual(this.transactions, ((SolanaSignAllTransactionsResult) other).transactions);
    }

    @NotNull
    public final List<String> getTransactions() {
        return this.transactions;
    }

    public int hashCode() {
        return this.transactions.hashCode();
    }

    @NotNull
    public String toString() {
        return "SolanaSignAllTransactionsResult(transactions=" + this.transactions + ")";
    }
}
