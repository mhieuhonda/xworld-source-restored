package y5;

import android.adservices.common.KeyedFrequencyCap;
import j$.time.Duration;
import j$.time.TimeConversions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Duration f47854c;

    public y(int i10, int i11, @NotNull Duration interval) {
        Intrinsics.checkNotNullParameter(interval, "interval");
        this.f47852a = i10;
        this.f47853b = i11;
        this.f47854c = interval;
    }

    @NotNull
    public final KeyedFrequencyCap convertToAdServices$ads_adservices_release() {
        KeyedFrequencyCap keyedFrequencyCapBuild = new KeyedFrequencyCap.Builder(this.f47852a, this.f47853b, TimeConversions.convert(this.f47854c)).build();
        Intrinsics.checkNotNullExpressionValue(keyedFrequencyCapBuild, "Builder(adCounterKey, ma…val)\n            .build()");
        return keyedFrequencyCapBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f47852a == yVar.f47852a && this.f47853b == yVar.f47853b && Intrinsics.areEqual(this.f47854c, yVar.f47854c);
    }

    public final int getAdCounterKey() {
        return this.f47852a;
    }

    @NotNull
    public final Duration getInterval() {
        return this.f47854c;
    }

    public final int getMaxCount() {
        return this.f47853b;
    }

    public int hashCode() {
        return (((this.f47852a * 31) + this.f47853b) * 31) + this.f47854c.hashCode();
    }

    @NotNull
    public String toString() {
        return "KeyedFrequencyCap: adCounterKey=" + this.f47852a + ", maxCount=" + this.f47853b + ", interval=" + this.f47854c;
    }
}
