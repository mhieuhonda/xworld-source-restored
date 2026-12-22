package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0014\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\r\u0010\u0015\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Luniffi/yttrium/DoSendTransactionParams;", "", "userOp", "Luniffi/yttrium/UserOperationV07;", "validAfter", "", "Luniffi/yttrium/U48;", "validUntil", "(Luniffi/yttrium/UserOperationV07;Ljava/lang/String;Ljava/lang/String;)V", "getUserOp", "()Luniffi/yttrium/UserOperationV07;", "setUserOp", "(Luniffi/yttrium/UserOperationV07;)V", "getValidAfter", "()Ljava/lang/String;", "setValidAfter", "(Ljava/lang/String;)V", "getValidUntil", "setValidUntil", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DoSendTransactionParams {

    @NotNull
    private UserOperationV07 userOp;

    @NotNull
    private String validAfter;

    @NotNull
    private String validUntil;

    public DoSendTransactionParams(@NotNull UserOperationV07 userOp, @NotNull String validAfter, @NotNull String validUntil) {
        Intrinsics.checkNotNullParameter(userOp, "userOp");
        Intrinsics.checkNotNullParameter(validAfter, "validAfter");
        Intrinsics.checkNotNullParameter(validUntil, "validUntil");
        this.userOp = userOp;
        this.validAfter = validAfter;
        this.validUntil = validUntil;
    }

    public static /* synthetic */ DoSendTransactionParams copy$default(DoSendTransactionParams doSendTransactionParams, UserOperationV07 userOperationV07, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            userOperationV07 = doSendTransactionParams.userOp;
        }
        if ((i10 & 2) != 0) {
            str = doSendTransactionParams.validAfter;
        }
        if ((i10 & 4) != 0) {
            str2 = doSendTransactionParams.validUntil;
        }
        return doSendTransactionParams.copy(userOperationV07, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserOperationV07 getUserOp() {
        return this.userOp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValidAfter() {
        return this.validAfter;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidUntil() {
        return this.validUntil;
    }

    @NotNull
    public final DoSendTransactionParams copy(@NotNull UserOperationV07 userOp, @NotNull String validAfter, @NotNull String validUntil) {
        Intrinsics.checkNotNullParameter(userOp, "userOp");
        Intrinsics.checkNotNullParameter(validAfter, "validAfter");
        Intrinsics.checkNotNullParameter(validUntil, "validUntil");
        return new DoSendTransactionParams(userOp, validAfter, validUntil);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoSendTransactionParams)) {
            return false;
        }
        DoSendTransactionParams doSendTransactionParams = (DoSendTransactionParams) other;
        return Intrinsics.areEqual(this.userOp, doSendTransactionParams.userOp) && Intrinsics.areEqual(this.validAfter, doSendTransactionParams.validAfter) && Intrinsics.areEqual(this.validUntil, doSendTransactionParams.validUntil);
    }

    @NotNull
    public final UserOperationV07 getUserOp() {
        return this.userOp;
    }

    @NotNull
    public final String getValidAfter() {
        return this.validAfter;
    }

    @NotNull
    public final String getValidUntil() {
        return this.validUntil;
    }

    public int hashCode() {
        return (((this.userOp.hashCode() * 31) + this.validAfter.hashCode()) * 31) + this.validUntil.hashCode();
    }

    public final void setUserOp(@NotNull UserOperationV07 userOperationV07) {
        Intrinsics.checkNotNullParameter(userOperationV07, "<set-?>");
        this.userOp = userOperationV07;
    }

    public final void setValidAfter(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validAfter = str;
    }

    public final void setValidUntil(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validUntil = str;
    }

    @NotNull
    public String toString() {
        return "DoSendTransactionParams(userOp=" + this.userOp + ", validAfter=" + this.validAfter + ", validUntil=" + this.validUntil + ")";
    }
}
