package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionFromOutcomesConfig;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.p f14500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y5.n f14502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Uri f14503d;

    public q(@NotNull y5.p seller, @NotNull List<Long> adSelectionIds, @NotNull y5.n adSelectionSignals, @NotNull Uri selectionLogicUri) {
        Intrinsics.checkNotNullParameter(seller, "seller");
        Intrinsics.checkNotNullParameter(adSelectionIds, "adSelectionIds");
        Intrinsics.checkNotNullParameter(adSelectionSignals, "adSelectionSignals");
        Intrinsics.checkNotNullParameter(selectionLogicUri, "selectionLogicUri");
        this.f14500a = seller;
        this.f14501b = adSelectionIds;
        this.f14502c = adSelectionSignals;
        this.f14503d = selectionLogicUri;
    }

    @NotNull
    public final AdSelectionFromOutcomesConfig convertToAdServices$ads_adservices_release() {
        AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfigBuild = p.a().setSelectionSignals(this.f14502c.convertToAdServices$ads_adservices_release()).setAdSelectionIds(this.f14501b).setSelectionLogicUri(this.f14503d).setSeller(this.f14500a.convertToAdServices$ads_adservices_release()).build();
        Intrinsics.checkNotNullExpressionValue(adSelectionFromOutcomesConfigBuild, "Builder()\n            .s…s())\n            .build()");
        return adSelectionFromOutcomesConfigBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.f14500a, qVar.f14500a) && Intrinsics.areEqual(this.f14501b, qVar.f14501b) && Intrinsics.areEqual(this.f14502c, qVar.f14502c) && Intrinsics.areEqual(this.f14503d, qVar.f14503d);
    }

    @NotNull
    public final List<Long> getAdSelectionIds() {
        return this.f14501b;
    }

    @NotNull
    public final y5.n getAdSelectionSignals() {
        return this.f14502c;
    }

    @NotNull
    public final Uri getSelectionLogicUri() {
        return this.f14503d;
    }

    @NotNull
    public final y5.p getSeller() {
        return this.f14500a;
    }

    public int hashCode() {
        return (((((this.f14500a.hashCode() * 31) + this.f14501b.hashCode()) * 31) + this.f14502c.hashCode()) * 31) + this.f14503d.hashCode();
    }

    public final void setSelectionLogicUri(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.f14503d = uri;
    }

    @NotNull
    public String toString() {
        return "AdSelectionFromOutcomesConfig: seller=" + this.f14500a + ", adSelectionIds='" + this.f14501b + "', adSelectionSignals=" + this.f14502c + ", selectionLogicUri=" + this.f14503d;
    }
}
