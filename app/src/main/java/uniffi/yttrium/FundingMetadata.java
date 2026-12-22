package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00012BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\u0010\b\u001a\u00060\u0002j\u0002`\u0007\u0012\n\u0010\t\u001a\u00060\u0002j\u0002`\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0010\u001a\u00060\u0002j\u0002`\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0014\u0010\u0012\u001a\u00060\u0002j\u0002`\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0014\u0010\u0013\u001a\u00060\u0002j\u0002`\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\nHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J[\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0005\u001a\u00060\u0002j\u0002`\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\f\b\u0002\u0010\b\u001a\u00060\u0002j\u0002`\u00072\f\b\u0002\u0010\t\u001a\u00060\u0002j\u0002`\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R&\u0010\u0005\u001a\u00060\u0002j\u0002`\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010%R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010%R&\u0010\b\u001a\u00060\u0002j\u0002`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010%R&\u0010\t\u001a\u00060\u0002j\u0002`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010%R(\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u00101\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00063"}, d2 = {"Luniffi/yttrium/FundingMetadata;", "", "", "chainId", "Luniffi/yttrium/Eip155OrSolanaAddress;", "tokenContract", TokenDetailActivity.TOKEN_SYMBOL, "Luniffi/yttrium/U256;", "amount", "bridgingFee", "Lkotlin/n;", "decimals", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6-w2LRezQ", "()B", "component6", "copy-Q1Gd0Rw", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;B)Luniffi/yttrium/FundingMetadata;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChainId", "setChainId", "(Ljava/lang/String;)V", "getTokenContract", "setTokenContract", "getSymbol", "setSymbol", "getAmount", "setAmount", "getBridgingFee", "setBridgingFee", "B", "getDecimals-w2LRezQ", "setDecimals-7apg3OU", "(B)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FundingMetadata {

    @NotNull
    private String amount;

    @NotNull
    private String bridgingFee;

    @NotNull
    private String chainId;
    private byte decimals;

    @NotNull
    private String symbol;

    @NotNull
    private String tokenContract;

    public /* synthetic */ FundingMetadata(String str, String str2, String str3, String str4, String str5, byte b10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, b10);
    }

    /* JADX INFO: renamed from: copy-Q1Gd0Rw$default, reason: not valid java name */
    public static /* synthetic */ FundingMetadata m6740copyQ1Gd0Rw$default(FundingMetadata fundingMetadata, String str, String str2, String str3, String str4, String str5, byte b10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fundingMetadata.chainId;
        }
        if ((i10 & 2) != 0) {
            str2 = fundingMetadata.tokenContract;
        }
        if ((i10 & 4) != 0) {
            str3 = fundingMetadata.symbol;
        }
        if ((i10 & 8) != 0) {
            str4 = fundingMetadata.amount;
        }
        if ((i10 & 16) != 0) {
            str5 = fundingMetadata.bridgingFee;
        }
        if ((i10 & 32) != 0) {
            b10 = fundingMetadata.decimals;
        }
        String str6 = str5;
        byte b11 = b10;
        return fundingMetadata.m6742copyQ1Gd0Rw(str, str2, str3, str4, str6, b11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChainId() {
        return this.chainId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenContract() {
        return this.tokenContract;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBridgingFee() {
        return this.bridgingFee;
    }

    /* JADX INFO: renamed from: component6-w2LRezQ, reason: not valid java name and from getter */
    public final byte getDecimals() {
        return this.decimals;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-Q1Gd0Rw, reason: not valid java name */
    public final FundingMetadata m6742copyQ1Gd0Rw(@NotNull String chainId, @NotNull String tokenContract, @NotNull String symbol, @NotNull String amount, @NotNull String bridgingFee, byte decimals) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(tokenContract, "tokenContract");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(bridgingFee, "bridgingFee");
        return new FundingMetadata(chainId, tokenContract, symbol, amount, bridgingFee, decimals, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FundingMetadata)) {
            return false;
        }
        FundingMetadata fundingMetadata = (FundingMetadata) other;
        return Intrinsics.areEqual(this.chainId, fundingMetadata.chainId) && Intrinsics.areEqual(this.tokenContract, fundingMetadata.tokenContract) && Intrinsics.areEqual(this.symbol, fundingMetadata.symbol) && Intrinsics.areEqual(this.amount, fundingMetadata.amount) && Intrinsics.areEqual(this.bridgingFee, fundingMetadata.bridgingFee) && this.decimals == fundingMetadata.decimals;
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getBridgingFee() {
        return this.bridgingFee;
    }

    @NotNull
    public final String getChainId() {
        return this.chainId;
    }

    /* JADX INFO: renamed from: getDecimals-w2LRezQ, reason: not valid java name */
    public final byte m6743getDecimalsw2LRezQ() {
        return this.decimals;
    }

    @NotNull
    public final String getSymbol() {
        return this.symbol;
    }

    @NotNull
    public final String getTokenContract() {
        return this.tokenContract;
    }

    public int hashCode() {
        return (((((((((this.chainId.hashCode() * 31) + this.tokenContract.hashCode()) * 31) + this.symbol.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.bridgingFee.hashCode()) * 31) + n.m4950hashCodeimpl(this.decimals);
    }

    public final void setAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setBridgingFee(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bridgingFee = str;
    }

    public final void setChainId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chainId = str;
    }

    /* JADX INFO: renamed from: setDecimals-7apg3OU, reason: not valid java name */
    public final void m6744setDecimals7apg3OU(byte b10) {
        this.decimals = b10;
    }

    public final void setSymbol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.symbol = str;
    }

    public final void setTokenContract(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tokenContract = str;
    }

    @NotNull
    public String toString() {
        return "FundingMetadata(chainId=" + this.chainId + ", tokenContract=" + this.tokenContract + ", symbol=" + this.symbol + ", amount=" + this.amount + ", bridgingFee=" + this.bridgingFee + ", decimals=" + n.m4951toStringimpl(this.decimals) + ")";
    }

    private FundingMetadata(String chainId, String tokenContract, String symbol, String amount, String bridgingFee, byte b10) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(tokenContract, "tokenContract");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(bridgingFee, "bridgingFee");
        this.chainId = chainId;
        this.tokenContract = tokenContract;
        this.symbol = symbol;
        this.amount = amount;
        this.bridgingFee = bridgingFee;
        this.decimals = b10;
    }
}
