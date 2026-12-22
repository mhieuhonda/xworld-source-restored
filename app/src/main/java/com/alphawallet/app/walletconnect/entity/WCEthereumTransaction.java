package com.alphawallet.app.walletconnect.entity;

import androidx.annotation.Keep;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u007f\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcom/alphawallet/app/walletconnect/entity/WCEthereumTransaction;", "", Constants.MessagePayloadKeys.FROM, "", "to", "nonce", "gasPrice", "maxFeePerGas", "maxPriorityFeePerGas", "gas", "gasLimit", "value", "data", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "getTo", "getNonce", "getGasPrice", "getMaxFeePerGas", "getMaxPriorityFeePerGas", "getGas", "getGasLimit", "getValue", "getData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WCEthereumTransaction {
    private final String data;

    @NotNull
    private final String from;
    private final String gas;
    private final String gasLimit;
    private final String gasPrice;
    private final String maxFeePerGas;
    private final String maxPriorityFeePerGas;
    private final String nonce;
    private final String to;
    private final String value;

    public WCEthereumTransaction(@NotNull String from, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.from = from;
        this.to = str;
        this.nonce = str2;
        this.gasPrice = str3;
        this.maxFeePerGas = str4;
        this.maxPriorityFeePerGas = str5;
        this.gas = str6;
        this.gasLimit = str7;
        this.value = str8;
        this.data = str9;
    }

    public static /* synthetic */ WCEthereumTransaction copy$default(WCEthereumTransaction wCEthereumTransaction, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wCEthereumTransaction.from;
        }
        if ((i10 & 2) != 0) {
            str2 = wCEthereumTransaction.to;
        }
        if ((i10 & 4) != 0) {
            str3 = wCEthereumTransaction.nonce;
        }
        if ((i10 & 8) != 0) {
            str4 = wCEthereumTransaction.gasPrice;
        }
        if ((i10 & 16) != 0) {
            str5 = wCEthereumTransaction.maxFeePerGas;
        }
        if ((i10 & 32) != 0) {
            str6 = wCEthereumTransaction.maxPriorityFeePerGas;
        }
        if ((i10 & 64) != 0) {
            str7 = wCEthereumTransaction.gas;
        }
        if ((i10 & 128) != 0) {
            str8 = wCEthereumTransaction.gasLimit;
        }
        if ((i10 & 256) != 0) {
            str9 = wCEthereumTransaction.value;
        }
        if ((i10 & 512) != 0) {
            str10 = wCEthereumTransaction.data;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return wCEthereumTransaction.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGasPrice() {
        return this.gasPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGas() {
        return this.gas;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGasLimit() {
        return this.gasLimit;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final WCEthereumTransaction copy(@NotNull String from, String to2, String nonce, String gasPrice, String maxFeePerGas, String maxPriorityFeePerGas, String gas, String gasLimit, String value, String data) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new WCEthereumTransaction(from, to2, nonce, gasPrice, maxFeePerGas, maxPriorityFeePerGas, gas, gasLimit, value, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WCEthereumTransaction)) {
            return false;
        }
        WCEthereumTransaction wCEthereumTransaction = (WCEthereumTransaction) other;
        return Intrinsics.areEqual(this.from, wCEthereumTransaction.from) && Intrinsics.areEqual(this.to, wCEthereumTransaction.to) && Intrinsics.areEqual(this.nonce, wCEthereumTransaction.nonce) && Intrinsics.areEqual(this.gasPrice, wCEthereumTransaction.gasPrice) && Intrinsics.areEqual(this.maxFeePerGas, wCEthereumTransaction.maxFeePerGas) && Intrinsics.areEqual(this.maxPriorityFeePerGas, wCEthereumTransaction.maxPriorityFeePerGas) && Intrinsics.areEqual(this.gas, wCEthereumTransaction.gas) && Intrinsics.areEqual(this.gasLimit, wCEthereumTransaction.gasLimit) && Intrinsics.areEqual(this.value, wCEthereumTransaction.value) && Intrinsics.areEqual(this.data, wCEthereumTransaction.data);
    }

    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    public final String getGas() {
        return this.gas;
    }

    public final String getGasLimit() {
        return this.gasLimit;
    }

    public final String getGasPrice() {
        return this.gasPrice;
    }

    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getTo() {
        return this.to;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.from.hashCode() * 31;
        String str = this.to;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nonce;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gasPrice;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.maxFeePerGas;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.maxPriorityFeePerGas;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gas;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.gasLimit;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.value;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.data;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WCEthereumTransaction(from=" + this.from + ", to=" + this.to + ", nonce=" + this.nonce + ", gasPrice=" + this.gasPrice + ", maxFeePerGas=" + this.maxFeePerGas + ", maxPriorityFeePerGas=" + this.maxPriorityFeePerGas + ", gas=" + this.gas + ", gasLimit=" + this.gasLimit + ", value=" + this.value + ", data=" + this.data + ')';
    }
}
