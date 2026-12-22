package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionOutcome;
import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final h0 NO_OUTCOME;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14484b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNO_OUTCOME$annotations() {
        }

        public a() {
        }
    }

    static {
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        NO_OUTCOME = new h0(0L, EMPTY);
    }

    public h0(long j10, @NotNull Uri renderUri) {
        Intrinsics.checkNotNullParameter(renderUri, "renderUri");
        this.f14483a = j10;
        this.f14484b = renderUri;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f14483a == h0Var.f14483a && Intrinsics.areEqual(this.f14484b, h0Var.f14484b);
    }

    public final long getAdSelectionId() {
        return this.f14483a;
    }

    @NotNull
    public final Uri getRenderUri() {
        return this.f14484b;
    }

    public final boolean hasOutcome() {
        return !Intrinsics.areEqual(this, NO_OUTCOME);
    }

    public int hashCode() {
        return (a2.k.a(this.f14483a) * 31) + this.f14484b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.f14483a + ", renderUri=" + this.f14484b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h0(@NotNull AdSelectionOutcome response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long adSelectionId = response.getAdSelectionId();
        Uri renderUri = response.getRenderUri();
        Intrinsics.checkNotNullExpressionValue(renderUri, "response.renderUri");
        this(adSelectionId, renderUri);
    }
}
