package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.WebSourceRegistrationRequest;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.view.InputEvent;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputEvent f14547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f14548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f14549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f14550f;

    public h0(@NotNull List<z> webSourceParams, @NotNull Uri topOriginUri, InputEvent inputEvent, Uri uri, Uri uri2, Uri uri3) {
        Intrinsics.checkNotNullParameter(webSourceParams, "webSourceParams");
        Intrinsics.checkNotNullParameter(topOriginUri, "topOriginUri");
        this.f14545a = webSourceParams;
        this.f14546b = topOriginUri;
        this.f14547c = inputEvent;
        this.f14548d = uri;
        this.f14549e = uri2;
        this.f14550f = uri3;
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @NotNull
    public final WebSourceRegistrationRequest convertToAdServices$ads_adservices_release() {
        g0.a();
        WebSourceRegistrationRequest webSourceRegistrationRequestBuild = f0.a(z.Companion.convertWebSourceParams$ads_adservices_release(this.f14545a), this.f14546b).setWebDestination(this.f14549e).setAppDestination(this.f14548d).setInputEvent(this.f14547c).setVerifiedDestination(this.f14550f).build();
        Intrinsics.checkNotNullExpressionValue(webSourceRegistrationRequestBuild, "Builder(\n               …ion)\n            .build()");
        return webSourceRegistrationRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.areEqual(this.f14545a, h0Var.f14545a) && Intrinsics.areEqual(this.f14549e, h0Var.f14549e) && Intrinsics.areEqual(this.f14548d, h0Var.f14548d) && Intrinsics.areEqual(this.f14546b, h0Var.f14546b) && Intrinsics.areEqual(this.f14547c, h0Var.f14547c) && Intrinsics.areEqual(this.f14550f, h0Var.f14550f);
    }

    public final Uri getAppDestination() {
        return this.f14548d;
    }

    public final InputEvent getInputEvent() {
        return this.f14547c;
    }

    @NotNull
    public final Uri getTopOriginUri() {
        return this.f14546b;
    }

    public final Uri getVerifiedDestination() {
        return this.f14550f;
    }

    public final Uri getWebDestination() {
        return this.f14549e;
    }

    @NotNull
    public final List<z> getWebSourceParams() {
        return this.f14545a;
    }

    public int hashCode() {
        int iHashCode = (this.f14545a.hashCode() * 31) + this.f14546b.hashCode();
        InputEvent inputEvent = this.f14547c;
        if (inputEvent != null) {
            iHashCode = (iHashCode * 31) + inputEvent.hashCode();
        }
        Uri uri = this.f14548d;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f14549e;
        if (uri2 != null) {
            iHashCode = (iHashCode * 31) + uri2.hashCode();
        }
        int iHashCode2 = (iHashCode * 31) + this.f14546b.hashCode();
        InputEvent inputEvent2 = this.f14547c;
        if (inputEvent2 != null) {
            iHashCode2 = (iHashCode2 * 31) + inputEvent2.hashCode();
        }
        Uri uri3 = this.f14550f;
        return uri3 != null ? (iHashCode2 * 31) + uri3.hashCode() : iHashCode2;
    }

    @NotNull
    public String toString() {
        return "WebSourceRegistrationRequest { " + ("WebSourceParams=[" + this.f14545a + "], TopOriginUri=" + this.f14546b + ", InputEvent=" + this.f14547c + ", AppDestination=" + this.f14548d + ", WebDestination=" + this.f14549e + ", VerifiedDestination=" + this.f14550f) + " }";
    }

    public /* synthetic */ h0(List list, Uri uri, InputEvent inputEvent, Uri uri2, Uri uri3, Uri uri4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, uri, (i10 & 4) != 0 ? null : inputEvent, (i10 & 8) != 0 ? null : uri2, (i10 & 16) != 0 ? null : uri3, (i10 & 32) != 0 ? null : uri4);
    }
}
