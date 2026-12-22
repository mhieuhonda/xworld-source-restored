package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/SignOutputObject;", "", "toSign", "Luniffi/yttrium/SignOutputToSign;", "signStep3Params", "Luniffi/yttrium/SignStep3Params;", "(Luniffi/yttrium/SignOutputToSign;Luniffi/yttrium/SignStep3Params;)V", "getSignStep3Params", "()Luniffi/yttrium/SignStep3Params;", "setSignStep3Params", "(Luniffi/yttrium/SignStep3Params;)V", "getToSign", "()Luniffi/yttrium/SignOutputToSign;", "setToSign", "(Luniffi/yttrium/SignOutputToSign;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SignOutputObject {

    @NotNull
    private SignStep3Params signStep3Params;

    @NotNull
    private SignOutputToSign toSign;

    public SignOutputObject(@NotNull SignOutputToSign toSign, @NotNull SignStep3Params signStep3Params) {
        Intrinsics.checkNotNullParameter(toSign, "toSign");
        Intrinsics.checkNotNullParameter(signStep3Params, "signStep3Params");
        this.toSign = toSign;
        this.signStep3Params = signStep3Params;
    }

    public static /* synthetic */ SignOutputObject copy$default(SignOutputObject signOutputObject, SignOutputToSign signOutputToSign, SignStep3Params signStep3Params, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            signOutputToSign = signOutputObject.toSign;
        }
        if ((i10 & 2) != 0) {
            signStep3Params = signOutputObject.signStep3Params;
        }
        return signOutputObject.copy(signOutputToSign, signStep3Params);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignOutputToSign getToSign() {
        return this.toSign;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignStep3Params getSignStep3Params() {
        return this.signStep3Params;
    }

    @NotNull
    public final SignOutputObject copy(@NotNull SignOutputToSign toSign, @NotNull SignStep3Params signStep3Params) {
        Intrinsics.checkNotNullParameter(toSign, "toSign");
        Intrinsics.checkNotNullParameter(signStep3Params, "signStep3Params");
        return new SignOutputObject(toSign, signStep3Params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignOutputObject)) {
            return false;
        }
        SignOutputObject signOutputObject = (SignOutputObject) other;
        return Intrinsics.areEqual(this.toSign, signOutputObject.toSign) && Intrinsics.areEqual(this.signStep3Params, signOutputObject.signStep3Params);
    }

    @NotNull
    public final SignStep3Params getSignStep3Params() {
        return this.signStep3Params;
    }

    @NotNull
    public final SignOutputToSign getToSign() {
        return this.toSign;
    }

    public int hashCode() {
        return (this.toSign.hashCode() * 31) + this.signStep3Params.hashCode();
    }

    public final void setSignStep3Params(@NotNull SignStep3Params signStep3Params) {
        Intrinsics.checkNotNullParameter(signStep3Params, "<set-?>");
        this.signStep3Params = signStep3Params;
    }

    public final void setToSign(@NotNull SignOutputToSign signOutputToSign) {
        Intrinsics.checkNotNullParameter(signOutputToSign, "<set-?>");
        this.toSign = signOutputToSign;
    }

    @NotNull
    public String toString() {
        return "SignOutputObject(toSign=" + this.toSign + ", signStep3Params=" + this.signStep3Params + ")";
    }
}
