package y5;

import android.adservices.common.AdData;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.util.Log;
import java.util.Set;
import kotlin.collections.m1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f47840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f47842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f47843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47844e;

    public static final class a {

        @NotNull
        public static final C0711a Companion = new C0711a(null);

        /* JADX INFO: renamed from: y5.h$a$a, reason: collision with other inner class name */
        public static final class C0711a {
            public /* synthetic */ C0711a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final AdData convertAdData(@NotNull h adData) {
                Intrinsics.checkNotNullParameter(adData, "adData");
                AdData.Builder adCounterKeys = y5.a.a().setMetadata(adData.getMetadata()).setRenderUri(adData.getRenderUri()).setAdCounterKeys(adData.getAdCounterKeys());
                l adFilters = adData.getAdFilters();
                AdData adDataBuild = adCounterKeys.setAdFilters(adFilters != null ? adFilters.convertToAdServices$ads_adservices_release() : null).setAdRenderId(adData.getAdRenderId()).build();
                Intrinsics.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            public C0711a() {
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
            public final AdData convertAdData(@NotNull h adData) {
                Intrinsics.checkNotNullParameter(adData, "adData");
                if (!adData.getAdCounterKeys().isEmpty()) {
                    Log.w("AdData", "adCounterKeys is ignored. Min version to use adCounterKeys is API 33 ext 8 or API 31/32 ext 9");
                }
                if (adData.getAdFilters() != null) {
                    Log.w("AdData", "adFilters is ignored. Min version to use adFilters is API 33 ext 8 or API 31/32 ext 9");
                }
                if (adData.getAdRenderId() != null) {
                    Log.w("AdData", "adRenderId is ignored. Min version to use adRenderId is API 31 ext 10");
                }
                AdData adDataBuild = y5.a.a().setMetadata(adData.getMetadata()).setRenderUri(adData.getRenderUri()).build();
                Intrinsics.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            public a() {
            }
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final AdData convertAdData(@NotNull h adData) {
                Intrinsics.checkNotNullParameter(adData, "adData");
                if (adData.getAdRenderId() != null) {
                    Log.w("AdData", "adRenderId is ignored. Min version to use adRenderId is API 31 ext 10");
                }
                AdData.Builder adCounterKeys = y5.a.a().setMetadata(adData.getMetadata()).setRenderUri(adData.getRenderUri()).setAdCounterKeys(adData.getAdCounterKeys());
                l adFilters = adData.getAdFilters();
                AdData adDataBuild = adCounterKeys.setAdFilters(adFilters != null ? adFilters.convertToAdServices$ads_adservices_release() : null).build();
                Intrinsics.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            public a() {
            }
        }
    }

    public h(@NotNull Uri renderUri, @NotNull String metadata, @NotNull Set<Integer> adCounterKeys, l lVar, String str) {
        Intrinsics.checkNotNullParameter(renderUri, "renderUri");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(adCounterKeys, "adCounterKeys");
        this.f47840a = renderUri;
        this.f47841b = metadata;
        this.f47842c = adCounterKeys;
        this.f47843d = lVar;
        this.f47844e = str;
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public final AdData convertToAdServices$ads_adservices_release() {
        z5.a aVar = z5.a.INSTANCE;
        return (aVar.adServicesVersion() >= 10 || aVar.extServicesVersionS() >= 10) ? a.Companion.convertAdData(this) : (aVar.adServicesVersion() >= 8 || aVar.extServicesVersionS() >= 9) ? c.Companion.convertAdData(this) : b.Companion.convertAdData(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f47840a, hVar.f47840a) && Intrinsics.areEqual(this.f47841b, hVar.f47841b) && Intrinsics.areEqual(this.f47842c, hVar.f47842c) && Intrinsics.areEqual(this.f47843d, hVar.f47843d) && Intrinsics.areEqual(this.f47844e, hVar.f47844e);
    }

    @NotNull
    public final Set<Integer> getAdCounterKeys() {
        return this.f47842c;
    }

    public final l getAdFilters() {
        return this.f47843d;
    }

    public final String getAdRenderId() {
        return this.f47844e;
    }

    @NotNull
    public final String getMetadata() {
        return this.f47841b;
    }

    @NotNull
    public final Uri getRenderUri() {
        return this.f47840a;
    }

    public int hashCode() {
        int iHashCode = ((((this.f47840a.hashCode() * 31) + this.f47841b.hashCode()) * 31) + this.f47842c.hashCode()) * 31;
        l lVar = this.f47843d;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        String str = this.f47844e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdData: renderUri=" + this.f47840a + ", metadata='" + this.f47841b + "', adCounterKeys=" + this.f47842c + ", adFilters=" + this.f47843d + ", adRenderId=" + this.f47844e;
    }

    public /* synthetic */ h(Uri uri, String str, Set set, l lVar, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, str, (i10 & 4) != 0 ? m1.emptySet() : set, (i10 & 8) != 0 ? null : lVar, (i10 & 16) != 0 ? null : str2);
    }

    public /* synthetic */ h(Uri uri, String str, Set set, l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, str, (i10 & 4) != 0 ? m1.emptySet() : set, (i10 & 8) != 0 ? null : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Uri renderUri, @NotNull String metadata, @NotNull Set<Integer> adCounterKeys, l lVar) {
        this(renderUri, metadata, adCounterKeys, lVar, null);
        Intrinsics.checkNotNullParameter(renderUri, "renderUri");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(adCounterKeys, "adCounterKeys");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Uri renderUri, @NotNull String metadata) {
        this(renderUri, metadata, m1.emptySet(), null);
        Intrinsics.checkNotNullParameter(renderUri, "renderUri");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }
}
