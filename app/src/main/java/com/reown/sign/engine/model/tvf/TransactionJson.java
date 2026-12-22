package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.XRPLSignTransactionFor$TransactionJson, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0098\u0001\u0010\"\u001a\u00020!2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b;\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010\u001aR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u0010-\u001a\u0004\bB\u0010\u0014R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010-\u001a\u0004\bD\u0010\u0014¨\u0006E"}, d2 = {"com/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson", "", "", "Account", "TransactionType", "Amount", "Destination", "Fee", "", "Flags", "LastLedgerSequence", "Sequence", "", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$SignerWrapper;", "Signers", "SigningPubKey", "hash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Long;", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/XRPLSignTransactionFor$TransactionJson;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAccount", "b", "getTransactionType", "c", "getAmount", "d", "getDestination", "e", "getFee", "f", "Ljava/lang/Long;", "getFlags", "g", "getLastLedgerSequence", "h", "getSequence", "i", "Ljava/util/List;", "getSigners", "j", "getSigningPubKey", "k", "getHash", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TransactionJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String Account;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String TransactionType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String Amount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final String Destination;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final String Fee;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long Flags;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long LastLedgerSequence;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long Sequence;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public final List Signers;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    public final String SigningPubKey;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    public final String hash;

    public TransactionJson(String str, String str2, String str3, String str4, String str5, Long l10, Long l11, Long l12, List<SignerWrapper> list, String str6, @NotNull String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.Account = str;
        this.TransactionType = str2;
        this.Amount = str3;
        this.Destination = str4;
        this.Fee = str5;
        this.Flags = l10;
        this.LastLedgerSequence = l11;
        this.Sequence = l12;
        this.Signers = list;
        this.SigningPubKey = str6;
        this.hash = hash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionJson copy$default(TransactionJson transactionJson, String str, String str2, String str3, String str4, String str5, Long l10, Long l11, Long l12, List list, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transactionJson.Account;
        }
        if ((i10 & 2) != 0) {
            str2 = transactionJson.TransactionType;
        }
        if ((i10 & 4) != 0) {
            str3 = transactionJson.Amount;
        }
        if ((i10 & 8) != 0) {
            str4 = transactionJson.Destination;
        }
        if ((i10 & 16) != 0) {
            str5 = transactionJson.Fee;
        }
        if ((i10 & 32) != 0) {
            l10 = transactionJson.Flags;
        }
        if ((i10 & 64) != 0) {
            l11 = transactionJson.LastLedgerSequence;
        }
        if ((i10 & 128) != 0) {
            l12 = transactionJson.Sequence;
        }
        if ((i10 & 256) != 0) {
            list = transactionJson.Signers;
        }
        if ((i10 & 512) != 0) {
            str6 = transactionJson.SigningPubKey;
        }
        if ((i10 & 1024) != 0) {
            str7 = transactionJson.hash;
        }
        String str8 = str6;
        String str9 = str7;
        Long l13 = l12;
        List list2 = list;
        Long l14 = l10;
        Long l15 = l11;
        String str10 = str5;
        String str11 = str3;
        return transactionJson.copy(str, str2, str11, str4, str10, l14, l15, l13, list2, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccount() {
        return this.Account;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSigningPubKey() {
        return this.SigningPubKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransactionType() {
        return this.TransactionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.Amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDestination() {
        return this.Destination;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFee() {
        return this.Fee;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getFlags() {
        return this.Flags;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getLastLedgerSequence() {
        return this.LastLedgerSequence;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getSequence() {
        return this.Sequence;
    }

    public final List<SignerWrapper> component9() {
        return this.Signers;
    }

    @NotNull
    public final TransactionJson copy(String Account, String TransactionType, String Amount, String Destination, String Fee, Long Flags, Long LastLedgerSequence, Long Sequence, List<SignerWrapper> Signers, String SigningPubKey, @NotNull String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        return new TransactionJson(Account, TransactionType, Amount, Destination, Fee, Flags, LastLedgerSequence, Sequence, Signers, SigningPubKey, hash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionJson)) {
            return false;
        }
        TransactionJson transactionJson = (TransactionJson) other;
        return Intrinsics.areEqual(this.Account, transactionJson.Account) && Intrinsics.areEqual(this.TransactionType, transactionJson.TransactionType) && Intrinsics.areEqual(this.Amount, transactionJson.Amount) && Intrinsics.areEqual(this.Destination, transactionJson.Destination) && Intrinsics.areEqual(this.Fee, transactionJson.Fee) && Intrinsics.areEqual(this.Flags, transactionJson.Flags) && Intrinsics.areEqual(this.LastLedgerSequence, transactionJson.LastLedgerSequence) && Intrinsics.areEqual(this.Sequence, transactionJson.Sequence) && Intrinsics.areEqual(this.Signers, transactionJson.Signers) && Intrinsics.areEqual(this.SigningPubKey, transactionJson.SigningPubKey) && Intrinsics.areEqual(this.hash, transactionJson.hash);
    }

    public final String getAccount() {
        return this.Account;
    }

    public final String getAmount() {
        return this.Amount;
    }

    public final String getDestination() {
        return this.Destination;
    }

    public final String getFee() {
        return this.Fee;
    }

    public final Long getFlags() {
        return this.Flags;
    }

    @NotNull
    public final String getHash() {
        return this.hash;
    }

    public final Long getLastLedgerSequence() {
        return this.LastLedgerSequence;
    }

    public final Long getSequence() {
        return this.Sequence;
    }

    public final List<SignerWrapper> getSigners() {
        return this.Signers;
    }

    public final String getSigningPubKey() {
        return this.SigningPubKey;
    }

    public final String getTransactionType() {
        return this.TransactionType;
    }

    public int hashCode() {
        String str = this.Account;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.TransactionType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Amount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.Destination;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.Fee;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l10 = this.Flags;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.LastLedgerSequence;
        int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.Sequence;
        int iHashCode8 = (iHashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
        List list = this.Signers;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.SigningPubKey;
        return ((iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.hash.hashCode();
    }

    @NotNull
    public String toString() {
        return "TransactionJson(Account=" + this.Account + ", TransactionType=" + this.TransactionType + ", Amount=" + this.Amount + ", Destination=" + this.Destination + ", Fee=" + this.Fee + ", Flags=" + this.Flags + ", LastLedgerSequence=" + this.LastLedgerSequence + ", Sequence=" + this.Sequence + ", Signers=" + this.Signers + ", SigningPubKey=" + this.SigningPubKey + ", hash=" + this.hash + ")";
    }
}
