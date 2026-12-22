package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.B;\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0005\u0012\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u000f\u001a\u00060\u0002j\u0002`\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0014\u0010\u0010\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0016\u0010\u0014\u001a\u00020\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013JQ\u0010\u0017\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\f\b\u0002\u0010\u0006\u001a\u00060\u0002j\u0002`\u00052\f\b\u0002\u0010\u0007\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R&\u0010\u0006\u001a\u00060\u0002j\u0002`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010#R&\u0010\u0007\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010#R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010#R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006/"}, d2 = {"Luniffi/yttrium/InitialTransactionMetadata;", "", "", "Luniffi/yttrium/Address;", "transferTo", "Luniffi/yttrium/U256;", "amount", "tokenContract", TokenDetailActivity.TOKEN_SYMBOL, "Lkotlin/n;", "decimals", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5-w2LRezQ", "()B", "component5", "copy-KY3lZgs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;B)Luniffi/yttrium/InitialTransactionMetadata;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTransferTo", "setTransferTo", "(Ljava/lang/String;)V", "getAmount", "setAmount", "getTokenContract", "setTokenContract", "getSymbol", "setSymbol", "B", "getDecimals-w2LRezQ", "setDecimals-7apg3OU", "(B)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class InitialTransactionMetadata {

    @NotNull
    private String amount;
    private byte decimals;

    @NotNull
    private String symbol;

    @NotNull
    private String tokenContract;

    @NotNull
    private String transferTo;

    public /* synthetic */ InitialTransactionMetadata(String str, String str2, String str3, String str4, byte b10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, b10);
    }

    /* JADX INFO: renamed from: copy-KY3lZgs$default, reason: not valid java name */
    public static /* synthetic */ InitialTransactionMetadata m6745copyKY3lZgs$default(InitialTransactionMetadata initialTransactionMetadata, String str, String str2, String str3, String str4, byte b10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initialTransactionMetadata.transferTo;
        }
        if ((i10 & 2) != 0) {
            str2 = initialTransactionMetadata.amount;
        }
        if ((i10 & 4) != 0) {
            str3 = initialTransactionMetadata.tokenContract;
        }
        if ((i10 & 8) != 0) {
            str4 = initialTransactionMetadata.symbol;
        }
        if ((i10 & 16) != 0) {
            b10 = initialTransactionMetadata.decimals;
        }
        byte b11 = b10;
        String str5 = str3;
        return initialTransactionMetadata.m6747copyKY3lZgs(str, str2, str5, str4, b11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransferTo() {
        return this.transferTo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTokenContract() {
        return this.tokenContract;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component5-w2LRezQ, reason: not valid java name and from getter */
    public final byte getDecimals() {
        return this.decimals;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-KY3lZgs, reason: not valid java name */
    public final InitialTransactionMetadata m6747copyKY3lZgs(@NotNull String transferTo, @NotNull String amount, @NotNull String tokenContract, @NotNull String symbol, byte decimals) {
        Intrinsics.checkNotNullParameter(transferTo, "transferTo");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(tokenContract, "tokenContract");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        return new InitialTransactionMetadata(transferTo, amount, tokenContract, symbol, decimals, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialTransactionMetadata)) {
            return false;
        }
        InitialTransactionMetadata initialTransactionMetadata = (InitialTransactionMetadata) other;
        return Intrinsics.areEqual(this.transferTo, initialTransactionMetadata.transferTo) && Intrinsics.areEqual(this.amount, initialTransactionMetadata.amount) && Intrinsics.areEqual(this.tokenContract, initialTransactionMetadata.tokenContract) && Intrinsics.areEqual(this.symbol, initialTransactionMetadata.symbol) && this.decimals == initialTransactionMetadata.decimals;
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: getDecimals-w2LRezQ, reason: not valid java name */
    public final byte m6748getDecimalsw2LRezQ() {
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

    @NotNull
    public final String getTransferTo() {
        return this.transferTo;
    }

    public int hashCode() {
        return (((((((this.transferTo.hashCode() * 31) + this.amount.hashCode()) * 31) + this.tokenContract.hashCode()) * 31) + this.symbol.hashCode()) * 31) + n.m4950hashCodeimpl(this.decimals);
    }

    public final void setAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    /* JADX INFO: renamed from: setDecimals-7apg3OU, reason: not valid java name */
    public final void m6749setDecimals7apg3OU(byte b10) {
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

    public final void setTransferTo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transferTo = str;
    }

    @NotNull
    public String toString() {
        return "InitialTransactionMetadata(transferTo=" + this.transferTo + ", amount=" + this.amount + ", tokenContract=" + this.tokenContract + ", symbol=" + this.symbol + ", decimals=" + n.m4951toStringimpl(this.decimals) + ")";
    }

    private InitialTransactionMetadata(String transferTo, String amount, String tokenContract, String symbol, byte b10) {
        Intrinsics.checkNotNullParameter(transferTo, "transferTo");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(tokenContract, "tokenContract");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.transferTo = transferTo;
        this.amount = amount;
        this.tokenContract = tokenContract;
        this.symbol = symbol;
        this.decimals = b10;
    }
}
