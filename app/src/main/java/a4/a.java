package a4;

import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.c2;
import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d5;
import androidx.compose.ui.graphics.d6;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.i4;
import androidx.compose.ui.graphics.p4;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.z4;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0000a f139a = new C0000a(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f140b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z4 f141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z4 f142d;

    /* JADX INFO: renamed from: a4.a$a, reason: collision with other inner class name */
    public static final class C0000a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o4.e f143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LayoutDirection f144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public t1 f145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f146d;

        public /* synthetic */ C0000a(o4.e eVar, LayoutDirection layoutDirection, t1 t1Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, layoutDirection, t1Var, j10);
        }

        /* JADX INFO: renamed from: copy-Ug5Nnss$default, reason: not valid java name */
        public static /* synthetic */ C0000a m34copyUg5Nnss$default(C0000a c0000a, o4.e eVar, LayoutDirection layoutDirection, t1 t1Var, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = c0000a.f143a;
            }
            if ((i10 & 2) != 0) {
                layoutDirection = c0000a.f144b;
            }
            if ((i10 & 4) != 0) {
                t1Var = c0000a.f145c;
            }
            if ((i10 & 8) != 0) {
                j10 = c0000a.f146d;
            }
            t1 t1Var2 = t1Var;
            return c0000a.m36copyUg5Nnss(eVar, layoutDirection, t1Var2, j10);
        }

        @NotNull
        public final o4.e component1() {
            return this.f143a;
        }

        @NotNull
        public final LayoutDirection component2() {
            return this.f144b;
        }

        @NotNull
        public final t1 component3() {
            return this.f145c;
        }

        /* JADX INFO: renamed from: component4-NH-jbRc, reason: not valid java name */
        public final long m35component4NHjbRc() {
            return this.f146d;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-Ug5Nnss, reason: not valid java name */
        public final C0000a m36copyUg5Nnss(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection, @NotNull t1 t1Var, long j10) {
            return new C0000a(eVar, layoutDirection, t1Var, j10, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0000a)) {
                return false;
            }
            C0000a c0000a = (C0000a) obj;
            return Intrinsics.areEqual(this.f143a, c0000a.f143a) && this.f144b == c0000a.f144b && Intrinsics.areEqual(this.f145c, c0000a.f145c) && z3.l.m6912equalsimpl0(this.f146d, c0000a.f146d);
        }

        @NotNull
        public final t1 getCanvas() {
            return this.f145c;
        }

        @NotNull
        public final o4.e getDensity() {
            return this.f143a;
        }

        @NotNull
        public final LayoutDirection getLayoutDirection() {
            return this.f144b;
        }

        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public final long m37getSizeNHjbRc() {
            return this.f146d;
        }

        public int hashCode() {
            return (((((this.f143a.hashCode() * 31) + this.f144b.hashCode()) * 31) + this.f145c.hashCode()) * 31) + z3.l.m6917hashCodeimpl(this.f146d);
        }

        public final void setCanvas(@NotNull t1 t1Var) {
            this.f145c = t1Var;
        }

        public final void setDensity(@NotNull o4.e eVar) {
            this.f143a = eVar;
        }

        public final void setLayoutDirection(@NotNull LayoutDirection layoutDirection) {
            this.f144b = layoutDirection;
        }

        /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
        public final void m38setSizeuvyYCjk(long j10) {
            this.f146d = j10;
        }

        @NotNull
        public String toString() {
            return "DrawParams(density=" + this.f143a + ", layoutDirection=" + this.f144b + ", canvas=" + this.f145c + ", size=" + ((Object) z3.l.m6920toStringimpl(this.f146d)) + ')';
        }

        public C0000a(o4.e eVar, LayoutDirection layoutDirection, t1 t1Var, long j10) {
            this.f143a = eVar;
            this.f144b = layoutDirection;
            this.f145c = t1Var;
            this.f146d = j10;
        }

        public /* synthetic */ C0000a(o4.e eVar, LayoutDirection layoutDirection, t1 t1Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? g.getDefaultDensity() : eVar, (i10 & 2) != 0 ? LayoutDirection.Ltr : layoutDirection, (i10 & 4) != 0 ? new m() : t1Var, (i10 & 8) != 0 ? z3.l.Companion.m6925getZeroNHjbRc() : j10, null);
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f147a = a4.b.a(this);

        public b() {
        }

        @Override // a4.f
        @NotNull
        public t1 getCanvas() {
            return a.this.getDrawParams().getCanvas();
        }

        @Override // a4.f
        @NotNull
        public o4.e getDensity() {
            return a.this.getDrawParams().getDensity();
        }

        @Override // a4.f
        @NotNull
        public LayoutDirection getLayoutDirection() {
            return a.this.getDrawParams().getLayoutDirection();
        }

        @Override // a4.f
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public long mo39getSizeNHjbRc() {
            return a.this.getDrawParams().m37getSizeNHjbRc();
        }

        @Override // a4.f
        @NotNull
        public l getTransform() {
            return this.f147a;
        }

        @Override // a4.f
        public void setCanvas(@NotNull t1 t1Var) {
            a.this.getDrawParams().setCanvas(t1Var);
        }

        @Override // a4.f
        public void setDensity(@NotNull o4.e eVar) {
            a.this.getDrawParams().setDensity(eVar);
        }

        @Override // a4.f
        public void setLayoutDirection(@NotNull LayoutDirection layoutDirection) {
            a.this.getDrawParams().setLayoutDirection(layoutDirection);
        }

        @Override // a4.f
        /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
        public void mo40setSizeuvyYCjk(long j10) {
            a.this.getDrawParams().m38setSizeuvyYCjk(j10);
        }
    }

    public static /* synthetic */ z4 b(a aVar, long j10, j jVar, float f10, c2 c2Var, int i10, int i11, int i12, Object obj) {
        return aVar.a(j10, jVar, f10, c2Var, i10, (i12 & 32) != 0 ? i.Companion.m49getDefaultFilterQualityfv9h1I() : i11);
    }

    public static /* synthetic */ z4 d(a aVar, q1 q1Var, j jVar, float f10, c2 c2Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = i.Companion.m49getDefaultFilterQualityfv9h1I();
        }
        return aVar.c(q1Var, jVar, f10, c2Var, i10, i11);
    }

    public static /* synthetic */ z4 f(a aVar, long j10, float f10, float f11, int i10, int i11, d5 d5Var, float f12, c2 c2Var, int i12, int i13, int i14, Object obj) {
        return aVar.e(j10, f10, f11, i10, i11, d5Var, f12, c2Var, i12, (i14 & 512) != 0 ? i.Companion.m49getDefaultFilterQualityfv9h1I() : i13);
    }

    public static /* synthetic */ z4 h(a aVar, q1 q1Var, float f10, float f11, int i10, int i11, d5 d5Var, float f12, c2 c2Var, int i12, int i13, int i14, Object obj) {
        return aVar.g(q1Var, f10, f11, i10, i11, d5Var, f12, c2Var, i12, (i14 & 512) != 0 ? i.Companion.m49getDefaultFilterQualityfv9h1I() : i13);
    }

    public final z4 a(long j10, j jVar, float f10, c2 c2Var, int i10, int i11) {
        z4 z4VarL = l(jVar);
        long jI = i(j10, f10);
        if (!b2.m2314equalsimpl0(z4VarL.mo2713getColor0d7_KjU(), jI)) {
            z4VarL.mo2719setColor8_81llA(jI);
        }
        if (z4VarL.getShader() != null) {
            z4VarL.setShader(null);
        }
        if (!Intrinsics.areEqual(z4VarL.getColorFilter(), c2Var)) {
            z4VarL.setColorFilter(c2Var);
        }
        if (!i1.m2529equalsimpl0(z4VarL.mo2712getBlendMode0nO6VwU(), i10)) {
            z4VarL.mo2718setBlendModes9anfk8(i10);
        }
        if (!i4.m2565equalsimpl0(z4VarL.mo2714getFilterQualityfv9h1I(), i11)) {
            z4VarL.mo2720setFilterQualityvDHp3xo(i11);
        }
        return z4VarL;
    }

    public final z4 c(q1 q1Var, j jVar, float f10, c2 c2Var, int i10, int i11) {
        z4 z4VarL = l(jVar);
        if (q1Var != null) {
            q1Var.mo2297applyToPq9zytI(mo21getSizeNHjbRc(), z4VarL, f10);
        } else {
            if (z4VarL.getShader() != null) {
                z4VarL.setShader(null);
            }
            long jMo2713getColor0d7_KjU = z4VarL.mo2713getColor0d7_KjU();
            b2.a aVar = b2.Companion;
            if (!b2.m2314equalsimpl0(jMo2713getColor0d7_KjU, aVar.m2339getBlack0d7_KjU())) {
                z4VarL.mo2719setColor8_81llA(aVar.m2339getBlack0d7_KjU());
            }
            if (z4VarL.getAlpha() != f10) {
                z4VarL.setAlpha(f10);
            }
        }
        if (!Intrinsics.areEqual(z4VarL.getColorFilter(), c2Var)) {
            z4VarL.setColorFilter(c2Var);
        }
        if (!i1.m2529equalsimpl0(z4VarL.mo2712getBlendMode0nO6VwU(), i10)) {
            z4VarL.mo2718setBlendModes9anfk8(i10);
        }
        if (!i4.m2565equalsimpl0(z4VarL.mo2714getFilterQualityfv9h1I(), i11)) {
            z4VarL.mo2720setFilterQualityvDHp3xo(i11);
        }
        return z4VarL;
    }

    /* JADX INFO: renamed from: draw-yzxVdVo, reason: not valid java name */
    public final void m0drawyzxVdVo(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection, @NotNull t1 t1Var, long j10, @NotNull Function1<? super i, Unit> function1) {
        C0000a drawParams = getDrawParams();
        o4.e eVarComponent1 = drawParams.component1();
        LayoutDirection layoutDirectionComponent2 = drawParams.component2();
        t1 t1VarComponent3 = drawParams.component3();
        long jM35component4NHjbRc = drawParams.m35component4NHjbRc();
        C0000a drawParams2 = getDrawParams();
        drawParams2.setDensity(eVar);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(t1Var);
        drawParams2.m38setSizeuvyYCjk(j10);
        t1Var.save();
        function1.invoke(this);
        t1Var.restore();
        C0000a drawParams3 = getDrawParams();
        drawParams3.setDensity(eVarComponent1);
        drawParams3.setLayoutDirection(layoutDirectionComponent2);
        drawParams3.setCanvas(t1VarComponent3);
        drawParams3.m38setSizeuvyYCjk(jM35component4NHjbRc);
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawArc-illE91I, reason: not valid java name */
    public void mo1drawArcillE91I(@NotNull q1 q1Var, float f10, float f11, boolean z10, long j10, long j11, float f12, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawArc(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j10) + z3.l.m6916getWidthimpl(j11), z3.f.m6848getYimpl(j10) + z3.l.m6913getHeightimpl(j11), f10, f11, z10, d(this, q1Var, jVar, f12, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public void mo2drawArcyD3GUKo(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawArc(z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), z3.f.m6847getXimpl(j11) + z3.l.m6916getWidthimpl(j12), z3.f.m6848getYimpl(j11) + z3.l.m6913getHeightimpl(j12), f10, f11, z10, b(this, j10, jVar, f12, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawCircle-V9BoPsw, reason: not valid java name */
    public void mo3drawCircleV9BoPsw(@NotNull q1 q1Var, float f10, long j10, float f11, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().mo54drawCircle9KIMszo(j10, f10, d(this, q1Var, jVar, f11, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public void mo4drawCircleVaOC9Bg(long j10, float f10, long j11, float f11, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().mo54drawCircle9KIMszo(j11, f10, b(this, j10, jVar, f11, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-9jGpkUE, reason: not valid java name */
    public /* synthetic */ void mo5drawImage9jGpkUE(p4 p4Var, long j10, long j11, long j12, long j13, float f10, j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().mo56drawImageRectHPBpro0(p4Var, j10, j11, j12, j13, d(this, null, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public void mo6drawImageAZ2fEMs(@NotNull p4 p4Var, long j10, long j11, long j12, long j13, float f10, @NotNull j jVar, c2 c2Var, int i10, int i11) {
        this.f139a.getCanvas().mo56drawImageRectHPBpro0(p4Var, j10, j11, j12, j13, c(null, jVar, f10, c2Var, i10, i11));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-gbVJVH8, reason: not valid java name */
    public void mo7drawImagegbVJVH8(@NotNull p4 p4Var, long j10, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().mo55drawImaged4ec7I(p4Var, j10, d(this, null, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawLine-1RTmtNc, reason: not valid java name */
    public void mo8drawLine1RTmtNc(@NotNull q1 q1Var, long j10, long j11, float f10, int i10, d5 d5Var, float f11, c2 c2Var, int i11) {
        this.f139a.getCanvas().mo57drawLineWko1d7g(j10, j11, h(this, q1Var, f10, 4.0f, i10, d6.Companion.m2435getMiterLxFBmk8(), d5Var, f11, c2Var, i11, 0, 512, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public void mo9drawLineNGM6Ib0(long j10, long j11, long j12, float f10, int i10, d5 d5Var, float f11, c2 c2Var, int i11) {
        this.f139a.getCanvas().mo57drawLineWko1d7g(j11, j12, f(this, j10, f10, 4.0f, i10, d6.Companion.m2435getMiterLxFBmk8(), d5Var, f11, c2Var, i11, 0, 512, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawOval-AsUm42w, reason: not valid java name */
    public void mo10drawOvalAsUm42w(@NotNull q1 q1Var, long j10, long j11, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawOval(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j10) + z3.l.m6916getWidthimpl(j11), z3.f.m6848getYimpl(j10) + z3.l.m6913getHeightimpl(j11), d(this, q1Var, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawOval-n-J9OG0, reason: not valid java name */
    public void mo11drawOvalnJ9OG0(long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawOval(z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), z3.f.m6847getXimpl(j11) + z3.l.m6916getWidthimpl(j12), z3.f.m6848getYimpl(j11) + z3.l.m6913getHeightimpl(j12), b(this, j10, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public void mo12drawPathGBMwjPU(@NotNull c5 c5Var, @NotNull q1 q1Var, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawPath(c5Var, d(this, q1Var, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawPath-LG529CI, reason: not valid java name */
    public void mo13drawPathLG529CI(@NotNull c5 c5Var, long j10, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawPath(c5Var, b(this, j10, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8, reason: not valid java name */
    public void mo14drawPointsF8ZwMP8(@NotNull List<z3.f> list, int i10, long j10, float f10, int i11, d5 d5Var, float f11, c2 c2Var, int i12) {
        this.f139a.getCanvas().mo58drawPointsO7TthRY(i10, list, f(this, j10, f10, 4.0f, i11, d6.Companion.m2435getMiterLxFBmk8(), d5Var, f11, c2Var, i12, 0, 512, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws, reason: not valid java name */
    public void mo15drawPointsGsft0Ws(@NotNull List<z3.f> list, int i10, @NotNull q1 q1Var, float f10, int i11, d5 d5Var, float f11, c2 c2Var, int i12) {
        this.f139a.getCanvas().mo58drawPointsO7TthRY(i10, list, h(this, q1Var, f10, 4.0f, i11, d6.Companion.m2435getMiterLxFBmk8(), d5Var, f11, c2Var, i12, 0, 512, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawRect-AsUm42w, reason: not valid java name */
    public void mo16drawRectAsUm42w(@NotNull q1 q1Var, long j10, long j11, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawRect(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j10) + z3.l.m6916getWidthimpl(j11), z3.f.m6848getYimpl(j10) + z3.l.m6913getHeightimpl(j11), d(this, q1Var, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public void mo17drawRectnJ9OG0(long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawRect(z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), z3.f.m6847getXimpl(j11) + z3.l.m6916getWidthimpl(j12), z3.f.m6848getYimpl(j11) + z3.l.m6913getHeightimpl(j12), b(this, j10, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public void mo18drawRoundRectZuiqVtQ(@NotNull q1 q1Var, long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawRoundRect(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j10) + z3.l.m6916getWidthimpl(j11), z3.f.m6848getYimpl(j10) + z3.l.m6913getHeightimpl(j11), z3.a.m6822getXimpl(j12), z3.a.m6823getYimpl(j12), d(this, q1Var, jVar, f10, c2Var, i10, 0, 32, null));
    }

    @Override // a4.i
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public void mo19drawRoundRectuAw5IA(long j10, long j11, long j12, long j13, @NotNull j jVar, float f10, c2 c2Var, int i10) {
        this.f139a.getCanvas().drawRoundRect(z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), z3.f.m6847getXimpl(j11) + z3.l.m6916getWidthimpl(j12), z3.f.m6848getYimpl(j11) + z3.l.m6913getHeightimpl(j12), z3.a.m6822getXimpl(j13), z3.a.m6823getYimpl(j13), b(this, j10, jVar, f10, c2Var, i10, 0, 32, null));
    }

    public final z4 e(long j10, float f10, float f11, int i10, int i11, d5 d5Var, float f12, c2 c2Var, int i12, int i13) {
        z4 z4VarK = k();
        long jI = i(j10, f12);
        if (!b2.m2314equalsimpl0(z4VarK.mo2713getColor0d7_KjU(), jI)) {
            z4VarK.mo2719setColor8_81llA(jI);
        }
        if (z4VarK.getShader() != null) {
            z4VarK.setShader(null);
        }
        if (!Intrinsics.areEqual(z4VarK.getColorFilter(), c2Var)) {
            z4VarK.setColorFilter(c2Var);
        }
        if (!i1.m2529equalsimpl0(z4VarK.mo2712getBlendMode0nO6VwU(), i12)) {
            z4VarK.mo2718setBlendModes9anfk8(i12);
        }
        if (z4VarK.getStrokeWidth() != f10) {
            z4VarK.setStrokeWidth(f10);
        }
        if (z4VarK.getStrokeMiterLimit() != f11) {
            z4VarK.setStrokeMiterLimit(f11);
        }
        if (!c6.m2378equalsimpl0(z4VarK.mo2715getStrokeCapKaPHkGw(), i10)) {
            z4VarK.mo2721setStrokeCapBeK7IIE(i10);
        }
        if (!d6.m2430equalsimpl0(z4VarK.mo2716getStrokeJoinLxFBmk8(), i11)) {
            z4VarK.mo2722setStrokeJoinWw9F2mQ(i11);
        }
        if (!Intrinsics.areEqual(z4VarK.getPathEffect(), d5Var)) {
            z4VarK.setPathEffect(d5Var);
        }
        if (!i4.m2565equalsimpl0(z4VarK.mo2714getFilterQualityfv9h1I(), i13)) {
            z4VarK.mo2720setFilterQualityvDHp3xo(i13);
        }
        return z4VarK;
    }

    public final z4 g(q1 q1Var, float f10, float f11, int i10, int i11, d5 d5Var, float f12, c2 c2Var, int i12, int i13) {
        z4 z4VarK = k();
        if (q1Var != null) {
            q1Var.mo2297applyToPq9zytI(mo21getSizeNHjbRc(), z4VarK, f12);
        } else if (z4VarK.getAlpha() != f12) {
            z4VarK.setAlpha(f12);
        }
        if (!Intrinsics.areEqual(z4VarK.getColorFilter(), c2Var)) {
            z4VarK.setColorFilter(c2Var);
        }
        if (!i1.m2529equalsimpl0(z4VarK.mo2712getBlendMode0nO6VwU(), i12)) {
            z4VarK.mo2718setBlendModes9anfk8(i12);
        }
        if (z4VarK.getStrokeWidth() != f10) {
            z4VarK.setStrokeWidth(f10);
        }
        if (z4VarK.getStrokeMiterLimit() != f11) {
            z4VarK.setStrokeMiterLimit(f11);
        }
        if (!c6.m2378equalsimpl0(z4VarK.mo2715getStrokeCapKaPHkGw(), i10)) {
            z4VarK.mo2721setStrokeCapBeK7IIE(i10);
        }
        if (!d6.m2430equalsimpl0(z4VarK.mo2716getStrokeJoinLxFBmk8(), i11)) {
            z4VarK.mo2722setStrokeJoinWw9F2mQ(i11);
        }
        if (!Intrinsics.areEqual(z4VarK.getPathEffect(), d5Var)) {
            z4VarK.setPathEffect(d5Var);
        }
        if (!i4.m2565equalsimpl0(z4VarK.mo2714getFilterQualityfv9h1I(), i13)) {
            z4VarK.mo2720setFilterQualityvDHp3xo(i13);
        }
        return z4VarK;
    }

    @Override // a4.i
    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo20getCenterF1C5BW0() {
        return h.b(this);
    }

    @Override // a4.i, o4.e
    public float getDensity() {
        return this.f139a.getDensity().getDensity();
    }

    @Override // a4.i
    @NotNull
    public f getDrawContext() {
        return this.f140b;
    }

    @NotNull
    public final C0000a getDrawParams() {
        return this.f139a;
    }

    @Override // a4.i, o4.e, o4.o
    public float getFontScale() {
        return this.f139a.getDensity().getFontScale();
    }

    @Override // a4.i
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return this.f139a.getLayoutDirection();
    }

    @Override // a4.i
    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo21getSizeNHjbRc() {
        return h.c(this);
    }

    public final long i(long j10, float f10) {
        return f10 == 1.0f ? j10 : b2.m2312copywmQWz5c$default(j10, b2.m2315getAlphaimpl(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final z4 j() {
        z4 z4Var = this.f141c;
        if (z4Var != null) {
            return z4Var;
        }
        z4 z4VarPaint = u0.Paint();
        z4VarPaint.mo2723setStylek9PVt8s(a5.Companion.m2295getFillTiuSbCo());
        this.f141c = z4VarPaint;
        return z4VarPaint;
    }

    public final z4 k() {
        z4 z4Var = this.f142d;
        if (z4Var != null) {
            return z4Var;
        }
        z4 z4VarPaint = u0.Paint();
        z4VarPaint.mo2723setStylek9PVt8s(a5.Companion.m2296getStrokeTiuSbCo());
        this.f142d = z4VarPaint;
        return z4VarPaint;
    }

    public final z4 l(j jVar) {
        if (Intrinsics.areEqual(jVar, n.INSTANCE)) {
            return j();
        }
        if (!(jVar instanceof o)) {
            throw new NoWhenBranchMatchedException();
        }
        z4 z4VarK = k();
        o oVar = (o) jVar;
        if (z4VarK.getStrokeWidth() != oVar.getWidth()) {
            z4VarK.setStrokeWidth(oVar.getWidth());
        }
        if (!c6.m2378equalsimpl0(z4VarK.mo2715getStrokeCapKaPHkGw(), oVar.m61getCapKaPHkGw())) {
            z4VarK.mo2721setStrokeCapBeK7IIE(oVar.m61getCapKaPHkGw());
        }
        if (z4VarK.getStrokeMiterLimit() != oVar.getMiter()) {
            z4VarK.setStrokeMiterLimit(oVar.getMiter());
        }
        if (!d6.m2430equalsimpl0(z4VarK.mo2716getStrokeJoinLxFBmk8(), oVar.m62getJoinLxFBmk8())) {
            z4VarK.mo2722setStrokeJoinWw9F2mQ(oVar.m62getJoinLxFBmk8());
        }
        if (!Intrinsics.areEqual(z4VarK.getPathEffect(), oVar.getPathEffect())) {
            z4VarK.setPathEffect(oVar.getPathEffect());
        }
        return z4VarK;
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
    public /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10) {
        return o4.d.a(this, j10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
    public /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10) {
        return o4.d.b(this, f10);
    }

    @Override // a4.i, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
    public /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10) {
        return o4.n.a(this, j10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10) {
        return o4.d.d(this, f10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10) {
        return o4.d.f(this, j10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
    public /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10) {
        return o4.d.g(this, j10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
    public /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10) {
        return o4.d.h(this, f10);
    }

    @Override // a4.i, o4.e
    @NotNull
    public /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar) {
        return o4.d.i(this, lVar);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10) {
        return o4.d.j(this, j10);
    }

    @Override // a4.i, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10) {
        return o4.n.b(this, f10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return o4.d.l(this, f10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    public /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10) {
        return o4.d.e(this, i10);
    }

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10) {
        return o4.d.m(this, i10);
    }

    public static /* synthetic */ void getDrawParams$annotations() {
    }
}
