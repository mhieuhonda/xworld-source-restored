package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00060\u0002j\u0002`\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u0011\u001a\u00020\u0006HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJI\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0005\u001a\u00060\u0002j\u0002`\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R&\u0010\u0005\u001a\u00060\u0002j\u0002`\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\"R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\"R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\"\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"Luniffi/yttrium/Amount;", "", "", TokenDetailActivity.TOKEN_SYMBOL, "Luniffi/yttrium/U256;", "amount", "Lkotlin/n;", "unit", "formatted", "formattedAlt", "<init>", "(Ljava/lang/String;Ljava/lang/String;BLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3-w2LRezQ", "()B", "component3", "component4", "component5", "copy-oF_AHCs", "(Ljava/lang/String;Ljava/lang/String;BLjava/lang/String;Ljava/lang/String;)Luniffi/yttrium/Amount;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSymbol", "setSymbol", "(Ljava/lang/String;)V", "getAmount", "setAmount", "B", "getUnit-w2LRezQ", "setUnit-7apg3OU", "(B)V", "getFormatted", "setFormatted", "getFormattedAlt", "setFormattedAlt", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Amount {

    @NotNull
    private String amount;

    @NotNull
    private String formatted;

    @NotNull
    private String formattedAlt;

    @NotNull
    private String symbol;
    private byte unit;

    public /* synthetic */ Amount(String str, String str2, byte b10, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, b10, str3, str4);
    }

    /* JADX INFO: renamed from: copy-oF_AHCs$default, reason: not valid java name */
    public static /* synthetic */ Amount m6623copyoF_AHCs$default(Amount amount, String str, String str2, byte b10, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = amount.symbol;
        }
        if ((i10 & 2) != 0) {
            str2 = amount.amount;
        }
        if ((i10 & 4) != 0) {
            b10 = amount.unit;
        }
        if ((i10 & 8) != 0) {
            str3 = amount.formatted;
        }
        if ((i10 & 16) != 0) {
            str4 = amount.formattedAlt;
        }
        String str5 = str4;
        byte b11 = b10;
        return amount.m6625copyoF_AHCs(str, str2, b11, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3-w2LRezQ, reason: not valid java name and from getter */
    public final byte getUnit() {
        return this.unit;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFormattedAlt() {
        return this.formattedAlt;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-oF_AHCs, reason: not valid java name */
    public final Amount m6625copyoF_AHCs(@NotNull String symbol, @NotNull String amount, byte unit, @NotNull String formatted, @NotNull String formattedAlt) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        Intrinsics.checkNotNullParameter(formattedAlt, "formattedAlt");
        return new Amount(symbol, amount, unit, formatted, formattedAlt, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Amount)) {
            return false;
        }
        Amount amount = (Amount) other;
        return Intrinsics.areEqual(this.symbol, amount.symbol) && Intrinsics.areEqual(this.amount, amount.amount) && this.unit == amount.unit && Intrinsics.areEqual(this.formatted, amount.formatted) && Intrinsics.areEqual(this.formattedAlt, amount.formattedAlt);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getFormatted() {
        return this.formatted;
    }

    @NotNull
    public final String getFormattedAlt() {
        return this.formattedAlt;
    }

    @NotNull
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: getUnit-w2LRezQ, reason: not valid java name */
    public final byte m6626getUnitw2LRezQ() {
        return this.unit;
    }

    public int hashCode() {
        return (((((((this.symbol.hashCode() * 31) + this.amount.hashCode()) * 31) + n.m4950hashCodeimpl(this.unit)) * 31) + this.formatted.hashCode()) * 31) + this.formattedAlt.hashCode();
    }

    public final void setAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setFormatted(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatted = str;
    }

    public final void setFormattedAlt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formattedAlt = str;
    }

    public final void setSymbol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.symbol = str;
    }

    /* JADX INFO: renamed from: setUnit-7apg3OU, reason: not valid java name */
    public final void m6627setUnit7apg3OU(byte b10) {
        this.unit = b10;
    }

    @NotNull
    public String toString() {
        return "Amount(symbol=" + this.symbol + ", amount=" + this.amount + ", unit=" + n.m4951toStringimpl(this.unit) + ", formatted=" + this.formatted + ", formattedAlt=" + this.formattedAlt + ")";
    }

    private Amount(String symbol, String amount, byte b10, String formatted, String formattedAlt) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        Intrinsics.checkNotNullParameter(formattedAlt, "formattedAlt");
        this.symbol = symbol;
        this.amount = amount;
        this.unit = b10;
        this.formatted = formatted;
        this.formattedAlt = formattedAlt;
    }
}
