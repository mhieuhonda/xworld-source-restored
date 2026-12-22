package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.e0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6369c;

    public static final class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResolvedTextDirection f6370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6372c;

        public a(@NotNull ResolvedTextDirection resolvedTextDirection, int i10, long j10) {
            this.f6370a = resolvedTextDirection;
            this.f6371b = i10;
            this.f6372c = j10;
        }

        public static /* synthetic */ a copy$default(a aVar, ResolvedTextDirection resolvedTextDirection, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                resolvedTextDirection = aVar.f6370a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f6371b;
            }
            if ((i11 & 4) != 0) {
                j10 = aVar.f6372c;
            }
            return aVar.copy(resolvedTextDirection, i10, j10);
        }

        @NotNull
        public final ResolvedTextDirection component1() {
            return this.f6370a;
        }

        public final int component2() {
            return this.f6371b;
        }

        public final long component3() {
            return this.f6372c;
        }

        @NotNull
        public final a copy(@NotNull ResolvedTextDirection resolvedTextDirection, int i10, long j10) {
            return new a(resolvedTextDirection, i10, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6370a == aVar.f6370a && this.f6371b == aVar.f6371b && this.f6372c == aVar.f6372c;
        }

        @NotNull
        public final ResolvedTextDirection getDirection() {
            return this.f6370a;
        }

        public final int getOffset() {
            return this.f6371b;
        }

        public final long getSelectableId() {
            return this.f6372c;
        }

        public int hashCode() {
            return (((this.f6370a.hashCode() * 31) + this.f6371b) * 31) + a2.k.a(this.f6372c);
        }

        @NotNull
        public String toString() {
            return "AnchorInfo(direction=" + this.f6370a + ", offset=" + this.f6371b + ", selectableId=" + this.f6372c + ')';
        }
    }

    public l(@NotNull a aVar, @NotNull a aVar2, boolean z10) {
        this.f6367a = aVar;
        this.f6368b = aVar2;
        this.f6369c = z10;
    }

    public static /* synthetic */ l copy$default(l lVar, a aVar, a aVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = lVar.f6367a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = lVar.f6368b;
        }
        if ((i10 & 4) != 0) {
            z10 = lVar.f6369c;
        }
        return lVar.copy(aVar, aVar2, z10);
    }

    @NotNull
    public final a component1() {
        return this.f6367a;
    }

    @NotNull
    public final a component2() {
        return this.f6368b;
    }

    public final boolean component3() {
        return this.f6369c;
    }

    @NotNull
    public final l copy(@NotNull a aVar, @NotNull a aVar2, boolean z10) {
        return new l(aVar, aVar2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f6367a, lVar.f6367a) && Intrinsics.areEqual(this.f6368b, lVar.f6368b) && this.f6369c == lVar.f6369c;
    }

    @NotNull
    public final a getEnd() {
        return this.f6368b;
    }

    public final boolean getHandlesCrossed() {
        return this.f6369c;
    }

    @NotNull
    public final a getStart() {
        return this.f6367a;
    }

    public int hashCode() {
        return (((this.f6367a.hashCode() * 31) + this.f6368b.hashCode()) * 31) + androidx.compose.animation.f.a(this.f6369c);
    }

    @NotNull
    public final l merge(l lVar) {
        if (lVar == null) {
            return this;
        }
        boolean z10 = this.f6369c;
        if (z10 || lVar.f6369c) {
            return new l(lVar.f6369c ? lVar.f6367a : lVar.f6368b, z10 ? this.f6368b : this.f6367a, true);
        }
        return copy$default(this, null, lVar.f6368b, false, 5, null);
    }

    @NotNull
    public String toString() {
        return "Selection(start=" + this.f6367a + ", end=" + this.f6368b + ", handlesCrossed=" + this.f6369c + ')';
    }

    /* JADX INFO: renamed from: toTextRange-d9O1mEE, reason: not valid java name */
    public final long m999toTextRanged9O1mEE() {
        return e0.TextRange(this.f6367a.getOffset(), this.f6368b.getOffset());
    }

    public /* synthetic */ l(a aVar, a aVar2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, (i10 & 4) != 0 ? false : z10);
    }
}
