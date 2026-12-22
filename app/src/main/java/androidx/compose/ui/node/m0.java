package androidx.compose.ui.node;

import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 extends androidx.compose.ui.layout.h1 implements q0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1.a f9625h = PlaceableKt.PlacementScope(this);

    public static final class a implements androidx.compose.ui.layout.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f9626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f9627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f9628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f9629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ m0 f9630e;

        public a(int i10, int i11, Map map, Function1 function1, m0 m0Var) {
            this.f9626a = i10;
            this.f9627b = i11;
            this.f9628c = map;
            this.f9629d = function1;
            this.f9630e = m0Var;
        }

        @Override // androidx.compose.ui.layout.m0
        @NotNull
        public Map<androidx.compose.ui.layout.a, Integer> getAlignmentLines() {
            return this.f9628c;
        }

        @Override // androidx.compose.ui.layout.m0
        public int getHeight() {
            return this.f9627b;
        }

        @Override // androidx.compose.ui.layout.m0
        public int getWidth() {
            return this.f9626a;
        }

        @Override // androidx.compose.ui.layout.m0
        public void placeChildren() {
            this.f9629d.invoke(this.f9630e.getPlacementScope());
        }
    }

    public static /* synthetic */ void isLookingAhead$annotations() {
    }

    public abstract int calculateAlignmentLine(@NotNull androidx.compose.ui.layout.a aVar);

    @Override // androidx.compose.ui.layout.h1, androidx.compose.ui.layout.q0
    public final int get(@NotNull androidx.compose.ui.layout.a aVar) {
        int iCalculateAlignmentLine;
        if (getHasMeasureResult() && (iCalculateAlignmentLine = calculateAlignmentLine(aVar)) != Integer.MIN_VALUE) {
            return iCalculateAlignmentLine + (aVar instanceof androidx.compose.ui.layout.t1 ? o4.q.m5720getXimpl(m3005getApparentToRealOffsetnOccac()) : o4.q.m5721getYimpl(m3005getApparentToRealOffsetnOccac()));
        }
        return Integer.MIN_VALUE;
    }

    @NotNull
    public abstract androidx.compose.ui.node.a getAlignmentLinesOwner();

    public abstract m0 getChild();

    @NotNull
    public abstract androidx.compose.ui.layout.s getCoordinates();

    public abstract /* synthetic */ float getDensity();

    public abstract /* synthetic */ float getFontScale();

    public abstract boolean getHasMeasureResult();

    @NotNull
    public abstract /* synthetic */ LayoutDirection getLayoutDirection();

    @NotNull
    public abstract LayoutNode getLayoutNode();

    @NotNull
    public abstract androidx.compose.ui.layout.m0 getMeasureResult$ui_release();

    public abstract m0 getParent();

    @Override // androidx.compose.ui.layout.h1, androidx.compose.ui.layout.q0, androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public /* bridge */ /* synthetic */ Object getParentData() {
        return androidx.compose.ui.layout.p0.a(this);
    }

    @NotNull
    public final h1.a getPlacementScope() {
        return this.f9625h;
    }

    /* JADX INFO: renamed from: getPosition-nOcc-ac */
    public abstract long mo3081getPositionnOccac();

    public final void invalidateAlignmentLinesFromPositionChange(@NotNull NodeCoordinator nodeCoordinator) {
        AlignmentLines alignmentLines;
        NodeCoordinator wrapped$ui_release = nodeCoordinator.getWrapped$ui_release();
        if (!Intrinsics.areEqual(wrapped$ui_release != null ? wrapped$ui_release.getLayoutNode() : null, nodeCoordinator.getLayoutNode())) {
            nodeCoordinator.getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            return;
        }
        androidx.compose.ui.node.a parentAlignmentLinesOwner = nodeCoordinator.getAlignmentLinesOwner().getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null || (alignmentLines = parentAlignmentLinesOwner.getAlignmentLines()) == null) {
            return;
        }
        alignmentLines.onAlignmentsChanged();
    }

    @Override // androidx.compose.ui.node.q0, androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p
    public boolean isLookingAhead() {
        return false;
    }

    public final boolean isPlacingForAlignment$ui_release() {
        return this.f9624g;
    }

    public final boolean isShallowPlacing$ui_release() {
        return this.f9623f;
    }

    @Override // androidx.compose.ui.node.q0, androidx.compose.ui.layout.o0
    @NotNull
    public androidx.compose.ui.layout.m0 layout(int i10, int i11, @NotNull Map<androidx.compose.ui.layout.a, Integer> map, @NotNull Function1<? super h1.a, Unit> function1) {
        return new a(i10, i11, map, function1, this);
    }

    public abstract void replace$ui_release();

    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10) {
        return o4.d.a(this, j10);
    }

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10) {
        return o4.d.b(this, f10);
    }

    public final void setPlacingForAlignment$ui_release(boolean z10) {
        this.f9624g = z10;
    }

    public final void setShallowPlacing$ui_release(boolean z10) {
        this.f9623f = z10;
    }

    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10) {
        return o4.n.a(this, j10);
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10) {
        return o4.d.d(this, f10);
    }

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10) {
        return o4.d.f(this, j10);
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    public /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10) {
        return o4.d.g(this, j10);
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    public /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10) {
        return o4.d.h(this, f10);
    }

    @NotNull
    public /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar) {
        return o4.d.i(this, lVar);
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10) {
        return o4.d.j(this, j10);
    }

    /* JADX INFO: renamed from: toSp-0xMU5do */
    public /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10) {
        return o4.n.b(this, f10);
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return o4.d.l(this, f10);
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10) {
        return o4.d.e(this, i10);
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10) {
        return o4.d.m(this, i10);
    }
}
