package com.alphawallet.app.ui;

import androidx.annotation.Keep;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0084\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013¨\u00065"}, d2 = {"Lcom/alphawallet/app/ui/SignTranscationData;", "", Constants.MessagePayloadKeys.FROM, "", "to", "nonce", "", "gasPrice", "Ljava/math/BigInteger;", "gas", "value", "chainId", "data", "url", "tractId", "rpcUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "getTo", "getNonce", "()J", "getGasPrice", "()Ljava/math/BigInteger;", "getGas", "getValue", "getChainId", "getData", "getUrl", "getTractId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRpcUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/alphawallet/app/ui/SignTranscationData;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SignTranscationData {

    @SerializedName("chainId")
    private final long chainId;

    @SerializedName("data")
    @NotNull
    private final String data;

    @SerializedName(Constants.MessagePayloadKeys.FROM)
    private final String from;

    @SerializedName("gas")
    @NotNull
    private final BigInteger gas;

    @SerializedName("gasPrice")
    @NotNull
    private final BigInteger gasPrice;

    @SerializedName("nonce")
    private final long nonce;

    @SerializedName("rpc_url")
    private final String rpcUrl;

    @SerializedName("to")
    private final String to;

    @SerializedName("tract_id")
    private final Long tractId;

    @SerializedName("url")
    @NotNull
    private final String url;

    @SerializedName("value")
    @NotNull
    private final BigInteger value;

    public SignTranscationData(String str, String str2, long j10, @NotNull BigInteger gasPrice, @NotNull BigInteger gas, @NotNull BigInteger value, long j11, @NotNull String data, @NotNull String url, Long l10, String str3) {
        Intrinsics.checkNotNullParameter(gasPrice, "gasPrice");
        Intrinsics.checkNotNullParameter(gas, "gas");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(url, "url");
        this.from = str;
        this.to = str2;
        this.nonce = j10;
        this.gasPrice = gasPrice;
        this.gas = gas;
        this.value = value;
        this.chainId = j11;
        this.data = data;
        this.url = url;
        this.tractId = l10;
        this.rpcUrl = str3;
    }

    public static /* synthetic */ SignTranscationData copy$default(SignTranscationData signTranscationData, String str, String str2, long j10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, long j11, String str3, String str4, Long l10, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signTranscationData.from;
        }
        return signTranscationData.copy(str, (i10 & 2) != 0 ? signTranscationData.to : str2, (i10 & 4) != 0 ? signTranscationData.nonce : j10, (i10 & 8) != 0 ? signTranscationData.gasPrice : bigInteger, (i10 & 16) != 0 ? signTranscationData.gas : bigInteger2, (i10 & 32) != 0 ? signTranscationData.value : bigInteger3, (i10 & 64) != 0 ? signTranscationData.chainId : j11, (i10 & 128) != 0 ? signTranscationData.data : str3, (i10 & 256) != 0 ? signTranscationData.url : str4, (i10 & 512) != 0 ? signTranscationData.tractId : l10, (i10 & 1024) != 0 ? signTranscationData.rpcUrl : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getTractId() {
        return this.tractId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRpcUrl() {
        return this.rpcUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BigInteger getGasPrice() {
        return this.gasPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BigInteger getGas() {
        return this.gas;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BigInteger getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getChainId() {
        return this.chainId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final SignTranscationData copy(String from, String to2, long nonce, @NotNull BigInteger gasPrice, @NotNull BigInteger gas, @NotNull BigInteger value, long chainId, @NotNull String data, @NotNull String url, Long tractId, String rpcUrl) {
        Intrinsics.checkNotNullParameter(gasPrice, "gasPrice");
        Intrinsics.checkNotNullParameter(gas, "gas");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(url, "url");
        return new SignTranscationData(from, to2, nonce, gasPrice, gas, value, chainId, data, url, tractId, rpcUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignTranscationData)) {
            return false;
        }
        SignTranscationData signTranscationData = (SignTranscationData) other;
        return Intrinsics.areEqual(this.from, signTranscationData.from) && Intrinsics.areEqual(this.to, signTranscationData.to) && this.nonce == signTranscationData.nonce && Intrinsics.areEqual(this.gasPrice, signTranscationData.gasPrice) && Intrinsics.areEqual(this.gas, signTranscationData.gas) && Intrinsics.areEqual(this.value, signTranscationData.value) && this.chainId == signTranscationData.chainId && Intrinsics.areEqual(this.data, signTranscationData.data) && Intrinsics.areEqual(this.url, signTranscationData.url) && Intrinsics.areEqual(this.tractId, signTranscationData.tractId) && Intrinsics.areEqual(this.rpcUrl, signTranscationData.rpcUrl);
    }

    public final long getChainId() {
        return this.chainId;
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    public final String getFrom() {
        return this.from;
    }

    @NotNull
    public final BigInteger getGas() {
        return this.gas;
    }

    @NotNull
    public final BigInteger getGasPrice() {
        return this.gasPrice;
    }

    public final long getNonce() {
        return this.nonce;
    }

    public final String getRpcUrl() {
        return this.rpcUrl;
    }

    public final String getTo() {
        return this.to;
    }

    public final Long getTractId() {
        return this.tractId;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final BigInteger getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.from;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.to;
        int iHashCode2 = (((((((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + a2.k.a(this.nonce)) * 31) + this.gasPrice.hashCode()) * 31) + this.gas.hashCode()) * 31) + this.value.hashCode()) * 31) + a2.k.a(this.chainId)) * 31) + this.data.hashCode()) * 31) + this.url.hashCode()) * 31;
        Long l10 = this.tractId;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.rpcUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignTranscationData(from=" + this.from + ", to=" + this.to + ", nonce=" + this.nonce + ", gasPrice=" + this.gasPrice + ", gas=" + this.gas + ", value=" + this.value + ", chainId=" + this.chainId + ", data=" + this.data + ", url=" + this.url + ", tractId=" + this.tractId + ", rpcUrl=" + this.rpcUrl + ')';
    }
}
