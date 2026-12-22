package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\u000e\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000f\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J%\u0010\u0010\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Luniffi/yttrium/ExecuteDetails;", "", "initialTxnReceipt", "", "Luniffi/yttrium/TransactionReceipt;", "initialTxnHash", "Luniffi/yttrium/B256;", "(Ljava/lang/String;Ljava/lang/String;)V", "getInitialTxnHash", "()Ljava/lang/String;", "setInitialTxnHash", "(Ljava/lang/String;)V", "getInitialTxnReceipt", "setInitialTxnReceipt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ExecuteDetails {

    @NotNull
    private String initialTxnHash;

    @NotNull
    private String initialTxnReceipt;

    public ExecuteDetails(@NotNull String initialTxnReceipt, @NotNull String initialTxnHash) {
        Intrinsics.checkNotNullParameter(initialTxnReceipt, "initialTxnReceipt");
        Intrinsics.checkNotNullParameter(initialTxnHash, "initialTxnHash");
        this.initialTxnReceipt = initialTxnReceipt;
        this.initialTxnHash = initialTxnHash;
    }

    public static /* synthetic */ ExecuteDetails copy$default(ExecuteDetails executeDetails, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = executeDetails.initialTxnReceipt;
        }
        if ((i10 & 2) != 0) {
            str2 = executeDetails.initialTxnHash;
        }
        return executeDetails.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialTxnReceipt() {
        return this.initialTxnReceipt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInitialTxnHash() {
        return this.initialTxnHash;
    }

    @NotNull
    public final ExecuteDetails copy(@NotNull String initialTxnReceipt, @NotNull String initialTxnHash) {
        Intrinsics.checkNotNullParameter(initialTxnReceipt, "initialTxnReceipt");
        Intrinsics.checkNotNullParameter(initialTxnHash, "initialTxnHash");
        return new ExecuteDetails(initialTxnReceipt, initialTxnHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecuteDetails)) {
            return false;
        }
        ExecuteDetails executeDetails = (ExecuteDetails) other;
        return Intrinsics.areEqual(this.initialTxnReceipt, executeDetails.initialTxnReceipt) && Intrinsics.areEqual(this.initialTxnHash, executeDetails.initialTxnHash);
    }

    @NotNull
    public final String getInitialTxnHash() {
        return this.initialTxnHash;
    }

    @NotNull
    public final String getInitialTxnReceipt() {
        return this.initialTxnReceipt;
    }

    public int hashCode() {
        return (this.initialTxnReceipt.hashCode() * 31) + this.initialTxnHash.hashCode();
    }

    public final void setInitialTxnHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initialTxnHash = str;
    }

    public final void setInitialTxnReceipt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initialTxnReceipt = str;
    }

    @NotNull
    public String toString() {
        return "ExecuteDetails(initialTxnReceipt=" + this.initialTxnReceipt + ", initialTxnHash=" + this.initialTxnHash + ")";
    }
}
