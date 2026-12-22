package androidx.compose.ui.text;

import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import androidx.compose.ui.graphics.x5;
import androidx.compose.ui.graphics.y5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SpanStyleKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f10256a = o4.y.getSp(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10257b = o4.y.getSp(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f10258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f10259d;

    static {
        b2.a aVar = b2.Companion;
        f10258c = aVar.m2348getTransparent0d7_KjU();
        f10259d = aVar.m2339getBlack0d7_KjU();
    }

    public static final v a(v vVar, v vVar2, float f10) {
        if (vVar == null && vVar2 == null) {
            return null;
        }
        if (vVar == null) {
            vVar = v.Companion.getDefault();
        }
        if (vVar2 == null) {
            vVar2 = v.Companion.getDefault();
        }
        return b.lerp(vVar, vVar2, f10);
    }

    public static final v b(y yVar, v vVar) {
        return yVar.getPlatformStyle() == null ? vVar : vVar == null ? yVar.getPlatformStyle() : yVar.getPlatformStyle().merge(vVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029 A[PHI: r11
      0x0029: PHI (r11v7 long) = 
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v8 long)
     binds: [B:35:0x009a, B:47:0x00cc, B:44:0x00c0, B:41:0x00b4, B:38:0x00a8, B:33:0x008c, B:28:0x007d, B:24:0x006b, B:21:0x0063, B:18:0x0057, B:15:0x004b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017b  */
    @org.jetbrains.annotations.NotNull
    /* JADX INFO: renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.text.y m3290fastMergedSHsh3o(@org.jetbrains.annotations.NotNull androidx.compose.ui.text.y r21, long r22, androidx.compose.ui.graphics.q1 r24, float r25, long r26, androidx.compose.ui.text.font.b0 r28, androidx.compose.ui.text.font.x r29, androidx.compose.ui.text.font.y r30, androidx.compose.ui.text.font.m r31, java.lang.String r32, long r33, androidx.compose.ui.text.style.a r35, androidx.compose.ui.text.style.n r36, n4.h r37, long r38, androidx.compose.ui.text.style.j r40, androidx.compose.ui.graphics.x5 r41, androidx.compose.ui.text.v r42, a4.j r43) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.SpanStyleKt.m3290fastMergedSHsh3o(androidx.compose.ui.text.y, long, androidx.compose.ui.graphics.q1, float, long, androidx.compose.ui.text.font.b0, androidx.compose.ui.text.font.x, androidx.compose.ui.text.font.y, androidx.compose.ui.text.font.m, java.lang.String, long, androidx.compose.ui.text.style.a, androidx.compose.ui.text.style.n, n4.h, long, androidx.compose.ui.text.style.j, androidx.compose.ui.graphics.x5, androidx.compose.ui.text.v, a4.j):androidx.compose.ui.text.y");
    }

    @NotNull
    public static final y lerp(@NotNull y yVar, @NotNull y yVar2, float f10) {
        androidx.compose.ui.text.style.m mVarLerp = androidx.compose.ui.text.style.l.lerp(yVar.getTextForegroundStyle$ui_text_release(), yVar2.getTextForegroundStyle$ui_text_release(), f10);
        androidx.compose.ui.text.font.m mVar = (androidx.compose.ui.text.font.m) lerpDiscrete(yVar.getFontFamily(), yVar2.getFontFamily(), f10);
        long jM3291lerpTextUnitInheritableC3pnCVY = m3291lerpTextUnitInheritableC3pnCVY(yVar.m3790getFontSizeXSAIIZE(), yVar2.m3790getFontSizeXSAIIZE(), f10);
        androidx.compose.ui.text.font.b0 fontWeight = yVar.getFontWeight();
        if (fontWeight == null) {
            fontWeight = androidx.compose.ui.text.font.b0.Companion.getNormal();
        }
        androidx.compose.ui.text.font.b0 fontWeight2 = yVar2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = androidx.compose.ui.text.font.b0.Companion.getNormal();
        }
        androidx.compose.ui.text.font.b0 b0VarLerp = androidx.compose.ui.text.font.c0.lerp(fontWeight, fontWeight2, f10);
        androidx.compose.ui.text.font.x xVar = (androidx.compose.ui.text.font.x) lerpDiscrete(yVar.m3791getFontStyle4Lr2A7w(), yVar2.m3791getFontStyle4Lr2A7w(), f10);
        androidx.compose.ui.text.font.y yVar3 = (androidx.compose.ui.text.font.y) lerpDiscrete(yVar.m3792getFontSynthesisZQGJjVo(), yVar2.m3792getFontSynthesisZQGJjVo(), f10);
        String str = (String) lerpDiscrete(yVar.getFontFeatureSettings(), yVar2.getFontFeatureSettings(), f10);
        long jM3291lerpTextUnitInheritableC3pnCVY2 = m3291lerpTextUnitInheritableC3pnCVY(yVar.m3793getLetterSpacingXSAIIZE(), yVar2.m3793getLetterSpacingXSAIIZE(), f10);
        androidx.compose.ui.text.style.a aVarM3788getBaselineShift5SSeXJ0 = yVar.m3788getBaselineShift5SSeXJ0();
        float fM3606unboximpl = aVarM3788getBaselineShift5SSeXJ0 != null ? aVarM3788getBaselineShift5SSeXJ0.m3606unboximpl() : androidx.compose.ui.text.style.a.m3601constructorimpl(0.0f);
        androidx.compose.ui.text.style.a aVarM3788getBaselineShift5SSeXJ02 = yVar2.m3788getBaselineShift5SSeXJ0();
        float fM3613lerpjWV1Mfo = androidx.compose.ui.text.style.b.m3613lerpjWV1Mfo(fM3606unboximpl, aVarM3788getBaselineShift5SSeXJ02 != null ? aVarM3788getBaselineShift5SSeXJ02.m3606unboximpl() : androidx.compose.ui.text.style.a.m3601constructorimpl(0.0f), f10);
        androidx.compose.ui.text.style.n textGeometricTransform = yVar.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = androidx.compose.ui.text.style.n.Companion.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.n textGeometricTransform2 = yVar2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = androidx.compose.ui.text.style.n.Companion.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.n nVarLerp = androidx.compose.ui.text.style.o.lerp(textGeometricTransform, textGeometricTransform2, f10);
        n4.h hVar = (n4.h) lerpDiscrete(yVar.getLocaleList(), yVar2.getLocaleList(), f10);
        long jM2422lerpjxsXWHM = d2.m2422lerpjxsXWHM(yVar.m3787getBackground0d7_KjU(), yVar2.m3787getBackground0d7_KjU(), f10);
        androidx.compose.ui.text.style.j jVar = (androidx.compose.ui.text.style.j) lerpDiscrete(yVar.getTextDecoration(), yVar2.getTextDecoration(), f10);
        x5 shadow = yVar.getShadow();
        if (shadow == null) {
            shadow = new x5(0L, 0L, 0.0f, 7, null);
        }
        x5 shadow2 = yVar2.getShadow();
        if (shadow2 == null) {
            shadow2 = new x5(0L, 0L, 0.0f, 7, null);
        }
        return new y(mVarLerp, jM3291lerpTextUnitInheritableC3pnCVY, b0VarLerp, xVar, yVar3, mVar, str, jM3291lerpTextUnitInheritableC3pnCVY2, androidx.compose.ui.text.style.a.m3600boximpl(fM3613lerpjWV1Mfo), nVarLerp, hVar, jM2422lerpjxsXWHM, jVar, y5.lerp(shadow, shadow2, f10), a(yVar.getPlatformStyle(), yVar2.getPlatformStyle(), f10), (a4.j) lerpDiscrete(yVar.getDrawStyle(), yVar2.getDrawStyle(), f10), (DefaultConstructorMarker) null);
    }

    public static final <T> T lerpDiscrete(T t10, T t11, float f10) {
        return ((double) f10) < 0.5d ? t10 : t11;
    }

    /* JADX INFO: renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m3291lerpTextUnitInheritableC3pnCVY(long j10, long j11, float f10) {
        return (o4.y.m5801isUnspecifiedR2X_6o(j10) || o4.y.m5801isUnspecifiedR2X_6o(j11)) ? ((o4.x) lerpDiscrete(o4.x.m5773boximpl(j10), o4.x.m5773boximpl(j11), f10)).m5792unboximpl() : o4.y.m5803lerpC3pnCVY(j10, j11, f10);
    }

    @NotNull
    public static final y resolveSpanStyleDefaults(@NotNull y yVar) {
        androidx.compose.ui.text.style.m mVarTakeOrElse = yVar.getTextForegroundStyle$ui_text_release().takeOrElse(new Function0<androidx.compose.ui.text.style.m>() { // from class: androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final androidx.compose.ui.text.style.m invoke() {
                return androidx.compose.ui.text.style.m.Companion.m3734from8_81llA(SpanStyleKt.f10259d);
            }
        });
        long jM3790getFontSizeXSAIIZE = o4.y.m5801isUnspecifiedR2X_6o(yVar.m3790getFontSizeXSAIIZE()) ? f10256a : yVar.m3790getFontSizeXSAIIZE();
        androidx.compose.ui.text.font.b0 fontWeight = yVar.getFontWeight();
        if (fontWeight == null) {
            fontWeight = androidx.compose.ui.text.font.b0.Companion.getNormal();
        }
        androidx.compose.ui.text.font.b0 b0Var = fontWeight;
        androidx.compose.ui.text.font.x xVarM3791getFontStyle4Lr2A7w = yVar.m3791getFontStyle4Lr2A7w();
        androidx.compose.ui.text.font.x xVarM3434boximpl = androidx.compose.ui.text.font.x.m3434boximpl(xVarM3791getFontStyle4Lr2A7w != null ? xVarM3791getFontStyle4Lr2A7w.m3440unboximpl() : androidx.compose.ui.text.font.x.Companion.m3444getNormal_LCdwA());
        androidx.compose.ui.text.font.y yVarM3792getFontSynthesisZQGJjVo = yVar.m3792getFontSynthesisZQGJjVo();
        androidx.compose.ui.text.font.y yVarM3445boximpl = androidx.compose.ui.text.font.y.m3445boximpl(yVarM3792getFontSynthesisZQGJjVo != null ? yVarM3792getFontSynthesisZQGJjVo.m3453unboximpl() : androidx.compose.ui.text.font.y.Companion.m3454getAllGVVA2EU());
        androidx.compose.ui.text.font.m fontFamily = yVar.getFontFamily();
        if (fontFamily == null) {
            fontFamily = androidx.compose.ui.text.font.m.Companion.getDefault();
        }
        androidx.compose.ui.text.font.m mVar = fontFamily;
        String fontFeatureSettings = yVar.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long jM3793getLetterSpacingXSAIIZE = o4.y.m5801isUnspecifiedR2X_6o(yVar.m3793getLetterSpacingXSAIIZE()) ? f10257b : yVar.m3793getLetterSpacingXSAIIZE();
        androidx.compose.ui.text.style.a aVarM3788getBaselineShift5SSeXJ0 = yVar.m3788getBaselineShift5SSeXJ0();
        androidx.compose.ui.text.style.a aVarM3600boximpl = androidx.compose.ui.text.style.a.m3600boximpl(aVarM3788getBaselineShift5SSeXJ0 != null ? aVarM3788getBaselineShift5SSeXJ0.m3606unboximpl() : androidx.compose.ui.text.style.a.Companion.m3610getNoney9eOQZs());
        androidx.compose.ui.text.style.n textGeometricTransform = yVar.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = androidx.compose.ui.text.style.n.Companion.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.n nVar = textGeometricTransform;
        n4.h localeList = yVar.getLocaleList();
        if (localeList == null) {
            localeList = n4.h.Companion.getCurrent();
        }
        n4.h hVar = localeList;
        long jM3787getBackground0d7_KjU = yVar.m3787getBackground0d7_KjU();
        if (jM3787getBackground0d7_KjU == b2.Companion.m2349getUnspecified0d7_KjU()) {
            jM3787getBackground0d7_KjU = f10258c;
        }
        long j10 = jM3787getBackground0d7_KjU;
        androidx.compose.ui.text.style.j textDecoration = yVar.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = androidx.compose.ui.text.style.j.Companion.getNone();
        }
        androidx.compose.ui.text.style.j jVar = textDecoration;
        x5 shadow = yVar.getShadow();
        if (shadow == null) {
            shadow = x5.Companion.getNone();
        }
        x5 x5Var = shadow;
        v platformStyle = yVar.getPlatformStyle();
        a4.j drawStyle = yVar.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = a4.n.INSTANCE;
        }
        return new y(mVarTakeOrElse, jM3790getFontSizeXSAIIZE, b0Var, xVarM3434boximpl, yVarM3445boximpl, mVar, str, jM3793getLetterSpacingXSAIIZE, aVarM3600boximpl, nVar, hVar, j10, jVar, x5Var, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }
}
