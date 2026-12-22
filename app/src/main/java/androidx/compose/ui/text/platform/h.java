package androidx.compose.ui.text.platform;

import android.text.TextPaint;
import androidx.compose.ui.graphics.a5;
import androidx.compose.ui.graphics.a6;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.v5;
import androidx.compose.ui.graphics.x5;
import androidx.compose.ui.graphics.z4;
import androidx.compose.ui.text.style.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends TextPaint {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z4 f10634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.text.style.j f10635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x5 f10636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a4.j f10637d;

    public h(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        this.f10634a = u0.asComposePaint(this);
        this.f10635b = androidx.compose.ui.text.style.j.Companion.getNone();
        this.f10636c = x5.Companion.getNone();
    }

    public static /* synthetic */ void getShadow$ui_text_release$annotations() {
    }

    /* JADX INFO: renamed from: setBrush-12SF9DM$default, reason: not valid java name */
    public static /* synthetic */ void m3563setBrush12SF9DM$default(h hVar, q1 q1Var, long j10, float f10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = Float.NaN;
        }
        hVar.m3566setBrush12SF9DM(q1Var, j10, f10);
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m3564getBlendMode0nO6VwU() {
        return this.f10634a.mo2712getBlendMode0nO6VwU();
    }

    @NotNull
    public final x5 getShadow$ui_text_release() {
        return this.f10636c;
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m3565setBlendModes9anfk8(int i10) {
        this.f10634a.mo2718setBlendModes9anfk8(i10);
    }

    /* JADX INFO: renamed from: setBrush-12SF9DM, reason: not valid java name */
    public final void m3566setBrush12SF9DM(q1 q1Var, long j10, float f10) {
        if (((q1Var instanceof a6) && ((a6) q1Var).m2298getValue0d7_KjU() != b2.Companion.m2349getUnspecified0d7_KjU()) || ((q1Var instanceof v5) && j10 != z3.l.Companion.m6924getUnspecifiedNHjbRc())) {
            q1Var.mo2297applyToPq9zytI(j10, this.f10634a, Float.isNaN(f10) ? this.f10634a.getAlpha() : kotlin.ranges.f.coerceIn(f10, 0.0f, 1.0f));
        } else if (q1Var == null) {
            this.f10634a.setShader(null);
        }
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m3567setColor8_81llA(long j10) {
        if (j10 != b2.Companion.m2349getUnspecified0d7_KjU()) {
            this.f10634a.mo2719setColor8_81llA(j10);
            this.f10634a.setShader(null);
        }
    }

    public final void setDrawStyle(a4.j jVar) {
        if (jVar == null || Intrinsics.areEqual(this.f10637d, jVar)) {
            return;
        }
        this.f10637d = jVar;
        if (Intrinsics.areEqual(jVar, a4.n.INSTANCE)) {
            this.f10634a.mo2723setStylek9PVt8s(a5.Companion.m2295getFillTiuSbCo());
            return;
        }
        if (jVar instanceof a4.o) {
            this.f10634a.mo2723setStylek9PVt8s(a5.Companion.m2296getStrokeTiuSbCo());
            a4.o oVar = (a4.o) jVar;
            this.f10634a.setStrokeWidth(oVar.getWidth());
            this.f10634a.setStrokeMiterLimit(oVar.getMiter());
            this.f10634a.mo2722setStrokeJoinWw9F2mQ(oVar.m62getJoinLxFBmk8());
            this.f10634a.mo2721setStrokeCapBeK7IIE(oVar.m61getCapKaPHkGw());
            this.f10634a.setPathEffect(oVar.getPathEffect());
        }
    }

    public final void setShadow(x5 x5Var) {
        if (x5Var == null || Intrinsics.areEqual(this.f10636c, x5Var)) {
            return;
        }
        this.f10636c = x5Var;
        if (Intrinsics.areEqual(x5Var, x5.Companion.getNone())) {
            clearShadowLayer();
        } else {
            setShadowLayer(androidx.compose.ui.text.platform.extensions.g.correctBlurRadius(this.f10636c.getBlurRadius()), z3.f.m6847getXimpl(this.f10636c.m2811getOffsetF1C5BW0()), z3.f.m6848getYimpl(this.f10636c.m2811getOffsetF1C5BW0()), d2.m2425toArgb8_81llA(this.f10636c.m2810getColor0d7_KjU()));
        }
    }

    public final void setShadow$ui_text_release(@NotNull x5 x5Var) {
        this.f10636c = x5Var;
    }

    public final void setTextDecoration(androidx.compose.ui.text.style.j jVar) {
        if (jVar == null || Intrinsics.areEqual(this.f10635b, jVar)) {
            return;
        }
        this.f10635b = jVar;
        j.a aVar = androidx.compose.ui.text.style.j.Companion;
        setUnderlineText(jVar.contains(aVar.getUnderline()));
        setStrikeThruText(this.f10635b.contains(aVar.getLineThrough()));
    }
}
