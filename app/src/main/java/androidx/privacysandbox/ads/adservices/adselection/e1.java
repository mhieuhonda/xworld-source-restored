package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.ReportImpressionRequest;
import android.annotation.SuppressLint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f14482b;

    public static final class a {

        @NotNull
        public static final C0212a Companion = new C0212a(null);

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.adselection.e1$a$a, reason: collision with other inner class name */
        public static final class C0212a {
            public /* synthetic */ C0212a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ReportImpressionRequest convertReportImpressionRequest(@NotNull e1 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                if (Intrinsics.areEqual(request.getAdSelectionConfig(), j.Companion.getEMPTY())) {
                    d1.a();
                    return b1.a(request.getAdSelectionId());
                }
                d1.a();
                return c1.a(request.getAdSelectionId(), request.getAdSelectionConfig().convertToAdServices$ads_adservices_release());
            }

            public C0212a() {
            }
        }
    }

    public static final class b {

        @NotNull
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ReportImpressionRequest convertReportImpressionRequest(@NotNull e1 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                if (Intrinsics.areEqual(request.getAdSelectionConfig(), j.Companion.getEMPTY())) {
                    throw new UnsupportedOperationException("adSelectionConfig is mandatory forAPI versions lower than ext 10");
                }
                d1.a();
                return c1.a(request.getAdSelectionId(), request.getAdSelectionConfig().convertToAdServices$ads_adservices_release());
            }

            public a() {
            }
        }
    }

    public e1(long j10, @NotNull j adSelectionConfig) {
        Intrinsics.checkNotNullParameter(adSelectionConfig, "adSelectionConfig");
        this.f14481a = j10;
        this.f14482b = adSelectionConfig;
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public final ReportImpressionRequest convertToAdServices$ads_adservices_release() {
        z5.a aVar = z5.a.INSTANCE;
        return (aVar.adServicesVersion() >= 10 || aVar.extServicesVersionS() >= 10) ? a.Companion.convertReportImpressionRequest(this) : b.Companion.convertReportImpressionRequest(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f14481a == e1Var.f14481a && Intrinsics.areEqual(this.f14482b, e1Var.f14482b);
    }

    @NotNull
    public final j getAdSelectionConfig() {
        return this.f14482b;
    }

    public final long getAdSelectionId() {
        return this.f14481a;
    }

    public int hashCode() {
        return (a2.k.a(this.f14481a) * 31) + this.f14482b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReportImpressionRequest: adSelectionId=" + this.f14481a + ", adSelectionConfig=" + this.f14482b;
    }

    public e1(long j10) {
        this(j10, j.Companion.getEMPTY());
    }
}
