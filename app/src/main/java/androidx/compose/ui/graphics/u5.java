package androidx.compose.ui.graphics;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u5 implements m4 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8866a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8872g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8877l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8881p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n5 f8885t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8867b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8868c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8869d = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8873h = n4.getDefaultShadowColor();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8874i = n4.getDefaultShadowColor();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8878m = 8.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8879n = h6.Companion.m2525getCenterSzJe1aQ();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public z5 f8880o = m5.getRectangleShape();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8882q = g4.Companion.m2492getAutoNrFUSI();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8883r = z3.l.Companion.m6924getUnspecifiedNHjbRc();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o4.e f8884s = o4.g.Density$default(1.0f, 0.0f, 2, null);

    @Override // androidx.compose.ui.graphics.m4
    public float getAlpha() {
        return this.f8869d;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo2652getAmbientShadowColor0d7_KjU() {
        return this.f8873h;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getCameraDistance() {
        return this.f8878m;
    }

    @Override // androidx.compose.ui.graphics.m4
    public boolean getClip() {
        return this.f8881p;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI */
    public int mo2653getCompositingStrategyNrFUSI() {
        return this.f8882q;
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    public float getDensity() {
        return this.f8884s.getDensity();
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e, o4.o
    public float getFontScale() {
        return this.f8884s.getFontScale();
    }

    @NotNull
    public final o4.e getGraphicsDensity$ui_release() {
        return this.f8884s;
    }

    public final int getMutatedFields$ui_release() {
        return this.f8866a;
    }

    @Override // androidx.compose.ui.graphics.m4
    public n5 getRenderEffect() {
        return this.f8885t;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getRotationX() {
        return this.f8875j;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getRotationY() {
        return this.f8876k;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getRotationZ() {
        return this.f8877l;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getScaleX() {
        return this.f8867b;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getScaleY() {
        return this.f8868c;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getShadowElevation() {
        return this.f8872g;
    }

    @Override // androidx.compose.ui.graphics.m4
    @NotNull
    public z5 getShape() {
        return this.f8880o;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo2654getSizeNHjbRc() {
        return this.f8883r;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU */
    public long mo2655getSpotShadowColor0d7_KjU() {
        return this.f8874i;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ */
    public long mo2656getTransformOriginSzJe1aQ() {
        return this.f8879n;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getTranslationX() {
        return this.f8870e;
    }

    @Override // androidx.compose.ui.graphics.m4
    public float getTranslationY() {
        return this.f8871f;
    }

    public final void reset() {
        setScaleX(1.0f);
        setScaleY(1.0f);
        setAlpha(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setShadowElevation(0.0f);
        mo2657setAmbientShadowColor8_81llA(n4.getDefaultShadowColor());
        mo2659setSpotShadowColor8_81llA(n4.getDefaultShadowColor());
        setRotationX(0.0f);
        setRotationY(0.0f);
        setRotationZ(0.0f);
        setCameraDistance(8.0f);
        mo2660setTransformOrigin__ExYCQ(h6.Companion.m2525getCenterSzJe1aQ());
        setShape(m5.getRectangleShape());
        setClip(false);
        setRenderEffect(null);
        mo2658setCompositingStrategyaDBOjCE(g4.Companion.m2492getAutoNrFUSI());
        m2756setSizeuvyYCjk(z3.l.Companion.m6924getUnspecifiedNHjbRc());
        this.f8866a = 0;
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10) {
        return o4.d.a(this, j10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10) {
        return o4.d.b(this, f10);
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setAlpha(float f10) {
        if (this.f8869d == f10) {
            return;
        }
        this.f8866a |= 4;
        this.f8869d = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA */
    public void mo2657setAmbientShadowColor8_81llA(long j10) {
        if (b2.m2314equalsimpl0(this.f8873h, j10)) {
            return;
        }
        this.f8866a |= 64;
        this.f8873h = j10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setCameraDistance(float f10) {
        if (this.f8878m == f10) {
            return;
        }
        this.f8866a |= 2048;
        this.f8878m = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setClip(boolean z10) {
        if (this.f8881p != z10) {
            this.f8866a |= 16384;
            this.f8881p = z10;
        }
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE */
    public void mo2658setCompositingStrategyaDBOjCE(int i10) {
        if (g4.m2488equalsimpl0(this.f8882q, i10)) {
            return;
        }
        this.f8866a |= 32768;
        this.f8882q = i10;
    }

    public final void setGraphicsDensity$ui_release(@NotNull o4.e eVar) {
        this.f8884s = eVar;
    }

    public final void setMutatedFields$ui_release(int i10) {
        this.f8866a = i10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setRenderEffect(n5 n5Var) {
        if (Intrinsics.areEqual(this.f8885t, n5Var)) {
            return;
        }
        this.f8866a |= 131072;
        this.f8885t = n5Var;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setRotationX(float f10) {
        if (this.f8875j == f10) {
            return;
        }
        this.f8866a |= 256;
        this.f8875j = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setRotationY(float f10) {
        if (this.f8876k == f10) {
            return;
        }
        this.f8866a |= 512;
        this.f8876k = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setRotationZ(float f10) {
        if (this.f8877l == f10) {
            return;
        }
        this.f8866a |= 1024;
        this.f8877l = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setScaleX(float f10) {
        if (this.f8867b == f10) {
            return;
        }
        this.f8866a |= 1;
        this.f8867b = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setScaleY(float f10) {
        if (this.f8868c == f10) {
            return;
        }
        this.f8866a |= 2;
        this.f8868c = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setShadowElevation(float f10) {
        if (this.f8872g == f10) {
            return;
        }
        this.f8866a |= 32;
        this.f8872g = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setShape(@NotNull z5 z5Var) {
        if (Intrinsics.areEqual(this.f8880o, z5Var)) {
            return;
        }
        this.f8866a |= 8192;
        this.f8880o = z5Var;
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public void m2756setSizeuvyYCjk(long j10) {
        this.f8883r = j10;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA */
    public void mo2659setSpotShadowColor8_81llA(long j10) {
        if (b2.m2314equalsimpl0(this.f8874i, j10)) {
            return;
        }
        this.f8866a |= 128;
        this.f8874i = j10;
    }

    @Override // androidx.compose.ui.graphics.m4
    /* JADX INFO: renamed from: setTransformOrigin-__ExYCQ */
    public void mo2660setTransformOrigin__ExYCQ(long j10) {
        if (h6.m2519equalsimpl0(this.f8879n, j10)) {
            return;
        }
        this.f8866a |= 4096;
        this.f8879n = j10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setTranslationX(float f10) {
        if (this.f8870e == f10) {
            return;
        }
        this.f8866a |= 8;
        this.f8870e = f10;
    }

    @Override // androidx.compose.ui.graphics.m4
    public void setTranslationY(float f10) {
        if (this.f8871f == f10) {
            return;
        }
        this.f8866a |= 16;
        this.f8871f = f10;
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10) {
        return o4.n.a(this, j10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10) {
        return o4.d.d(this, f10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10) {
        return o4.d.f(this, j10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10) {
        return o4.d.g(this, j10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10) {
        return o4.d.h(this, f10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    @NotNull
    public /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar) {
        return o4.d.i(this, lVar);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10) {
        return o4.d.j(this, j10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10) {
        return o4.n.b(this, f10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return o4.d.l(this, f10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10) {
        return o4.d.e(this, i10);
    }

    @Override // androidx.compose.ui.graphics.m4, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10) {
        return o4.d.m(this, i10);
    }
}
