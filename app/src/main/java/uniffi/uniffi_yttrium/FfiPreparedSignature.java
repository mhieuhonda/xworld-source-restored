package uniffi.uniffi_yttrium;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Luniffi/uniffi_yttrium/FfiPreparedSignature;", "", "messageHash", "", "(Ljava/lang/String;)V", "getMessageHash", "()Ljava/lang/String;", "setMessageHash", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FfiPreparedSignature {

    @NotNull
    private String messageHash;

    public FfiPreparedSignature(@NotNull String messageHash) {
        Intrinsics.checkNotNullParameter(messageHash, "messageHash");
        this.messageHash = messageHash;
    }

    public static /* synthetic */ FfiPreparedSignature copy$default(FfiPreparedSignature ffiPreparedSignature, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ffiPreparedSignature.messageHash;
        }
        return ffiPreparedSignature.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageHash() {
        return this.messageHash;
    }

    @NotNull
    public final FfiPreparedSignature copy(@NotNull String messageHash) {
        Intrinsics.checkNotNullParameter(messageHash, "messageHash");
        return new FfiPreparedSignature(messageHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FfiPreparedSignature) && Intrinsics.areEqual(this.messageHash, ((FfiPreparedSignature) other).messageHash);
    }

    @NotNull
    public final String getMessageHash() {
        return this.messageHash;
    }

    public int hashCode() {
        return this.messageHash.hashCode();
    }

    public final void setMessageHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.messageHash = str;
    }

    @NotNull
    public String toString() {
        return "FfiPreparedSignature(messageHash=" + this.messageHash + ")";
    }
}
