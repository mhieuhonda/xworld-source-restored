package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001b\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\r\u0010\u001c\u001a\u00060\u0005j\u0002`\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J9\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0005j\u0002`\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u00060\u0005j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Luniffi/yttrium/PreparedSendTransaction;", "", "safeOp", "Luniffi/yttrium/SafeOp;", bf.a.DOMAIN_ATTR, "", "Luniffi/yttrium/Eip712Domain;", "hash", "Luniffi/yttrium/B256;", "doSendTransactionParams", "Luniffi/yttrium/DoSendTransactionParams;", "(Luniffi/yttrium/SafeOp;Ljava/lang/String;Ljava/lang/String;Luniffi/yttrium/DoSendTransactionParams;)V", "getDoSendTransactionParams", "()Luniffi/yttrium/DoSendTransactionParams;", "setDoSendTransactionParams", "(Luniffi/yttrium/DoSendTransactionParams;)V", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "getHash", "setHash", "getSafeOp", "()Luniffi/yttrium/SafeOp;", "setSafeOp", "(Luniffi/yttrium/SafeOp;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PreparedSendTransaction {

    @NotNull
    private DoSendTransactionParams doSendTransactionParams;

    @NotNull
    private String domain;

    @NotNull
    private String hash;

    @NotNull
    private SafeOp safeOp;

    public PreparedSendTransaction(@NotNull SafeOp safeOp, @NotNull String domain, @NotNull String hash, @NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(safeOp, "safeOp");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "doSendTransactionParams");
        this.safeOp = safeOp;
        this.domain = domain;
        this.hash = hash;
        this.doSendTransactionParams = doSendTransactionParams;
    }

    public static /* synthetic */ PreparedSendTransaction copy$default(PreparedSendTransaction preparedSendTransaction, SafeOp safeOp, String str, String str2, DoSendTransactionParams doSendTransactionParams, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            safeOp = preparedSendTransaction.safeOp;
        }
        if ((i10 & 2) != 0) {
            str = preparedSendTransaction.domain;
        }
        if ((i10 & 4) != 0) {
            str2 = preparedSendTransaction.hash;
        }
        if ((i10 & 8) != 0) {
            doSendTransactionParams = preparedSendTransaction.doSendTransactionParams;
        }
        return preparedSendTransaction.copy(safeOp, str, str2, doSendTransactionParams);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SafeOp getSafeOp() {
        return this.safeOp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DoSendTransactionParams getDoSendTransactionParams() {
        return this.doSendTransactionParams;
    }

    @NotNull
    public final PreparedSendTransaction copy(@NotNull SafeOp safeOp, @NotNull String domain, @NotNull String hash, @NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(safeOp, "safeOp");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "doSendTransactionParams");
        return new PreparedSendTransaction(safeOp, domain, hash, doSendTransactionParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreparedSendTransaction)) {
            return false;
        }
        PreparedSendTransaction preparedSendTransaction = (PreparedSendTransaction) other;
        return Intrinsics.areEqual(this.safeOp, preparedSendTransaction.safeOp) && Intrinsics.areEqual(this.domain, preparedSendTransaction.domain) && Intrinsics.areEqual(this.hash, preparedSendTransaction.hash) && Intrinsics.areEqual(this.doSendTransactionParams, preparedSendTransaction.doSendTransactionParams);
    }

    @NotNull
    public final DoSendTransactionParams getDoSendTransactionParams() {
        return this.doSendTransactionParams;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    public final SafeOp getSafeOp() {
        return this.safeOp;
    }

    public int hashCode() {
        return (((((this.safeOp.hashCode() * 31) + this.domain.hashCode()) * 31) + this.hash.hashCode()) * 31) + this.doSendTransactionParams.hashCode();
    }

    public final void setDoSendTransactionParams(@NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "<set-?>");
        this.doSendTransactionParams = doSendTransactionParams;
    }

    public final void setDomain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domain = str;
    }

    public final void setHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hash = str;
    }

    public final void setSafeOp(@NotNull SafeOp safeOp) {
        Intrinsics.checkNotNullParameter(safeOp, "<set-?>");
        this.safeOp = safeOp;
    }

    @NotNull
    public String toString() {
        return "PreparedSendTransaction(safeOp=" + this.safeOp + ", domain=" + this.domain + ", hash=" + this.hash + ", doSendTransactionParams=" + this.doSendTransactionParams + ")";
    }
}
