package y5;

import android.adservices.common.AdFilters;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f47845a;

    public l(w wVar) {
        this.f47845a = wVar;
    }

    @NotNull
    public final AdFilters convertToAdServices$ads_adservices_release() {
        AdFilters.Builder builderA = i.a();
        w wVar = this.f47845a;
        AdFilters adFiltersBuild = builderA.setFrequencyCapFilters(wVar != null ? wVar.convertToAdServices$ads_adservices_release() : null).build();
        Intrinsics.checkNotNullExpressionValue(adFiltersBuild, "Builder()\n            .s…s())\n            .build()");
        return adFiltersBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return Intrinsics.areEqual(this.f47845a, ((l) obj).f47845a);
        }
        return false;
    }

    public final w getFrequencyCapFilters() {
        return this.f47845a;
    }

    public int hashCode() {
        w wVar = this.f47845a;
        if (wVar != null) {
            return wVar.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "AdFilters: frequencyCapFilters=" + this.f47845a;
    }
}
