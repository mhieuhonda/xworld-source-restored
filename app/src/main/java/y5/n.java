package y5;

import android.adservices.common.AdSelectionSignals;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47846a;

    public n(@NotNull String signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        this.f47846a = signals;
    }

    @NotNull
    public final AdSelectionSignals convertToAdServices$ads_adservices_release() {
        AdSelectionSignals adSelectionSignalsFromString = AdSelectionSignals.fromString(this.f47846a);
        Intrinsics.checkNotNullExpressionValue(adSelectionSignalsFromString, "fromString(signals)");
        return adSelectionSignalsFromString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return Intrinsics.areEqual(this.f47846a, ((n) obj).f47846a);
        }
        return false;
    }

    @NotNull
    public final String getSignals() {
        return this.f47846a;
    }

    public int hashCode() {
        return this.f47846a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdSelectionSignals: " + this.f47846a;
    }
}
