package androidx.privacysandbox.ads.adservices.customaudience;

import android.net.Uri;
import j$.time.Instant;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.p f14515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f14517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f14518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f14519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Instant f14520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Instant f14521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y5.n f14522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f14523i;

    public a(@NotNull y5.p buyer, @NotNull String name, @NotNull Uri dailyUpdateUri, @NotNull Uri biddingLogicUri, @NotNull List<y5.h> ads, Instant instant, Instant instant2, y5.n nVar, q0 q0Var) {
        Intrinsics.checkNotNullParameter(buyer, "buyer");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dailyUpdateUri, "dailyUpdateUri");
        Intrinsics.checkNotNullParameter(biddingLogicUri, "biddingLogicUri");
        Intrinsics.checkNotNullParameter(ads, "ads");
        this.f14515a = buyer;
        this.f14516b = name;
        this.f14517c = dailyUpdateUri;
        this.f14518d = biddingLogicUri;
        this.f14519e = ads;
        this.f14520f = instant;
        this.f14521g = instant2;
        this.f14522h = nVar;
        this.f14523i = q0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f14515a, aVar.f14515a) && Intrinsics.areEqual(this.f14516b, aVar.f14516b) && Intrinsics.areEqual(this.f14520f, aVar.f14520f) && Intrinsics.areEqual(this.f14521g, aVar.f14521g) && Intrinsics.areEqual(this.f14517c, aVar.f14517c) && Intrinsics.areEqual(this.f14522h, aVar.f14522h) && Intrinsics.areEqual(this.f14523i, aVar.f14523i) && Intrinsics.areEqual(this.f14519e, aVar.f14519e);
    }

    public final Instant getActivationTime() {
        return this.f14520f;
    }

    @NotNull
    public final List<y5.h> getAds() {
        return this.f14519e;
    }

    @NotNull
    public final Uri getBiddingLogicUri() {
        return this.f14518d;
    }

    @NotNull
    public final y5.p getBuyer() {
        return this.f14515a;
    }

    @NotNull
    public final Uri getDailyUpdateUri() {
        return this.f14517c;
    }

    public final Instant getExpirationTime() {
        return this.f14521g;
    }

    @NotNull
    public final String getName() {
        return this.f14516b;
    }

    public final q0 getTrustedBiddingSignals() {
        return this.f14523i;
    }

    public final y5.n getUserBiddingSignals() {
        return this.f14522h;
    }

    public int hashCode() {
        int iHashCode = ((this.f14515a.hashCode() * 31) + this.f14516b.hashCode()) * 31;
        Instant instant = this.f14520f;
        int iHashCode2 = (iHashCode + (instant != null ? instant.hashCode() : 0)) * 31;
        Instant instant2 = this.f14521g;
        int iHashCode3 = (((iHashCode2 + (instant2 != null ? instant2.hashCode() : 0)) * 31) + this.f14517c.hashCode()) * 31;
        y5.n nVar = this.f14522h;
        int iHashCode4 = (iHashCode3 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        q0 q0Var = this.f14523i;
        return ((((iHashCode4 + (q0Var != null ? q0Var.hashCode() : 0)) * 31) + this.f14518d.hashCode()) * 31) + this.f14519e.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomAudience: buyer=" + this.f14518d + ", name=" + this.f14516b + ", activationTime=" + this.f14520f + ", expirationTime=" + this.f14521g + ", dailyUpdateUri=" + this.f14517c + ", userBiddingSignals=" + this.f14522h + ", trustedBiddingSignals=" + this.f14523i + ", biddingLogicUri=" + this.f14518d + ", ads=" + this.f14519e;
    }

    public /* synthetic */ a(y5.p pVar, String str, Uri uri, Uri uri2, List list, Instant instant, Instant instant2, y5.n nVar, q0 q0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, str, uri, uri2, list, (i10 & 32) != 0 ? null : instant, (i10 & 64) != 0 ? null : instant2, (i10 & 128) != 0 ? null : nVar, (i10 & 256) != 0 ? null : q0Var);
    }
}
