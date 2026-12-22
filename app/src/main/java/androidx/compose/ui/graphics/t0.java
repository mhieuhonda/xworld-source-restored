package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f8854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f8856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c2 f8857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d5 f8858e;

    public t0(@NotNull Paint paint) {
        this.f8854a = paint;
        this.f8855b = i1.Companion.m2560getSrcOver0nO6VwU();
    }

    @Override // androidx.compose.ui.graphics.z4
    @NotNull
    public Paint asFrameworkPaint() {
        return this.f8854a;
    }

    @Override // androidx.compose.ui.graphics.z4
    public float getAlpha() {
        return u0.getNativeAlpha(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public int mo2712getBlendMode0nO6VwU() {
        return this.f8855b;
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public long mo2713getColor0d7_KjU() {
        return u0.getNativeColor(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public c2 getColorFilter() {
        return this.f8857d;
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I, reason: not valid java name */
    public int mo2714getFilterQualityfv9h1I() {
        return u0.getNativeFilterQuality(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public d5 getPathEffect() {
        return this.f8858e;
    }

    @Override // androidx.compose.ui.graphics.z4
    public Shader getShader() {
        return this.f8856c;
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw, reason: not valid java name */
    public int mo2715getStrokeCapKaPHkGw() {
        return u0.getNativeStrokeCap(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8, reason: not valid java name */
    public int mo2716getStrokeJoinLxFBmk8() {
        return u0.getNativeStrokeJoin(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public float getStrokeMiterLimit() {
        return u0.getNativeStrokeMiterLimit(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public float getStrokeWidth() {
        return u0.getNativeStrokeWidth(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: getStyle-TiuSbCo, reason: not valid java name */
    public int mo2717getStyleTiuSbCo() {
        return u0.getNativeStyle(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public boolean isAntiAlias() {
        return u0.getNativeAntiAlias(this.f8854a);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setAlpha(float f10) {
        u0.setNativeAlpha(this.f8854a, f10);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setAntiAlias(boolean z10) {
        u0.setNativeAntiAlias(this.f8854a, z10);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public void mo2718setBlendModes9anfk8(int i10) {
        if (i1.m2529equalsimpl0(this.f8855b, i10)) {
            return;
        }
        this.f8855b = i10;
        u0.m2726setNativeBlendModeGB0RdKg(this.f8854a, i10);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public void mo2719setColor8_81llA(long j10) {
        u0.m2727setNativeColor4WTKRHQ(this.f8854a, j10);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setColorFilter(c2 c2Var) {
        this.f8857d = c2Var;
        u0.setNativeColorFilter(this.f8854a, c2Var);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo, reason: not valid java name */
    public void mo2720setFilterQualityvDHp3xo(int i10) {
        u0.m2728setNativeFilterQuality50PEsBU(this.f8854a, i10);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setPathEffect(d5 d5Var) {
        u0.setNativePathEffect(this.f8854a, d5Var);
        this.f8858e = d5Var;
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setShader(Shader shader) {
        this.f8856c = shader;
        u0.setNativeShader(this.f8854a, shader);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE, reason: not valid java name */
    public void mo2721setStrokeCapBeK7IIE(int i10) {
        u0.m2729setNativeStrokeCapCSYIeUk(this.f8854a, i10);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ, reason: not valid java name */
    public void mo2722setStrokeJoinWw9F2mQ(int i10) {
        u0.m2730setNativeStrokeJoinkLtJ_vA(this.f8854a, i10);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setStrokeMiterLimit(float f10) {
        u0.setNativeStrokeMiterLimit(this.f8854a, f10);
    }

    @Override // androidx.compose.ui.graphics.z4
    public void setStrokeWidth(float f10) {
        u0.setNativeStrokeWidth(this.f8854a, f10);
    }

    @Override // androidx.compose.ui.graphics.z4
    /* JADX INFO: renamed from: setStyle-k9PVt8s, reason: not valid java name */
    public void mo2723setStylek9PVt8s(int i10) {
        u0.m2731setNativeStyle5YerkU(this.f8854a, i10);
    }

    public t0() {
        this(u0.makeNativePaint());
    }
}
