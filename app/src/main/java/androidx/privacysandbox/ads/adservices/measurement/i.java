package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.DeletionRequest;
import android.annotation.SuppressLint;
import android.net.Uri;
import j$.time.Instant;
import j$.time.TimeConversions;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    @NotNull
    public static final a Companion = new a(null);
    public static final int DELETION_MODE_ALL = 0;
    public static final int DELETION_MODE_EXCLUDE_INTERNAL_DATA = 1;
    public static final int MATCH_BEHAVIOR_DELETE = 0;
    public static final int MATCH_BEHAVIOR_PRESERVE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Instant f14553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Instant f14554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f14555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f14556f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public i(int i10, int i11, @NotNull Instant start, @NotNull Instant end, @NotNull List<? extends Uri> domainUris, @NotNull List<? extends Uri> originUris) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(domainUris, "domainUris");
        Intrinsics.checkNotNullParameter(originUris, "originUris");
        this.f14551a = i10;
        this.f14552b = i11;
        this.f14553c = start;
        this.f14554d = end;
        this.f14555e = domainUris;
        this.f14556f = originUris;
    }

    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @NotNull
    public final DeletionRequest convertToAdServices$ads_adservices_release() {
        DeletionRequest deletionRequestBuild = h.a().setDeletionMode(this.f14551a).setMatchBehavior(this.f14552b).setStart(TimeConversions.convert(this.f14553c)).setEnd(TimeConversions.convert(this.f14554d)).setDomainUris(this.f14555e).setOriginUris(this.f14556f).build();
        Intrinsics.checkNotNullExpressionValue(deletionRequestBuild, "Builder()\n            .s…ris)\n            .build()");
        return deletionRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f14551a == iVar.f14551a && Intrinsics.areEqual(new HashSet(this.f14555e), new HashSet(iVar.f14555e)) && Intrinsics.areEqual(new HashSet(this.f14556f), new HashSet(iVar.f14556f)) && Intrinsics.areEqual(this.f14553c, iVar.f14553c) && Intrinsics.areEqual(this.f14554d, iVar.f14554d) && this.f14552b == iVar.f14552b;
    }

    public final int getDeletionMode() {
        return this.f14551a;
    }

    @NotNull
    public final List<Uri> getDomainUris() {
        return this.f14555e;
    }

    @NotNull
    public final Instant getEnd() {
        return this.f14554d;
    }

    public final int getMatchBehavior() {
        return this.f14552b;
    }

    @NotNull
    public final List<Uri> getOriginUris() {
        return this.f14556f;
    }

    @NotNull
    public final Instant getStart() {
        return this.f14553c;
    }

    public int hashCode() {
        return (((((((((this.f14551a * 31) + this.f14555e.hashCode()) * 31) + this.f14556f.hashCode()) * 31) + this.f14553c.hashCode()) * 31) + this.f14554d.hashCode()) * 31) + this.f14552b;
    }

    @NotNull
    public String toString() {
        return "DeletionRequest { DeletionMode=" + (this.f14551a == 0 ? "DELETION_MODE_ALL" : "DELETION_MODE_EXCLUDE_INTERNAL_DATA") + ", MatchBehavior=" + (this.f14552b == 0 ? "MATCH_BEHAVIOR_DELETE" : "MATCH_BEHAVIOR_PRESERVE") + ", Start=" + this.f14553c + ", End=" + this.f14554d + ", DomainUris=" + this.f14555e + ", OriginUris=" + this.f14556f + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i(int i10, int i11, Instant MIN, Instant MAX, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i12 & 4) != 0) {
            MIN = Instant.MIN;
            Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        }
        Instant instant = MIN;
        if ((i12 & 8) != 0) {
            MAX = Instant.MAX;
            Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        }
        this(i10, i11, instant, MAX, (i12 & 16) != 0 ? kotlin.collections.f0.emptyList() : list, (i12 & 32) != 0 ? kotlin.collections.f0.emptyList() : list2);
    }
}
