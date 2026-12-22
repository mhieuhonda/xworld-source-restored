package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.m0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q implements n, m0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f5772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m0 f5775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5783l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5784m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5785n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5786o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Orientation f5787p;

    public /* synthetic */ q(int[] iArr, int[] iArr2, float f10, m0 m0Var, boolean z10, boolean z11, boolean z12, int i10, List list, long j10, int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2, f10, m0Var, z10, z11, z12, i10, list, j10, i11, i12, i13, i14, i15);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getAfterContentPadding() {
        return this.f5785n;
    }

    @Override // androidx.compose.ui.layout.m0
    @NotNull
    public Map<androidx.compose.ui.layout.a, Integer> getAlignmentLines() {
        return this.f5775d.getAlignmentLines();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getBeforeContentPadding() {
        return this.f5784m;
    }

    public final boolean getCanScrollBackward() {
        return this.f5772a[0] != 0 || this.f5773b[0] > 0;
    }

    public final boolean getCanScrollForward() {
        return this.f5776e;
    }

    public final float getConsumedScroll() {
        return this.f5774c;
    }

    @NotNull
    public final int[] getFirstVisibleItemIndices() {
        return this.f5772a;
    }

    @NotNull
    public final int[] getFirstVisibleItemScrollOffsets() {
        return this.f5773b;
    }

    @Override // androidx.compose.ui.layout.m0
    public int getHeight() {
        return this.f5775d.getHeight();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getMainAxisItemSpacing() {
        return this.f5786o;
    }

    @NotNull
    public final m0 getMeasureResult() {
        return this.f5775d;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    @NotNull
    public Orientation getOrientation() {
        return this.f5787p;
    }

    public final boolean getRemeasureNeeded() {
        return this.f5778g;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getTotalItemsCount() {
        return this.f5779h;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getViewportEndOffset() {
        return this.f5783l;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    /* JADX INFO: renamed from: getViewportSize-YbymL2g */
    public long mo760getViewportSizeYbymL2g() {
        return this.f5781j;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    public int getViewportStartOffset() {
        return this.f5782k;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.n
    @NotNull
    public List<r> getVisibleItemsInfo() {
        return this.f5780i;
    }

    @Override // androidx.compose.ui.layout.m0
    public int getWidth() {
        return this.f5775d.getWidth();
    }

    public final boolean isVertical() {
        return this.f5777f;
    }

    @Override // androidx.compose.ui.layout.m0
    public void placeChildren() {
        this.f5775d.placeChildren();
    }

    public final void setCanScrollForward(boolean z10) {
        this.f5776e = z10;
    }

    public final void setConsumedScroll(float f10) {
        this.f5774c = f10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a9, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryToApplyScrollWithoutRemeasure(int r9) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.q.tryToApplyScrollWithoutRemeasure(int):boolean");
    }

    public q(int[] iArr, int[] iArr2, float f10, m0 m0Var, boolean z10, boolean z11, boolean z12, int i10, List list, long j10, int i11, int i12, int i13, int i14, int i15) {
        this.f5772a = iArr;
        this.f5773b = iArr2;
        this.f5774c = f10;
        this.f5775d = m0Var;
        this.f5776e = z10;
        this.f5777f = z11;
        this.f5778g = z12;
        this.f5779h = i10;
        this.f5780i = list;
        this.f5781j = j10;
        this.f5782k = i11;
        this.f5783l = i12;
        this.f5784m = i13;
        this.f5785n = i14;
        this.f5786o = i15;
        this.f5787p = z11 ? Orientation.Vertical : Orientation.Horizontal;
    }
}
