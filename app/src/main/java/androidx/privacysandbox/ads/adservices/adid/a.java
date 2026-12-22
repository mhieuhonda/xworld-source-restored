package androidx.privacysandbox.ads.adservices.adid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14479b;

    public a(@NotNull String adId, boolean z10) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f14478a = adId;
        this.f14479b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f14478a, aVar.f14478a) && this.f14479b == aVar.f14479b;
    }

    @NotNull
    public final String getAdId() {
        return this.f14478a;
    }

    public int hashCode() {
        return (this.f14478a.hashCode() * 31) + androidx.compose.animation.f.a(this.f14479b);
    }

    public final boolean isLimitAdTrackingEnabled() {
        return this.f14479b;
    }

    @NotNull
    public String toString() {
        return "AdId: adId=" + this.f14478a + ", isLimitAdTrackingEnabled=" + this.f14479b;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? false : z10);
    }
}
