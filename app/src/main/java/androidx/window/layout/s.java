package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.layout.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements r {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.core.b f15699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f15700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r.c f15701c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void validateFeatureBounds$window_release(@NotNull androidx.window.core.b bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            if (bounds.getWidth() == 0 && bounds.getHeight() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.getLeft() != 0 && bounds.getTop() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        public a() {
        }
    }

    public static final class b {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f15702b = new b("FOLD");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f15703c = new b("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15704a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final b getFOLD() {
                return b.f15702b;
            }

            @NotNull
            public final b getHINGE() {
                return b.f15703c;
            }

            public a() {
            }
        }

        public b(String str) {
            this.f15704a = str;
        }

        @NotNull
        public String toString() {
            return this.f15704a;
        }
    }

    public s(@NotNull androidx.window.core.b featureBounds, @NotNull b type, @NotNull r.c state) {
        Intrinsics.checkNotNullParameter(featureBounds, "featureBounds");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f15699a = featureBounds;
        this.f15700b = type;
        this.f15701c = state;
        Companion.validateFeatureBounds$window_release(featureBounds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(s.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.f15699a, sVar.f15699a) && Intrinsics.areEqual(this.f15700b, sVar.f15700b) && Intrinsics.areEqual(getState(), sVar.getState());
    }

    @Override // androidx.window.layout.r, androidx.window.layout.m
    @NotNull
    public Rect getBounds() {
        return this.f15699a.toRect();
    }

    @Override // androidx.window.layout.r
    @NotNull
    public r.a getOcclusionType() {
        return (this.f15699a.getWidth() == 0 || this.f15699a.getHeight() == 0) ? r.a.NONE : r.a.FULL;
    }

    @Override // androidx.window.layout.r
    @NotNull
    public r.b getOrientation() {
        return this.f15699a.getWidth() > this.f15699a.getHeight() ? r.b.HORIZONTAL : r.b.VERTICAL;
    }

    @Override // androidx.window.layout.r
    @NotNull
    public r.c getState() {
        return this.f15701c;
    }

    @NotNull
    public final b getType$window_release() {
        return this.f15700b;
    }

    public int hashCode() {
        return (((this.f15699a.hashCode() * 31) + this.f15700b.hashCode()) * 31) + getState().hashCode();
    }

    @Override // androidx.window.layout.r
    public boolean isSeparating() {
        b bVar = this.f15700b;
        b.a aVar = b.Companion;
        if (Intrinsics.areEqual(bVar, aVar.getHINGE())) {
            return true;
        }
        return Intrinsics.areEqual(this.f15700b, aVar.getFOLD()) && Intrinsics.areEqual(getState(), r.c.HALF_OPENED);
    }

    @NotNull
    public String toString() {
        return ((Object) s.class.getSimpleName()) + " { " + this.f15699a + ", type=" + this.f15700b + ", state=" + getState() + " }";
    }
}
