package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Luniffi/yttrium/PrepareResponseError;", "", "error", "Luniffi/yttrium/BridgingError;", "reason", "", "(Luniffi/yttrium/BridgingError;Ljava/lang/String;)V", "getError", "()Luniffi/yttrium/BridgingError;", "setError", "(Luniffi/yttrium/BridgingError;)V", "getReason", "()Ljava/lang/String;", "setReason", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PrepareResponseError {

    @NotNull
    private BridgingError error;

    @NotNull
    private String reason;

    public PrepareResponseError(@NotNull BridgingError error, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.error = error;
        this.reason = reason;
    }

    public static /* synthetic */ PrepareResponseError copy$default(PrepareResponseError prepareResponseError, BridgingError bridgingError, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bridgingError = prepareResponseError.error;
        }
        if ((i10 & 2) != 0) {
            str = prepareResponseError.reason;
        }
        return prepareResponseError.copy(bridgingError, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BridgingError getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final PrepareResponseError copy(@NotNull BridgingError error, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new PrepareResponseError(error, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareResponseError)) {
            return false;
        }
        PrepareResponseError prepareResponseError = (PrepareResponseError) other;
        return this.error == prepareResponseError.error && Intrinsics.areEqual(this.reason, prepareResponseError.reason);
    }

    @NotNull
    public final BridgingError getError() {
        return this.error;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (this.error.hashCode() * 31) + this.reason.hashCode();
    }

    public final void setError(@NotNull BridgingError bridgingError) {
        Intrinsics.checkNotNullParameter(bridgingError, "<set-?>");
        this.error = bridgingError;
    }

    public final void setReason(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reason = str;
    }

    @NotNull
    public String toString() {
        return "PrepareResponseError(error=" + this.error + ", reason=" + this.reason + ")";
    }
}
