package androidx.compose.ui.layout;

import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q implements o0, p {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutDirection f9405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9406b;

    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f9407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f9408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f9409c;

        public a(int i10, int i11, Map map) {
            this.f9407a = i10;
            this.f9408b = i11;
            this.f9409c = map;
        }

        @Override // androidx.compose.ui.layout.m0
        @NotNull
        public Map<androidx.compose.ui.layout.a, Integer> getAlignmentLines() {
            return this.f9409c;
        }

        @Override // androidx.compose.ui.layout.m0
        public int getHeight() {
            return this.f9408b;
        }

        @Override // androidx.compose.ui.layout.m0
        public int getWidth() {
            return this.f9407a;
        }

        @Override // androidx.compose.ui.layout.m0
        public void placeChildren() {
        }
    }

    public q(@NotNull p pVar, @NotNull LayoutDirection layoutDirection) {
        this.f9405a = layoutDirection;
        this.f9406b = pVar;
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    public float getDensity() {
        return this.f9406b.getDensity();
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    public float getFontScale() {
        return this.f9406b.getFontScale();
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return this.f9405a;
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p
    public boolean isLookingAhead() {
        return this.f9406b.isLookingAhead();
    }

    @Override // androidx.compose.ui.layout.o0
    @NotNull
    public m0 layout(int i10, int i11, @NotNull Map<androidx.compose.ui.layout.a, Integer> map, @NotNull Function1<? super h1.a, Unit> function1) {
        return new a(i10, i11, map);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo22roundToPxR2X_6o(long j10) {
        return this.f9406b.mo22roundToPxR2X_6o(j10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo23roundToPx0680j_4(float f10) {
        return this.f9406b.mo23roundToPx0680j_4(f10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo24toDpGaN1DYA(long j10) {
        return this.f9406b.mo24toDpGaN1DYA(j10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo25toDpu2uoSUM(float f10) {
        return this.f9406b.mo25toDpu2uoSUM(f10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo27toDpSizekrfVVM(long j10) {
        return this.f9406b.mo27toDpSizekrfVVM(j10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo28toPxR2X_6o(long j10) {
        return this.f9406b.mo28toPxR2X_6o(j10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo29toPx0680j_4(float f10) {
        return this.f9406b.mo29toPx0680j_4(f10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    @NotNull
    public z3.h toRect(@NotNull o4.l lVar) {
        return this.f9406b.toRect(lVar);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo30toSizeXkaWNTQ(long j10) {
        return this.f9406b.mo30toSizeXkaWNTQ(j10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo31toSp0xMU5do(float f10) {
        return this.f9406b.mo31toSp0xMU5do(f10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo32toSpkPz2Gy4(float f10) {
        return this.f9406b.mo32toSpkPz2Gy4(f10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo26toDpu2uoSUM(int i10) {
        return this.f9406b.mo26toDpu2uoSUM(i10);
    }

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo33toSpkPz2Gy4(int i10) {
        return this.f9406b.mo33toSpkPz2Gy4(i10);
    }
}
