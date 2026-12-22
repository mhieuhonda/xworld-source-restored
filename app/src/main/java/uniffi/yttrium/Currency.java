package uniffi.yttrium;

import com.alphawallet.app.C;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Luniffi/yttrium/Currency;", "", "(Ljava/lang/String;I)V", C.DEFAULT_CURRENCY_CODE, "EUR", "GBP", "AUD", "CAD", "INR", "JPY", "BTC", "ETH", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Currency {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ Currency[] $VALUES;
    public static final Currency USD = new Currency(C.DEFAULT_CURRENCY_CODE, 0);
    public static final Currency EUR = new Currency("EUR", 1);
    public static final Currency GBP = new Currency("GBP", 2);
    public static final Currency AUD = new Currency("AUD", 3);
    public static final Currency CAD = new Currency("CAD", 4);
    public static final Currency INR = new Currency("INR", 5);
    public static final Currency JPY = new Currency("JPY", 6);
    public static final Currency BTC = new Currency("BTC", 7);
    public static final Currency ETH = new Currency("ETH", 8);

    private static final /* synthetic */ Currency[] $values() {
        return new Currency[]{USD, EUR, GBP, AUD, CAD, INR, JPY, BTC, ETH};
    }

    static {
        Currency[] currencyArr$values = $values();
        $VALUES = currencyArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(currencyArr$values);
        INSTANCE = new Companion(null);
    }

    private Currency(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static Currency valueOf(String str) {
        return (Currency) Enum.valueOf(Currency.class, str);
    }

    public static Currency[] values() {
        return (Currency[]) $VALUES.clone();
    }
}
