package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m4 extends o4.e {
    float getAlpha();

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    long mo2652getAmbientShadowColor0d7_KjU();

    float getCameraDistance();

    boolean getClip();

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    int mo2653getCompositingStrategyNrFUSI();

    @Override // o4.e
    /* synthetic */ float getDensity();

    @Override // o4.e, o4.o
    /* synthetic */ float getFontScale();

    n5 getRenderEffect();

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    @NotNull
    z5 getShape();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    long mo2654getSizeNHjbRc();

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    long mo2655getSpotShadowColor0d7_KjU();

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    long mo2656getTransformOriginSzJe1aQ();

    float getTranslationX();

    float getTranslationY();

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    void setAlpha(float f10);

    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    void mo2657setAmbientShadowColor8_81llA(long j10);

    void setCameraDistance(float f10);

    void setClip(boolean z10);

    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
    void mo2658setCompositingStrategyaDBOjCE(int i10);

    void setRenderEffect(n5 n5Var);

    void setRotationX(float f10);

    void setRotationY(float f10);

    void setRotationZ(float f10);

    void setScaleX(float f10);

    void setScaleY(float f10);

    void setShadowElevation(float f10);

    void setShape(@NotNull z5 z5Var);

    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    void mo2659setSpotShadowColor8_81llA(long j10);

    /* JADX INFO: renamed from: setTransformOrigin-__ExYCQ, reason: not valid java name */
    void mo2660setTransformOrigin__ExYCQ(long j10);

    void setTranslationX(float f10);

    void setTranslationY(float f10);

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @Override // o4.e
    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar);

    @Override // o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10);

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10);
}
