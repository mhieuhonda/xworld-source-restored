package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.customaudience.FetchAndJoinCustomAudienceRequest;
import android.net.Uri;
import j$.time.Instant;
import j$.time.TimeConversions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Instant f14527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Instant f14528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y5.n f14529e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull Uri fetchUri) {
        this(fetchUri, null, null, null, null, 30, null);
        Intrinsics.checkNotNullParameter(fetchUri, "fetchUri");
    }

    @NotNull
    public final FetchAndJoinCustomAudienceRequest convertToAdServices$ads_adservices_release() {
        m0.a();
        FetchAndJoinCustomAudienceRequest.Builder expirationTime = l0.a(this.f14525a).setName(this.f14526b).setActivationTime(TimeConversions.convert(this.f14527c)).setExpirationTime(TimeConversions.convert(this.f14528d));
        y5.n nVar = this.f14529e;
        FetchAndJoinCustomAudienceRequest fetchAndJoinCustomAudienceRequestBuild = expirationTime.setUserBiddingSignals(nVar != null ? nVar.convertToAdServices$ads_adservices_release() : null).build();
        Intrinsics.checkNotNullExpressionValue(fetchAndJoinCustomAudienceRequestBuild, "Builder(fetchUri)\n      …s())\n            .build()");
        return fetchAndJoinCustomAudienceRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.areEqual(this.f14525a, n0Var.f14525a) && Intrinsics.areEqual(this.f14526b, n0Var.f14526b) && Intrinsics.areEqual(this.f14527c, n0Var.f14527c) && Intrinsics.areEqual(this.f14528d, n0Var.f14528d) && Intrinsics.areEqual(this.f14529e, n0Var.f14529e);
    }

    public final Instant getActivationTime() {
        return this.f14527c;
    }

    public final Instant getExpirationTime() {
        return this.f14528d;
    }

    @NotNull
    public final Uri getFetchUri() {
        return this.f14525a;
    }

    public final String getName() {
        return this.f14526b;
    }

    public final y5.n getUserBiddingSignals() {
        return this.f14529e;
    }

    public int hashCode() {
        int iHashCode = this.f14525a.hashCode() * 31;
        String str = this.f14526b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Instant instant = this.f14527c;
        int iHashCode3 = (iHashCode2 + (instant != null ? instant.hashCode() : 0)) * 31;
        Instant instant2 = this.f14528d;
        int iHashCode4 = (iHashCode3 + (instant2 != null ? instant2.hashCode() : 0)) * 31;
        y5.n nVar = this.f14529e;
        return iHashCode4 + (nVar != null ? nVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FetchAndJoinCustomAudienceRequest: fetchUri=" + this.f14525a + ", name=" + this.f14526b + ", activationTime=" + this.f14527c + ", expirationTime=" + this.f14528d + ", userBiddingSignals=" + this.f14529e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull Uri fetchUri, String str) {
        this(fetchUri, str, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(fetchUri, "fetchUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull Uri fetchUri, String str, Instant instant) {
        this(fetchUri, str, instant, null, null, 24, null);
        Intrinsics.checkNotNullParameter(fetchUri, "fetchUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull Uri fetchUri, String str, Instant instant, Instant instant2) {
        this(fetchUri, str, instant, instant2, null, 16, null);
        Intrinsics.checkNotNullParameter(fetchUri, "fetchUri");
    }

    public n0(@NotNull Uri fetchUri, String str, Instant instant, Instant instant2, y5.n nVar) {
        Intrinsics.checkNotNullParameter(fetchUri, "fetchUri");
        this.f14525a = fetchUri;
        this.f14526b = str;
        this.f14527c = instant;
        this.f14528d = instant2;
        this.f14529e = nVar;
    }

    public /* synthetic */ n0(Uri uri, String str, Instant instant, Instant instant2, y5.n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : instant, (i10 & 8) != 0 ? null : instant2, (i10 & 16) != 0 ? null : nVar);
    }
}
