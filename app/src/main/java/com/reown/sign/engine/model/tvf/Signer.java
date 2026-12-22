package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.XRPLSignTransactionFor$Signer, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\t¨\u0006\u001e"}, d2 = {"com/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer", "", "", "Account", "SigningPubKey", "TxnSignature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$Signer;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAccount", "b", "getSigningPubKey", "c", "getTxnSignature", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Signer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String Account;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String SigningPubKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String TxnSignature;

    public Signer(String str, String str2, String str3) {
        this.Account = str;
        this.SigningPubKey = str2;
        this.TxnSignature = str3;
    }

    public static /* synthetic */ Signer copy$default(Signer signer, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signer.Account;
        }
        if ((i10 & 2) != 0) {
            str2 = signer.SigningPubKey;
        }
        if ((i10 & 4) != 0) {
            str3 = signer.TxnSignature;
        }
        return signer.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccount() {
        return this.Account;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSigningPubKey() {
        return this.SigningPubKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTxnSignature() {
        return this.TxnSignature;
    }

    @NotNull
    public final Signer copy(String Account, String SigningPubKey, String TxnSignature) {
        return new Signer(Account, SigningPubKey, TxnSignature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Signer)) {
            return false;
        }
        Signer signer = (Signer) other;
        return Intrinsics.areEqual(this.Account, signer.Account) && Intrinsics.areEqual(this.SigningPubKey, signer.SigningPubKey) && Intrinsics.areEqual(this.TxnSignature, signer.TxnSignature);
    }

    public final String getAccount() {
        return this.Account;
    }

    public final String getSigningPubKey() {
        return this.SigningPubKey;
    }

    public final String getTxnSignature() {
        return this.TxnSignature;
    }

    public int hashCode() {
        String str = this.Account;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.SigningPubKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.TxnSignature;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Signer(Account=" + this.Account + ", SigningPubKey=" + this.SigningPubKey + ", TxnSignature=" + this.TxnSignature + ")";
    }
}
