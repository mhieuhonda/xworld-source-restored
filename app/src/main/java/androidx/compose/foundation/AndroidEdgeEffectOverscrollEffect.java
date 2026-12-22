package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.o1;
import androidx.compose.ui.graphics.d2;
import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidEdgeEffectOverscrollEffect implements l0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f4612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z3.f f4613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EdgeEffect f4614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EdgeEffect f4615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f4616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f4617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EdgeEffect f4619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EdgeEffect f4620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EdgeEffect f4621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EdgeEffect f4622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o1 f4624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Function1 f4628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.y f4629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.compose.ui.m f4630s;

    public AndroidEdgeEffectOverscrollEffect(@NotNull Context context, @NotNull k0 k0Var) {
        this.f4612a = k0Var;
        w wVar = w.INSTANCE;
        EdgeEffect edgeEffectCreate = wVar.create(context, null);
        this.f4614c = edgeEffectCreate;
        EdgeEffect edgeEffectCreate2 = wVar.create(context, null);
        this.f4615d = edgeEffectCreate2;
        EdgeEffect edgeEffectCreate3 = wVar.create(context, null);
        this.f4616e = edgeEffectCreate3;
        EdgeEffect edgeEffectCreate4 = wVar.create(context, null);
        this.f4617f = edgeEffectCreate4;
        List listListOf = kotlin.collections.f0.listOf((Object[]) new EdgeEffect[]{edgeEffectCreate3, edgeEffectCreate, edgeEffectCreate4, edgeEffectCreate2});
        this.f4618g = listListOf;
        this.f4619h = wVar.create(context, null);
        this.f4620i = wVar.create(context, null);
        this.f4621j = wVar.create(context, null);
        this.f4622k = wVar.create(context, null);
        int size = listListOf.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((EdgeEffect) listListOf.get(i10)).setColor(d2.m2425toArgb8_81llA(this.f4612a.m483getGlowColor0d7_KjU()));
        }
        this.f4623l = -1;
        this.f4624m = a3.mutableIntStateOf(0);
        this.f4625n = true;
        this.f4627p = z3.l.Companion.m6925getZeroNHjbRc();
        Function1<o4.u, Unit> function1 = new Function1<o4.u, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(o4.u uVar) {
                m317invokeozmzZPI(uVar.m5766unboximpl());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
            public final void m317invokeozmzZPI(long j10) {
                boolean zM6912equalsimpl0 = z3.l.m6912equalsimpl0(o4.v.m5772toSizeozmzZPI(j10), this.this$0.f4627p);
                this.this$0.f4627p = o4.v.m5772toSizeozmzZPI(j10);
                if (!zM6912equalsimpl0) {
                    this.this$0.f4614c.setSize(o4.u.m5762getWidthimpl(j10), o4.u.m5761getHeightimpl(j10));
                    this.this$0.f4615d.setSize(o4.u.m5762getWidthimpl(j10), o4.u.m5761getHeightimpl(j10));
                    this.this$0.f4616e.setSize(o4.u.m5761getHeightimpl(j10), o4.u.m5762getWidthimpl(j10));
                    this.this$0.f4617f.setSize(o4.u.m5761getHeightimpl(j10), o4.u.m5762getWidthimpl(j10));
                    this.this$0.f4619h.setSize(o4.u.m5762getWidthimpl(j10), o4.u.m5761getHeightimpl(j10));
                    this.this$0.f4620i.setSize(o4.u.m5762getWidthimpl(j10), o4.u.m5761getHeightimpl(j10));
                    this.this$0.f4621j.setSize(o4.u.m5761getHeightimpl(j10), o4.u.m5762getWidthimpl(j10));
                    this.this$0.f4622k.setSize(o4.u.m5761getHeightimpl(j10), o4.u.m5762getWidthimpl(j10));
                }
                if (zM6912equalsimpl0) {
                    return;
                }
                this.this$0.g();
                this.this$0.a();
            }
        };
        this.f4628q = function1;
        this.f4630s = OnRemeasuredModifierKt.onSizeChanged(androidx.compose.ui.input.pointer.q0.pointerInput(androidx.compose.ui.m.Companion.then(AndroidOverscroll_androidKt.f4631a), Unit.INSTANCE, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), function1).then(new v(this, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("overscroll");
                y1Var.setValue(this.this$0);
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
    }

    public final void a() {
        List list = this.f4618g;
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i10);
            edgeEffect.onRelease();
            z10 = edgeEffect.isFinished() || z10;
        }
        if (z10) {
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r13.invoke(r11, r0) == r1) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.l0
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo315applyToFlingBMRW4eQ(long r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super o4.a0, ? super kotlin.coroutines.e<? super o4.a0>, ? extends java.lang.Object> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo315applyToFlingBMRW4eQ(long, kotlin.jvm.functions.Function2, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.l0
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo316applyToScrollRhakbz0(long r18, int r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super z3.f, z3.f> r21) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo316applyToScrollRhakbz0(long, int, kotlin.jvm.functions.Function1):long");
    }

    public final boolean b(a4.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-z3.l.m6916getWidthimpl(this.f4627p), (-z3.l.m6913getHeightimpl(this.f4627p)) + iVar.mo29toPx0680j_4(this.f4612a.getDrawPadding().mo601calculateBottomPaddingD9Ej5fM()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean c(a4.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-z3.l.m6913getHeightimpl(this.f4627p), iVar.mo29toPx0680j_4(this.f4612a.getDrawPadding().mo602calculateLeftPaddingu2uoSUM(iVar.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean d(a4.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = vb.d.roundToInt(z3.l.m6916getWidthimpl(this.f4627p));
        float fMo603calculateRightPaddingu2uoSUM = this.f4612a.getDrawPadding().mo603calculateRightPaddingu2uoSUM(iVar.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iRoundToInt) + iVar.mo29toPx0680j_4(fMo603calculateRightPaddingu2uoSUM));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final void drawOverscroll(@NotNull a4.i iVar) {
        boolean zC;
        if (z3.l.m6918isEmptyimpl(this.f4627p)) {
            return;
        }
        t1 canvas = iVar.getDrawContext().getCanvas();
        this.f4623l = f();
        Canvas nativeCanvas = androidx.compose.ui.graphics.h0.getNativeCanvas(canvas);
        w wVar = w.INSTANCE;
        if (wVar.getDistanceCompat(this.f4621j) != 0.0f) {
            d(iVar, this.f4621j, nativeCanvas);
            this.f4621j.finish();
        }
        if (this.f4616e.isFinished()) {
            zC = false;
        } else {
            zC = c(iVar, this.f4616e, nativeCanvas);
            wVar.onPullDistanceCompat(this.f4621j, wVar.getDistanceCompat(this.f4616e), 0.0f);
        }
        if (wVar.getDistanceCompat(this.f4619h) != 0.0f) {
            b(iVar, this.f4619h, nativeCanvas);
            this.f4619h.finish();
        }
        if (!this.f4614c.isFinished()) {
            zC = e(iVar, this.f4614c, nativeCanvas) || zC;
            wVar.onPullDistanceCompat(this.f4619h, wVar.getDistanceCompat(this.f4614c), 0.0f);
        }
        if (wVar.getDistanceCompat(this.f4622k) != 0.0f) {
            c(iVar, this.f4622k, nativeCanvas);
            this.f4622k.finish();
        }
        if (!this.f4617f.isFinished()) {
            zC = d(iVar, this.f4617f, nativeCanvas) || zC;
            wVar.onPullDistanceCompat(this.f4622k, wVar.getDistanceCompat(this.f4617f), 0.0f);
        }
        if (wVar.getDistanceCompat(this.f4620i) != 0.0f) {
            e(iVar, this.f4620i, nativeCanvas);
            this.f4620i.finish();
        }
        if (!this.f4615d.isFinished()) {
            boolean z10 = b(iVar, this.f4615d, nativeCanvas) || zC;
            wVar.onPullDistanceCompat(this.f4620i, wVar.getDistanceCompat(this.f4615d), 0.0f);
            zC = z10;
        }
        if (zC) {
            g();
        }
    }

    public final boolean e(a4.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(0.0f, iVar.mo29toPx0680j_4(this.f4612a.getDrawPadding().mo604calculateTopPaddingD9Ej5fM()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final int f() {
        return this.f4624m.getIntValue();
    }

    public final void g() {
        if (this.f4625n && this.f4623l == f()) {
            m(f() + 1);
        }
    }

    @Override // androidx.compose.foundation.l0
    @NotNull
    public androidx.compose.ui.m getEffectModifier() {
        return this.f4630s;
    }

    public final boolean getInvalidationEnabled$foundation_release() {
        return this.f4625n;
    }

    public final float h(long j10, long j11) {
        float fM6847getXimpl = z3.f.m6847getXimpl(j11) / z3.l.m6916getWidthimpl(this.f4627p);
        float fM6848getYimpl = z3.f.m6848getYimpl(j10) / z3.l.m6913getHeightimpl(this.f4627p);
        w wVar = w.INSTANCE;
        return wVar.getDistanceCompat(this.f4615d) == 0.0f ? (-wVar.onPullDistanceCompat(this.f4615d, -fM6848getYimpl, 1 - fM6847getXimpl)) * z3.l.m6913getHeightimpl(this.f4627p) : z3.f.m6848getYimpl(j10);
    }

    public final float i(long j10, long j11) {
        float fM6848getYimpl = z3.f.m6848getYimpl(j11) / z3.l.m6913getHeightimpl(this.f4627p);
        float fM6847getXimpl = z3.f.m6847getXimpl(j10) / z3.l.m6916getWidthimpl(this.f4627p);
        w wVar = w.INSTANCE;
        return wVar.getDistanceCompat(this.f4616e) == 0.0f ? wVar.onPullDistanceCompat(this.f4616e, fM6847getXimpl, 1 - fM6848getYimpl) * z3.l.m6916getWidthimpl(this.f4627p) : z3.f.m6847getXimpl(j10);
    }

    @Override // androidx.compose.foundation.l0
    public boolean isInProgress() {
        List list = this.f4618g;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!(w.INSTANCE.getDistanceCompat((EdgeEffect) list.get(i10)) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    public final float j(long j10, long j11) {
        float fM6848getYimpl = z3.f.m6848getYimpl(j11) / z3.l.m6913getHeightimpl(this.f4627p);
        float fM6847getXimpl = z3.f.m6847getXimpl(j10) / z3.l.m6916getWidthimpl(this.f4627p);
        w wVar = w.INSTANCE;
        return wVar.getDistanceCompat(this.f4617f) == 0.0f ? (-wVar.onPullDistanceCompat(this.f4617f, -fM6847getXimpl, fM6848getYimpl)) * z3.l.m6916getWidthimpl(this.f4627p) : z3.f.m6847getXimpl(j10);
    }

    public final float k(long j10, long j11) {
        float fM6847getXimpl = z3.f.m6847getXimpl(j11) / z3.l.m6916getWidthimpl(this.f4627p);
        float fM6848getYimpl = z3.f.m6848getYimpl(j10) / z3.l.m6913getHeightimpl(this.f4627p);
        w wVar = w.INSTANCE;
        return wVar.getDistanceCompat(this.f4614c) == 0.0f ? wVar.onPullDistanceCompat(this.f4614c, fM6848getYimpl, fM6847getXimpl) * z3.l.m6913getHeightimpl(this.f4627p) : z3.f.m6848getYimpl(j10);
    }

    public final boolean l(long j10) {
        boolean zIsFinished;
        if (this.f4616e.isFinished() || z3.f.m6847getXimpl(j10) >= 0.0f) {
            zIsFinished = false;
        } else {
            w.INSTANCE.onReleaseWithOppositeDelta(this.f4616e, z3.f.m6847getXimpl(j10));
            zIsFinished = this.f4616e.isFinished();
        }
        if (!this.f4617f.isFinished() && z3.f.m6847getXimpl(j10) > 0.0f) {
            w.INSTANCE.onReleaseWithOppositeDelta(this.f4617f, z3.f.m6847getXimpl(j10));
            zIsFinished = zIsFinished || this.f4617f.isFinished();
        }
        if (!this.f4614c.isFinished() && z3.f.m6848getYimpl(j10) < 0.0f) {
            w.INSTANCE.onReleaseWithOppositeDelta(this.f4614c, z3.f.m6848getYimpl(j10));
            zIsFinished = zIsFinished || this.f4614c.isFinished();
        }
        if (this.f4615d.isFinished() || z3.f.m6848getYimpl(j10) <= 0.0f) {
            return zIsFinished;
        }
        w.INSTANCE.onReleaseWithOppositeDelta(this.f4615d, z3.f.m6848getYimpl(j10));
        return zIsFinished || this.f4615d.isFinished();
    }

    public final void m(int i10) {
        this.f4624m.setIntValue(i10);
    }

    public final boolean n() {
        boolean z10;
        long jM6926getCenteruvyYCjk = z3.m.m6926getCenteruvyYCjk(this.f4627p);
        w wVar = w.INSTANCE;
        if (wVar.getDistanceCompat(this.f4616e) == 0.0f) {
            z10 = false;
        } else {
            i(z3.f.Companion.m6863getZeroF1C5BW0(), jM6926getCenteruvyYCjk);
            z10 = true;
        }
        if (wVar.getDistanceCompat(this.f4617f) != 0.0f) {
            j(z3.f.Companion.m6863getZeroF1C5BW0(), jM6926getCenteruvyYCjk);
            z10 = true;
        }
        if (wVar.getDistanceCompat(this.f4614c) != 0.0f) {
            k(z3.f.Companion.m6863getZeroF1C5BW0(), jM6926getCenteruvyYCjk);
            z10 = true;
        }
        if (wVar.getDistanceCompat(this.f4615d) == 0.0f) {
            return z10;
        }
        h(z3.f.Companion.m6863getZeroF1C5BW0(), jM6926getCenteruvyYCjk);
        return true;
    }

    public final void setInvalidationEnabled$foundation_release(boolean z10) {
        this.f4625n = z10;
    }
}
