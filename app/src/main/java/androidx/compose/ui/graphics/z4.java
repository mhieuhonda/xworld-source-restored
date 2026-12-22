package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface z4 {
    @NotNull
    Paint asFrameworkPaint();

    float getAlpha();

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU */
    int mo2712getBlendMode0nO6VwU();

    /* JADX INFO: renamed from: getColor-0d7_KjU */
    long mo2713getColor0d7_KjU();

    c2 getColorFilter();

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I */
    int mo2714getFilterQualityfv9h1I();

    d5 getPathEffect();

    Shader getShader();

    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw */
    int mo2715getStrokeCapKaPHkGw();

    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8 */
    int mo2716getStrokeJoinLxFBmk8();

    float getStrokeMiterLimit();

    float getStrokeWidth();

    /* JADX INFO: renamed from: getStyle-TiuSbCo */
    int mo2717getStyleTiuSbCo();

    boolean isAntiAlias();

    void setAlpha(float f10);

    void setAntiAlias(boolean z10);

    /* JADX INFO: renamed from: setBlendMode-s9anfk8 */
    void mo2718setBlendModes9anfk8(int i10);

    /* JADX INFO: renamed from: setColor-8_81llA */
    void mo2719setColor8_81llA(long j10);

    void setColorFilter(c2 c2Var);

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo */
    void mo2720setFilterQualityvDHp3xo(int i10);

    void setPathEffect(d5 d5Var);

    void setShader(Shader shader);

    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE */
    void mo2721setStrokeCapBeK7IIE(int i10);

    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ */
    void mo2722setStrokeJoinWw9F2mQ(int i10);

    void setStrokeMiterLimit(float f10);

    void setStrokeWidth(float f10);

    /* JADX INFO: renamed from: setStyle-k9PVt8s */
    void mo2723setStylek9PVt8s(int i10);
}
