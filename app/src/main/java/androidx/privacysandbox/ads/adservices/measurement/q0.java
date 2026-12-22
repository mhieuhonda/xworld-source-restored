package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14560b;

    public q0(@NotNull List<m0> webTriggerParams, @NotNull Uri destination) {
        Intrinsics.checkNotNullParameter(webTriggerParams, "webTriggerParams");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f14559a = webTriggerParams;
        this.f14560b = destination;
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @NotNull
    public final WebTriggerRegistrationRequest convertToAdServices$ads_adservices_release() {
        p0.a();
        WebTriggerRegistrationRequest webTriggerRegistrationRequestBuild = o0.a(m0.Companion.convertWebTriggerParams$ads_adservices_release(this.f14559a), this.f14560b).build();
        Intrinsics.checkNotNullExpressionValue(webTriggerRegistrationRequestBuild, "Builder(\n               …   )\n            .build()");
        return webTriggerRegistrationRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.areEqual(this.f14559a, q0Var.f14559a) && Intrinsics.areEqual(this.f14560b, q0Var.f14560b);
    }

    @NotNull
    public final Uri getDestination() {
        return this.f14560b;
    }

    @NotNull
    public final List<m0> getWebTriggerParams() {
        return this.f14559a;
    }

    public int hashCode() {
        return (this.f14559a.hashCode() * 31) + this.f14560b.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebTriggerRegistrationRequest { WebTriggerParams=" + this.f14559a + ", Destination=" + this.f14560b;
    }
}
