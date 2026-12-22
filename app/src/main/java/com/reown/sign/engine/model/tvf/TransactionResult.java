package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJP\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\u000e¨\u0006-"}, d2 = {"Lcom/reown/sign/engine/model/tvf/TransactionResult;", "", "", "txID", "", "signature", "Lcom/reown/sign/engine/model/tvf/RawData;", "raw_data", "", TJAdUnitConstants.String.VISIBLE, "raw_data_hex", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/reown/sign/engine/model/tvf/RawData;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/reown/sign/engine/model/tvf/RawData;", "component4", "()Ljava/lang/Boolean;", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/reown/sign/engine/model/tvf/RawData;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/TransactionResult;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTxID", "b", "Ljava/util/List;", "getSignature", "c", "Lcom/reown/sign/engine/model/tvf/RawData;", "getRaw_data", "d", "Ljava/lang/Boolean;", "getVisible", "e", "getRaw_data_hex", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TransactionResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String txID;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final List signature;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final RawData raw_data;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean visible;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final String raw_data_hex;

    public TransactionResult(@NotNull String txID, List<String> list, RawData rawData, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(txID, "txID");
        this.txID = txID;
        this.signature = list;
        this.raw_data = rawData;
        this.visible = bool;
        this.raw_data_hex = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionResult copy$default(TransactionResult transactionResult, String str, List list, RawData rawData, Boolean bool, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transactionResult.txID;
        }
        if ((i10 & 2) != 0) {
            list = transactionResult.signature;
        }
        if ((i10 & 4) != 0) {
            rawData = transactionResult.raw_data;
        }
        if ((i10 & 8) != 0) {
            bool = transactionResult.visible;
        }
        if ((i10 & 16) != 0) {
            str2 = transactionResult.raw_data_hex;
        }
        String str3 = str2;
        RawData rawData2 = rawData;
        return transactionResult.copy(str, list, rawData2, bool, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxID() {
        return this.txID;
    }

    public final List<String> component2() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RawData getRaw_data() {
        return this.raw_data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRaw_data_hex() {
        return this.raw_data_hex;
    }

    @NotNull
    public final TransactionResult copy(@NotNull String txID, List<String> signature, RawData raw_data, Boolean visible, String raw_data_hex) {
        Intrinsics.checkNotNullParameter(txID, "txID");
        return new TransactionResult(txID, signature, raw_data, visible, raw_data_hex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionResult)) {
            return false;
        }
        TransactionResult transactionResult = (TransactionResult) other;
        return Intrinsics.areEqual(this.txID, transactionResult.txID) && Intrinsics.areEqual(this.signature, transactionResult.signature) && Intrinsics.areEqual(this.raw_data, transactionResult.raw_data) && Intrinsics.areEqual(this.visible, transactionResult.visible) && Intrinsics.areEqual(this.raw_data_hex, transactionResult.raw_data_hex);
    }

    public final RawData getRaw_data() {
        return this.raw_data;
    }

    public final String getRaw_data_hex() {
        return this.raw_data_hex;
    }

    public final List<String> getSignature() {
        return this.signature;
    }

    @NotNull
    public final String getTxID() {
        return this.txID;
    }

    public final Boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        int iHashCode = this.txID.hashCode() * 31;
        List list = this.signature;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RawData rawData = this.raw_data;
        int iHashCode3 = (iHashCode2 + (rawData == null ? 0 : rawData.hashCode())) * 31;
        Boolean bool = this.visible;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.raw_data_hex;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TransactionResult(txID=" + this.txID + ", signature=" + this.signature + ", raw_data=" + this.raw_data + ", visible=" + this.visible + ", raw_data_hex=" + this.raw_data_hex + ")";
    }
}
