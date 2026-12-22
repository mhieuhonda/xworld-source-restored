package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6594e = new c(false, z3.f.Companion.m6862getUnspecifiedF1C5BW0(), ResolvedTextDirection.Ltr, false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ResolvedTextDirection f6597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6598d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c getHidden() {
            return c.f6594e;
        }

        public a() {
        }
    }

    public /* synthetic */ c(boolean z10, long j10, ResolvedTextDirection resolvedTextDirection, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, j10, resolvedTextDirection, z11);
    }

    /* JADX INFO: renamed from: copy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ c m1083copyubNVwUQ$default(c cVar, boolean z10, long j10, ResolvedTextDirection resolvedTextDirection, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cVar.f6595a;
        }
        if ((i10 & 2) != 0) {
            j10 = cVar.f6596b;
        }
        if ((i10 & 4) != 0) {
            resolvedTextDirection = cVar.f6597c;
        }
        if ((i10 & 8) != 0) {
            z11 = cVar.f6598d;
        }
        return cVar.m1085copyubNVwUQ(z10, j10, resolvedTextDirection, z11);
    }

    public final boolean component1() {
        return this.f6595a;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name */
    public final long m1084component2F1C5BW0() {
        return this.f6596b;
    }

    @NotNull
    public final ResolvedTextDirection component3() {
        return this.f6597c;
    }

    public final boolean component4() {
        return this.f6598d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ubNVwUQ, reason: not valid java name */
    public final c m1085copyubNVwUQ(boolean z10, long j10, @NotNull ResolvedTextDirection resolvedTextDirection, boolean z11) {
        return new c(z10, j10, resolvedTextDirection, z11, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f6595a == cVar.f6595a && z3.f.m6844equalsimpl0(this.f6596b, cVar.f6596b) && this.f6597c == cVar.f6597c && this.f6598d == cVar.f6598d;
    }

    @NotNull
    public final ResolvedTextDirection getDirection() {
        return this.f6597c;
    }

    public final boolean getHandlesCrossed() {
        return this.f6598d;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m1086getPositionF1C5BW0() {
        return this.f6596b;
    }

    public final boolean getVisible() {
        return this.f6595a;
    }

    public int hashCode() {
        return (((((androidx.compose.animation.f.a(this.f6595a) * 31) + z3.f.m6849hashCodeimpl(this.f6596b)) * 31) + this.f6597c.hashCode()) * 31) + androidx.compose.animation.f.a(this.f6598d);
    }

    @NotNull
    public String toString() {
        return "TextFieldHandleState(visible=" + this.f6595a + ", position=" + ((Object) z3.f.m6855toStringimpl(this.f6596b)) + ", direction=" + this.f6597c + ", handlesCrossed=" + this.f6598d + ')';
    }

    public c(boolean z10, long j10, ResolvedTextDirection resolvedTextDirection, boolean z11) {
        this.f6595a = z10;
        this.f6596b = j10;
        this.f6597c = resolvedTextDirection;
        this.f6598d = z11;
    }
}
