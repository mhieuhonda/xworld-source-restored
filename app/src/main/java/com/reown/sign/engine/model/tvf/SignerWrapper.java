package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.XRPLSignTransactionFor$SignerWrapper, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"com/reown/sign/engine/model/tvf/XRPLSignTransactionFor$SignerWrapper", "", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;", "Signer", "<init>", "(Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;)V", "component1", "()Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$SignerWrapper;", "copy", "(Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;)Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$SignerWrapper;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;", "getSigner", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SignerWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Signer Signer;

    public SignerWrapper(Signer signer) {
        this.Signer = signer;
    }

    public static /* synthetic */ SignerWrapper copy$default(SignerWrapper signerWrapper, Signer signer, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            signer = signerWrapper.Signer;
        }
        return signerWrapper.copy(signer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Signer getSigner() {
        return this.Signer;
    }

    @NotNull
    public final SignerWrapper copy(Signer Signer) {
        return new SignerWrapper(Signer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SignerWrapper) && Intrinsics.areEqual(this.Signer, ((SignerWrapper) other).Signer);
    }

    public final Signer getSigner() {
        return this.Signer;
    }

    public int hashCode() {
        Signer signer = this.Signer;
        if (signer == null) {
            return 0;
        }
        return signer.hashCode();
    }

    @NotNull
    public String toString() {
        return "SignerWrapper(Signer=" + this.Signer + ")";
    }
}
