package androidx.privacysandbox.ads.adservices.customaudience;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14534b;

    public q0(@NotNull Uri trustedBiddingUri, @NotNull List<String> trustedBiddingKeys) {
        Intrinsics.checkNotNullParameter(trustedBiddingUri, "trustedBiddingUri");
        Intrinsics.checkNotNullParameter(trustedBiddingKeys, "trustedBiddingKeys");
        this.f14533a = trustedBiddingUri;
        this.f14534b = trustedBiddingKeys;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.areEqual(this.f14533a, q0Var.f14533a) && Intrinsics.areEqual(this.f14534b, q0Var.f14534b);
    }

    @NotNull
    public final List<String> getTrustedBiddingKeys() {
        return this.f14534b;
    }

    @NotNull
    public final Uri getTrustedBiddingUri() {
        return this.f14533a;
    }

    public int hashCode() {
        return (this.f14533a.hashCode() * 31) + this.f14534b.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrustedBiddingData: trustedBiddingUri=" + this.f14533a + " trustedBiddingKeys=" + this.f14534b;
    }
}
