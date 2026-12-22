package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.GetAdSelectionDataRequest;
import android.annotation.SuppressLint;
import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.p f14498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14499b;

    public static final class a {

        @NotNull
        public static final C0213a Companion = new C0213a(null);

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.adselection.o0$a$a, reason: collision with other inner class name */
        public static final class C0213a {
            public /* synthetic */ C0213a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final GetAdSelectionDataRequest convertGetAdSelectionDataRequest(@NotNull o0 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                GetAdSelectionDataRequest getAdSelectionDataRequestBuild = n0.a().setSeller(request.getSeller().convertToAdServices$ads_adservices_release()).build();
                Intrinsics.checkNotNullExpressionValue(getAdSelectionDataRequestBuild, "Builder()\n              …                 .build()");
                return getAdSelectionDataRequestBuild;
            }

            public C0213a() {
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
            public final GetAdSelectionDataRequest convertGetAdSelectionDataRequest(@NotNull o0 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                GetAdSelectionDataRequest getAdSelectionDataRequestBuild = n0.a().setSeller(request.getSeller().convertToAdServices$ads_adservices_release()).setCoordinatorOriginUri(request.getCoordinatorOriginUri()).build();
                Intrinsics.checkNotNullExpressionValue(getAdSelectionDataRequestBuild, "Builder()\n              …                 .build()");
                return getAdSelectionDataRequestBuild;
            }

            public a() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o0(@NotNull y5.p seller) {
        this(seller, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(seller, "seller");
    }

    public static /* synthetic */ void getCoordinatorOriginUri$annotations() {
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public final GetAdSelectionDataRequest convertToAdServices$ads_adservices_release() {
        z5.a aVar = z5.a.INSTANCE;
        return (aVar.adServicesVersion() >= 12 || aVar.extServicesVersionS() >= 12) ? b.Companion.convertGetAdSelectionDataRequest(this) : a.Companion.convertGetAdSelectionDataRequest(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Intrinsics.areEqual(this.f14498a, o0Var.f14498a) && Intrinsics.areEqual(this.f14499b, o0Var.f14499b);
    }

    public final Uri getCoordinatorOriginUri() {
        return this.f14499b;
    }

    @NotNull
    public final y5.p getSeller() {
        return this.f14498a;
    }

    public int hashCode() {
        int iHashCode = this.f14498a.hashCode() * 31;
        Uri uri = this.f14499b;
        return iHashCode + (uri != null ? uri.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetAdSelectionDataRequest: seller=" + this.f14498a + ", coordinatorOriginUri=" + this.f14499b;
    }

    public o0(@NotNull y5.p seller, Uri uri) {
        Intrinsics.checkNotNullParameter(seller, "seller");
        this.f14498a = seller;
        this.f14499b = uri;
    }

    public /* synthetic */ o0(y5.p pVar, Uri uri, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, (i10 & 2) != 0 ? null : uri);
    }
}
