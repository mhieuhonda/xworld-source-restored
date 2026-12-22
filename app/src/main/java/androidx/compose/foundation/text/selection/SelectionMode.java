package androidx.compose.foundation.text.selection;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0004H ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "Lz3/h;", "Lz3/f;", "offset", "", "containsInclusive-Uv8p0NA", "(Lz3/h;J)Z", "containsInclusive", "position", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLz3/h;)I", "compare", TJAdUnitConstants.String.VIDEO_START, "end", "isSelected-2x9bVx0$foundation_release", "(Lz3/h;JJ)Z", "isSelected", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum SelectionMode {
    Vertical { // from class: androidx.compose.foundation.text.selection.SelectionMode.Vertical
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo972compare3MmeM6k$foundation_release(long position, @NotNull z3.h bounds) {
            if (w.m1008containsInclusiveUv8p0NA(bounds, position)) {
                return 0;
            }
            if (z3.f.m6848getYimpl(position) < bounds.getTop()) {
                return -1;
            }
            return (z3.f.m6847getXimpl(position) >= bounds.getLeft() || z3.f.m6848getYimpl(position) >= bounds.getBottom()) ? 1 : -1;
        }
    },
    Horizontal { // from class: androidx.compose.foundation.text.selection.SelectionMode.Horizontal
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo972compare3MmeM6k$foundation_release(long position, @NotNull z3.h bounds) {
            if (w.m1008containsInclusiveUv8p0NA(bounds, position)) {
                return 0;
            }
            if (z3.f.m6847getXimpl(position) < bounds.getLeft()) {
                return -1;
            }
            return (z3.f.m6848getYimpl(position) >= bounds.getTop() || z3.f.m6847getXimpl(position) >= bounds.getRight()) ? 1 : -1;
        }
    };

    /* synthetic */ SelectionMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    private final boolean m971containsInclusiveUv8p0NA(z3.h hVar, long j10) {
        float left = hVar.getLeft();
        float right = hVar.getRight();
        float fM6847getXimpl = z3.f.m6847getXimpl(j10);
        if (left > fM6847getXimpl || fM6847getXimpl > right) {
            return false;
        }
        float top = hVar.getTop();
        float bottom = hVar.getBottom();
        float fM6848getYimpl = z3.f.m6848getYimpl(j10);
        return top <= fM6848getYimpl && fM6848getYimpl <= bottom;
    }

    /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release, reason: not valid java name */
    public abstract int mo972compare3MmeM6k$foundation_release(long position, @NotNull z3.h bounds);

    /* JADX INFO: renamed from: isSelected-2x9bVx0$foundation_release, reason: not valid java name */
    public final boolean m973isSelected2x9bVx0$foundation_release(@NotNull z3.h bounds, long start, long end) {
        if (m971containsInclusiveUv8p0NA(bounds, start) || m971containsInclusiveUv8p0NA(bounds, end)) {
            return true;
        }
        return (mo972compare3MmeM6k$foundation_release(start, bounds) > 0) ^ (mo972compare3MmeM6k$foundation_release(end, bounds) > 0);
    }
}
