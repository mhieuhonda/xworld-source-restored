package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.UpdateAdCounterHistogramRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y5.p f14487c;

    public i1(long j10, int i10, @NotNull y5.p callerAdTech) {
        Intrinsics.checkNotNullParameter(callerAdTech, "callerAdTech");
        this.f14485a = j10;
        this.f14486b = i10;
        this.f14487c = callerAdTech;
        if (i10 == 0) {
            throw new IllegalArgumentException("Win event types cannot be manually updated.");
        }
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException("Ad event type must be one of AD_EVENT_TYPE_IMPRESSION, AD_EVENT_TYPE_VIEW, or AD_EVENT_TYPE_CLICK");
        }
    }

    @NotNull
    public final UpdateAdCounterHistogramRequest convertToAdServices$ads_adservices_release() {
        h1.a();
        UpdateAdCounterHistogramRequest updateAdCounterHistogramRequestBuild = g1.a(this.f14485a, this.f14486b, this.f14487c.convertToAdServices$ads_adservices_release()).build();
        Intrinsics.checkNotNullExpressionValue(updateAdCounterHistogramRequestBuild, "Builder(\n               …   )\n            .build()");
        return updateAdCounterHistogramRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f14485a == i1Var.f14485a && this.f14486b == i1Var.f14486b && Intrinsics.areEqual(this.f14487c, i1Var.f14487c);
    }

    public final int getAdEventType() {
        return this.f14486b;
    }

    public final long getAdSelectionId() {
        return this.f14485a;
    }

    @NotNull
    public final y5.p getCallerAdTech() {
        return this.f14487c;
    }

    public int hashCode() {
        return (((a2.k.a(this.f14485a) * 31) + this.f14486b) * 31) + this.f14487c.hashCode();
    }

    @NotNull
    public String toString() {
        int i10 = this.f14486b;
        return "UpdateAdCounterHistogramRequest: adSelectionId=" + this.f14485a + ", adEventType=" + (i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Invalid ad event type" : "AD_EVENT_TYPE_CLICK" : "AD_EVENT_TYPE_VIEW" : "AD_EVENT_TYPE_IMPRESSION" : "AD_EVENT_TYPE_WIN") + ", callerAdTech=" + this.f14487c;
    }
}
