package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.WebTriggerParams;
import android.annotation.SuppressLint;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14558b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        @NotNull
        public final List<WebTriggerParams> convertWebTriggerParams$ads_adservices_release(@NotNull List<m0> request) {
            Intrinsics.checkNotNullParameter(request, "request");
            ArrayList arrayList = new ArrayList();
            for (m0 m0Var : request) {
                j0.a();
                WebTriggerParams webTriggerParamsBuild = i0.a(m0Var.getRegistrationUri()).setDebugKeyAllowed(m0Var.getDebugKeyAllowed()).build();
                Intrinsics.checkNotNullExpressionValue(webTriggerParamsBuild, "Builder(param.registrati…                 .build()");
                arrayList.add(webTriggerParamsBuild);
            }
            return arrayList;
        }

        public a() {
        }
    }

    public m0(@NotNull Uri registrationUri, boolean z10) {
        Intrinsics.checkNotNullParameter(registrationUri, "registrationUri");
        this.f14557a = registrationUri;
        this.f14558b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(this.f14557a, m0Var.f14557a) && this.f14558b == m0Var.f14558b;
    }

    public final boolean getDebugKeyAllowed() {
        return this.f14558b;
    }

    @NotNull
    public final Uri getRegistrationUri() {
        return this.f14557a;
    }

    public int hashCode() {
        return (this.f14557a.hashCode() * 31) + androidx.compose.animation.f.a(this.f14558b);
    }

    @NotNull
    public String toString() {
        return "WebTriggerParams { RegistrationUri=" + this.f14557a + ", DebugKeyAllowed=" + this.f14558b + " }";
    }
}
