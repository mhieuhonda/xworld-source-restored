package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\u0010\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/SignStep3Params;", "", "signature", "", "Luniffi/yttrium/Bytes;", "doSendTransactionParams", "Luniffi/yttrium/DoSendTransactionParams;", "(Ljava/lang/String;Luniffi/yttrium/DoSendTransactionParams;)V", "getDoSendTransactionParams", "()Luniffi/yttrium/DoSendTransactionParams;", "setDoSendTransactionParams", "(Luniffi/yttrium/DoSendTransactionParams;)V", "getSignature", "()Ljava/lang/String;", "setSignature", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SignStep3Params {

    @NotNull
    private DoSendTransactionParams doSendTransactionParams;

    @NotNull
    private String signature;

    public SignStep3Params(@NotNull String signature, @NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "doSendTransactionParams");
        this.signature = signature;
        this.doSendTransactionParams = doSendTransactionParams;
    }

    public static /* synthetic */ SignStep3Params copy$default(SignStep3Params signStep3Params, String str, DoSendTransactionParams doSendTransactionParams, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signStep3Params.signature;
        }
        if ((i10 & 2) != 0) {
            doSendTransactionParams = signStep3Params.doSendTransactionParams;
        }
        return signStep3Params.copy(str, doSendTransactionParams);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DoSendTransactionParams getDoSendTransactionParams() {
        return this.doSendTransactionParams;
    }

    @NotNull
    public final SignStep3Params copy(@NotNull String signature, @NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "doSendTransactionParams");
        return new SignStep3Params(signature, doSendTransactionParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignStep3Params)) {
            return false;
        }
        SignStep3Params signStep3Params = (SignStep3Params) other;
        return Intrinsics.areEqual(this.signature, signStep3Params.signature) && Intrinsics.areEqual(this.doSendTransactionParams, signStep3Params.doSendTransactionParams);
    }

    @NotNull
    public final DoSendTransactionParams getDoSendTransactionParams() {
        return this.doSendTransactionParams;
    }

    @NotNull
    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return (this.signature.hashCode() * 31) + this.doSendTransactionParams.hashCode();
    }

    public final void setDoSendTransactionParams(@NotNull DoSendTransactionParams doSendTransactionParams) {
        Intrinsics.checkNotNullParameter(doSendTransactionParams, "<set-?>");
        this.doSendTransactionParams = doSendTransactionParams;
    }

    public final void setSignature(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signature = str;
    }

    @NotNull
    public String toString() {
        return "SignStep3Params(signature=" + this.signature + ", doSendTransactionParams=" + this.doSendTransactionParams + ")";
    }
}
