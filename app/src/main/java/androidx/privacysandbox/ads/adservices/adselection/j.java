package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f14488h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.p f14489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f14491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y5.n f14492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y5.n f14493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f14494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f14495g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j getEMPTY() {
            return j.f14488h;
        }

        public a() {
        }
    }

    static {
        y5.p pVar = new y5.p("");
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        List listEmptyList = kotlin.collections.f0.emptyList();
        y5.n nVar = new y5.n("");
        y5.n nVar2 = new y5.n("");
        Map mapEmptyMap = kotlin.collections.c1.emptyMap();
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        f14488h = new j(pVar, EMPTY, listEmptyList, nVar, nVar2, mapEmptyMap, EMPTY);
    }

    public j(@NotNull y5.p seller, @NotNull Uri decisionLogicUri, @NotNull List<y5.p> customAudienceBuyers, @NotNull y5.n adSelectionSignals, @NotNull y5.n sellerSignals, @NotNull Map<y5.p, y5.n> perBuyerSignals, @NotNull Uri trustedScoringSignalsUri) {
        Intrinsics.checkNotNullParameter(seller, "seller");
        Intrinsics.checkNotNullParameter(decisionLogicUri, "decisionLogicUri");
        Intrinsics.checkNotNullParameter(customAudienceBuyers, "customAudienceBuyers");
        Intrinsics.checkNotNullParameter(adSelectionSignals, "adSelectionSignals");
        Intrinsics.checkNotNullParameter(sellerSignals, "sellerSignals");
        Intrinsics.checkNotNullParameter(perBuyerSignals, "perBuyerSignals");
        Intrinsics.checkNotNullParameter(trustedScoringSignalsUri, "trustedScoringSignalsUri");
        this.f14489a = seller;
        this.f14490b = decisionLogicUri;
        this.f14491c = customAudienceBuyers;
        this.f14492d = adSelectionSignals;
        this.f14493e = sellerSignals;
        this.f14494f = perBuyerSignals;
        this.f14495g = trustedScoringSignalsUri;
    }

    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((y5.p) it.next()).convertToAdServices$ads_adservices_release());
        }
        return arrayList;
    }

    public final Map b(Map map) {
        HashMap map2 = new HashMap();
        for (y5.p pVar : map.keySet()) {
            AdTechIdentifier adTechIdentifierConvertToAdServices$ads_adservices_release = pVar.convertToAdServices$ads_adservices_release();
            y5.n nVar = (y5.n) map.get(pVar);
            map2.put(adTechIdentifierConvertToAdServices$ads_adservices_release, nVar != null ? nVar.convertToAdServices$ads_adservices_release() : null);
        }
        return map2;
    }

    @NotNull
    public final AdSelectionConfig convertToAdServices$ads_adservices_release() {
        AdSelectionConfig adSelectionConfigBuild = i.a().setAdSelectionSignals(this.f14492d.convertToAdServices$ads_adservices_release()).setCustomAudienceBuyers(a(this.f14491c)).setDecisionLogicUri(this.f14490b).setSeller(this.f14489a.convertToAdServices$ads_adservices_release()).setPerBuyerSignals(b(this.f14494f)).setSellerSignals(this.f14493e.convertToAdServices$ads_adservices_release()).setTrustedScoringSignalsUri(this.f14495g).build();
        Intrinsics.checkNotNullExpressionValue(adSelectionConfigBuild, "Builder()\n            .s…Uri)\n            .build()");
        return adSelectionConfigBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f14489a, jVar.f14489a) && Intrinsics.areEqual(this.f14490b, jVar.f14490b) && Intrinsics.areEqual(this.f14491c, jVar.f14491c) && Intrinsics.areEqual(this.f14492d, jVar.f14492d) && Intrinsics.areEqual(this.f14493e, jVar.f14493e) && Intrinsics.areEqual(this.f14494f, jVar.f14494f) && Intrinsics.areEqual(this.f14495g, jVar.f14495g);
    }

    @NotNull
    public final y5.n getAdSelectionSignals() {
        return this.f14492d;
    }

    @NotNull
    public final List<y5.p> getCustomAudienceBuyers() {
        return this.f14491c;
    }

    @NotNull
    public final Uri getDecisionLogicUri() {
        return this.f14490b;
    }

    @NotNull
    public final Map<y5.p, y5.n> getPerBuyerSignals() {
        return this.f14494f;
    }

    @NotNull
    public final y5.p getSeller() {
        return this.f14489a;
    }

    @NotNull
    public final y5.n getSellerSignals() {
        return this.f14493e;
    }

    @NotNull
    public final Uri getTrustedScoringSignalsUri() {
        return this.f14495g;
    }

    public int hashCode() {
        return (((((((((((this.f14489a.hashCode() * 31) + this.f14490b.hashCode()) * 31) + this.f14491c.hashCode()) * 31) + this.f14492d.hashCode()) * 31) + this.f14493e.hashCode()) * 31) + this.f14494f.hashCode()) * 31) + this.f14495g.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdSelectionConfig: seller=" + this.f14489a + ", decisionLogicUri='" + this.f14490b + "', customAudienceBuyers=" + this.f14491c + ", adSelectionSignals=" + this.f14492d + ", sellerSignals=" + this.f14493e + ", perBuyerSignals=" + this.f14494f + ", trustedScoringSignalsUri=" + this.f14495g;
    }
}
