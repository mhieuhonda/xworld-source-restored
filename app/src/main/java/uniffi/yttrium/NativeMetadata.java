package uniffi.yttrium;

import androidx.compose.animation.core.q;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0016\u0010\u0012\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000eJQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010&R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010,R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u00100R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u00104R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u0010&\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00068"}, d2 = {"Luniffi/yttrium/NativeMetadata;", "", "", "name", TokenDetailActivity.TOKEN_SYMBOL, "Lkotlin/n;", "decimals", "", "value", FirebaseAnalytics.Param.PRICE, "iconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;BLjava/lang/Double;DLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3-w2LRezQ", "()B", "component3", "component4", "()Ljava/lang/Double;", "component5", "()D", "component6", "copy-35-pA3I", "(Ljava/lang/String;Ljava/lang/String;BLjava/lang/Double;DLjava/lang/String;)Luniffi/yttrium/NativeMetadata;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getSymbol", "setSymbol", "B", "getDecimals-w2LRezQ", "setDecimals-7apg3OU", "(B)V", "Ljava/lang/Double;", "getValue", "setValue", "(Ljava/lang/Double;)V", "D", "getPrice", "setPrice", "(D)V", "getIconUrl", "setIconUrl", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class NativeMetadata {
    private byte decimals;

    @NotNull
    private String iconUrl;

    @NotNull
    private String name;
    private double price;

    @NotNull
    private String symbol;
    private Double value;

    public /* synthetic */ NativeMetadata(String str, String str2, byte b10, Double d10, double d11, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, b10, d10, d11, str3);
    }

    /* JADX INFO: renamed from: copy-35-pA3I$default, reason: not valid java name */
    public static /* synthetic */ NativeMetadata m6755copy35pA3I$default(NativeMetadata nativeMetadata, String str, String str2, byte b10, Double d10, double d11, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nativeMetadata.name;
        }
        if ((i10 & 2) != 0) {
            str2 = nativeMetadata.symbol;
        }
        if ((i10 & 4) != 0) {
            b10 = nativeMetadata.decimals;
        }
        if ((i10 & 8) != 0) {
            d10 = nativeMetadata.value;
        }
        if ((i10 & 16) != 0) {
            d11 = nativeMetadata.price;
        }
        if ((i10 & 32) != 0) {
            str3 = nativeMetadata.iconUrl;
        }
        String str4 = str3;
        double d12 = d11;
        return nativeMetadata.m6757copy35pA3I(str, str2, b10, d10, d12, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component3-w2LRezQ, reason: not valid java name and from getter */
    public final byte getDecimals() {
        return this.decimals;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-35-pA3I, reason: not valid java name */
    public final NativeMetadata m6757copy35pA3I(@NotNull String name, @NotNull String symbol, byte decimals, Double value, double price, @NotNull String iconUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new NativeMetadata(name, symbol, decimals, value, price, iconUrl, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeMetadata)) {
            return false;
        }
        NativeMetadata nativeMetadata = (NativeMetadata) other;
        return Intrinsics.areEqual(this.name, nativeMetadata.name) && Intrinsics.areEqual(this.symbol, nativeMetadata.symbol) && this.decimals == nativeMetadata.decimals && Intrinsics.areEqual((Object) this.value, (Object) nativeMetadata.value) && Double.compare(this.price, nativeMetadata.price) == 0 && Intrinsics.areEqual(this.iconUrl, nativeMetadata.iconUrl);
    }

    /* JADX INFO: renamed from: getDecimals-w2LRezQ, reason: not valid java name */
    public final byte m6758getDecimalsw2LRezQ() {
        return this.decimals;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getSymbol() {
        return this.symbol;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.symbol.hashCode()) * 31) + n.m4950hashCodeimpl(this.decimals)) * 31;
        Double d10 = this.value;
        return ((((iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31) + q.a(this.price)) * 31) + this.iconUrl.hashCode();
    }

    /* JADX INFO: renamed from: setDecimals-7apg3OU, reason: not valid java name */
    public final void m6759setDecimals7apg3OU(byte b10) {
        this.decimals = b10;
    }

    public final void setIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPrice(double d10) {
        this.price = d10;
    }

    public final void setSymbol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.symbol = str;
    }

    public final void setValue(Double d10) {
        this.value = d10;
    }

    @NotNull
    public String toString() {
        return "NativeMetadata(name=" + this.name + ", symbol=" + this.symbol + ", decimals=" + n.m4951toStringimpl(this.decimals) + ", value=" + this.value + ", price=" + this.price + ", iconUrl=" + this.iconUrl + ")";
    }

    private NativeMetadata(String name, String symbol, byte b10, Double d10, double d11, String iconUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.name = name;
        this.symbol = symbol;
        this.decimals = b10;
        this.value = d10;
        this.price = d11;
        this.iconUrl = iconUrl;
    }
}
