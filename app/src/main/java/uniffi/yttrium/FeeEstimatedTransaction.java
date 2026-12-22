package uniffi.yttrium;

import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005\u0012\n\u0010\u0006\u001a\u00060\u0003j\u0002`\u0005\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\b\u0012\n\u0010\t\u001a\u00060\u0003j\u0002`\n\u0012\n\u0010\u000b\u001a\u00060\u0003j\u0002`\f\u0012\n\u0010\r\u001a\u00060\u0003j\u0002`\f\u0012\n\u0010\u000e\u001a\u00060\u0003j\u0002`\u000f\u0012\n\u0010\u0010\u001a\u00060\u0003j\u0002`\u000f¢\u0006\u0002\u0010\u0011J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\r\u0010'\u001a\u00060\u0003j\u0002`\u0005HÆ\u0003J\r\u0010(\u001a\u00060\u0003j\u0002`\u0005HÆ\u0003J\r\u0010)\u001a\u00060\u0003j\u0002`\bHÆ\u0003J\r\u0010*\u001a\u00060\u0003j\u0002`\nHÆ\u0003J\r\u0010+\u001a\u00060\u0003j\u0002`\fHÆ\u0003J\r\u0010,\u001a\u00060\u0003j\u0002`\fHÆ\u0003J\r\u0010-\u001a\u00060\u0003j\u0002`\u000fHÆ\u0003J\r\u0010.\u001a\u00060\u0003j\u0002`\u000fHÆ\u0003J\u0083\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0003j\u0002`\u00052\f\b\u0002\u0010\u0006\u001a\u00060\u0003j\u0002`\u00052\f\b\u0002\u0010\u0007\u001a\u00060\u0003j\u0002`\b2\f\b\u0002\u0010\t\u001a\u00060\u0003j\u0002`\n2\f\b\u0002\u0010\u000b\u001a\u00060\u0003j\u0002`\f2\f\b\u0002\u0010\r\u001a\u00060\u0003j\u0002`\f2\f\b\u0002\u0010\u000e\u001a\u00060\u0003j\u0002`\u000f2\f\b\u0002\u0010\u0010\u001a\u00060\u0003j\u0002`\u000fHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u000b\u001a\u00060\u0003j\u0002`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\t\u001a\u00060\u0003j\u0002`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001e\u0010\u000e\u001a\u00060\u0003j\u0002`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001e\u0010\u0010\u001a\u00060\u0003j\u0002`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001e\u0010\r\u001a\u00060\u0003j\u0002`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001e\u0010\u0006\u001a\u00060\u0003j\u0002`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001e\u0010\u0007\u001a\u00060\u0003j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015¨\u00067"}, d2 = {"Luniffi/yttrium/FeeEstimatedTransaction;", "", "chainId", "", Constants.MessagePayloadKeys.FROM, "Luniffi/yttrium/Address;", "to", "value", "Luniffi/yttrium/U256;", "input", "Luniffi/yttrium/Bytes;", "gasLimit", "Luniffi/yttrium/U64;", "nonce", "maxFeePerGas", "Luniffi/yttrium/U128;", "maxPriorityFeePerGas", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChainId", "()Ljava/lang/String;", "setChainId", "(Ljava/lang/String;)V", "getFrom", "setFrom", "getGasLimit", "setGasLimit", "getInput", "setInput", "getMaxFeePerGas", "setMaxFeePerGas", "getMaxPriorityFeePerGas", "setMaxPriorityFeePerGas", "getNonce", "setNonce", "getTo", "setTo", "getValue", "setValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FeeEstimatedTransaction {

    @NotNull
    private String chainId;

    @NotNull
    private String from;

    @NotNull
    private String gasLimit;

    @NotNull
    private String input;

    @NotNull
    private String maxFeePerGas;

    @NotNull
    private String maxPriorityFeePerGas;

    @NotNull
    private String nonce;

    @NotNull
    private String to;

    @NotNull
    private String value;

    public FeeEstimatedTransaction(@NotNull String chainId, @NotNull String from, @NotNull String to2, @NotNull String value, @NotNull String input, @NotNull String gasLimit, @NotNull String nonce, @NotNull String maxFeePerGas, @NotNull String maxPriorityFeePerGas) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(gasLimit, "gasLimit");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        this.chainId = chainId;
        this.from = from;
        this.to = to2;
        this.value = value;
        this.input = input;
        this.gasLimit = gasLimit;
        this.nonce = nonce;
        this.maxFeePerGas = maxFeePerGas;
        this.maxPriorityFeePerGas = maxPriorityFeePerGas;
    }

    public static /* synthetic */ FeeEstimatedTransaction copy$default(FeeEstimatedTransaction feeEstimatedTransaction, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = feeEstimatedTransaction.chainId;
        }
        if ((i10 & 2) != 0) {
            str2 = feeEstimatedTransaction.from;
        }
        if ((i10 & 4) != 0) {
            str3 = feeEstimatedTransaction.to;
        }
        if ((i10 & 8) != 0) {
            str4 = feeEstimatedTransaction.value;
        }
        if ((i10 & 16) != 0) {
            str5 = feeEstimatedTransaction.input;
        }
        if ((i10 & 32) != 0) {
            str6 = feeEstimatedTransaction.gasLimit;
        }
        if ((i10 & 64) != 0) {
            str7 = feeEstimatedTransaction.nonce;
        }
        if ((i10 & 128) != 0) {
            str8 = feeEstimatedTransaction.maxFeePerGas;
        }
        if ((i10 & 256) != 0) {
            str9 = feeEstimatedTransaction.maxPriorityFeePerGas;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return feeEstimatedTransaction.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChainId() {
        return this.chainId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGasLimit() {
        return this.gasLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    @NotNull
    public final FeeEstimatedTransaction copy(@NotNull String chainId, @NotNull String from, @NotNull String to2, @NotNull String value, @NotNull String input, @NotNull String gasLimit, @NotNull String nonce, @NotNull String maxFeePerGas, @NotNull String maxPriorityFeePerGas) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(gasLimit, "gasLimit");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        return new FeeEstimatedTransaction(chainId, from, to2, value, input, gasLimit, nonce, maxFeePerGas, maxPriorityFeePerGas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeEstimatedTransaction)) {
            return false;
        }
        FeeEstimatedTransaction feeEstimatedTransaction = (FeeEstimatedTransaction) other;
        return Intrinsics.areEqual(this.chainId, feeEstimatedTransaction.chainId) && Intrinsics.areEqual(this.from, feeEstimatedTransaction.from) && Intrinsics.areEqual(this.to, feeEstimatedTransaction.to) && Intrinsics.areEqual(this.value, feeEstimatedTransaction.value) && Intrinsics.areEqual(this.input, feeEstimatedTransaction.input) && Intrinsics.areEqual(this.gasLimit, feeEstimatedTransaction.gasLimit) && Intrinsics.areEqual(this.nonce, feeEstimatedTransaction.nonce) && Intrinsics.areEqual(this.maxFeePerGas, feeEstimatedTransaction.maxFeePerGas) && Intrinsics.areEqual(this.maxPriorityFeePerGas, feeEstimatedTransaction.maxPriorityFeePerGas);
    }

    @NotNull
    public final String getChainId() {
        return this.chainId;
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    @NotNull
    public final String getGasLimit() {
        return this.gasLimit;
    }

    @NotNull
    public final String getInput() {
        return this.input;
    }

    @NotNull
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    @NotNull
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final String getTo() {
        return this.to;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((((((((((((this.chainId.hashCode() * 31) + this.from.hashCode()) * 31) + this.to.hashCode()) * 31) + this.value.hashCode()) * 31) + this.input.hashCode()) * 31) + this.gasLimit.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.maxFeePerGas.hashCode()) * 31) + this.maxPriorityFeePerGas.hashCode();
    }

    public final void setChainId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chainId = str;
    }

    public final void setFrom(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    public final void setGasLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gasLimit = str;
    }

    public final void setInput(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.input = str;
    }

    public final void setMaxFeePerGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxFeePerGas = str;
    }

    public final void setMaxPriorityFeePerGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxPriorityFeePerGas = str;
    }

    public final void setNonce(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nonce = str;
    }

    public final void setTo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.to = str;
    }

    public final void setValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    @NotNull
    public String toString() {
        return "FeeEstimatedTransaction(chainId=" + this.chainId + ", from=" + this.from + ", to=" + this.to + ", value=" + this.value + ", input=" + this.input + ", gasLimit=" + this.gasLimit + ", nonce=" + this.nonce + ", maxFeePerGas=" + this.maxFeePerGas + ", maxPriorityFeePerGas=" + this.maxPriorityFeePerGas + ")";
    }
}
