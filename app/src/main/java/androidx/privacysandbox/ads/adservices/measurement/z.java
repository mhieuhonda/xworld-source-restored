package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.WebSourceParams;
import android.annotation.SuppressLint;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14564b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        @NotNull
        public final List<WebSourceParams> convertWebSourceParams$ads_adservices_release(@NotNull List<z> request) {
            Intrinsics.checkNotNullParameter(request, "request");
            ArrayList arrayList = new ArrayList();
            for (z zVar : request) {
                w.a();
                WebSourceParams webSourceParamsBuild = v.a(zVar.getRegistrationUri()).setDebugKeyAllowed(zVar.getDebugKeyAllowed()).build();
                Intrinsics.checkNotNullExpressionValue(webSourceParamsBuild, "Builder(param.registrati…                 .build()");
                arrayList.add(webSourceParamsBuild);
            }
            return arrayList;
        }

        public a() {
        }
    }

    public z(@NotNull Uri registrationUri, boolean z10) {
        Intrinsics.checkNotNullParameter(registrationUri, "registrationUri");
        this.f14563a = registrationUri;
        this.f14564b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.f14563a, zVar.f14563a) && this.f14564b == zVar.f14564b;
    }

    public final boolean getDebugKeyAllowed() {
        return this.f14564b;
    }

    @NotNull
    public final Uri getRegistrationUri() {
        return this.f14563a;
    }

    public int hashCode() {
        return (this.f14563a.hashCode() * 31) + androidx.compose.animation.f.a(this.f14564b);
    }

    @NotNull
    public String toString() {
        return "WebSourceParams { RegistrationUri=" + this.f14563a + ", DebugKeyAllowed=" + this.f14564b + " }";
    }
}
