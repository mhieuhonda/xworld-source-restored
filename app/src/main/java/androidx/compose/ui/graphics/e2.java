package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f8725a;

    public /* synthetic */ e2(float[] fArr) {
        this.f8725a = fArr;
    }

    public static final float a(float[] fArr, float[] fArr2, int i10, float[] fArr3, int i11) {
        int i12 = i10 * 5;
        return (fArr2[i12] * fArr3[i11]) + (fArr2[i12 + 1] * fArr3[5 + i11]) + (fArr2[i12 + 2] * fArr3[10 + i11]) + (fArr2[i12 + 3] * fArr3[15 + i11]);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e2 m2438boximpl(float[] fArr) {
        return new e2(fArr);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m2439constructorimpl(@NotNull float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m2440constructorimpl$default(float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        }
        return m2439constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: convertRgbToYuv-impl, reason: not valid java name */
    public static final void m2441convertRgbToYuvimpl(float[] fArr) {
        m2447resetimpl(fArr);
        fArr[0] = 0.299f;
        fArr[1] = 0.587f;
        fArr[2] = 0.114f;
        fArr[5] = -0.16874f;
        fArr[6] = -0.33126f;
        fArr[7] = 0.5f;
        fArr[10] = 0.5f;
        fArr[11] = -0.41869f;
        fArr[12] = -0.08131f;
    }

    /* JADX INFO: renamed from: convertYuvToRgb-impl, reason: not valid java name */
    public static final void m2442convertYuvToRgbimpl(float[] fArr) {
        m2447resetimpl(fArr);
        fArr[2] = 1.402f;
        fArr[5] = 1.0f;
        fArr[6] = -0.34414f;
        fArr[7] = -0.71414f;
        fArr[10] = 1.0f;
        fArr[11] = 1.772f;
        fArr[12] = 0.0f;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2443equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof e2) && Intrinsics.areEqual(fArr, ((e2) obj).m2457unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2444equalsimpl0(float[] fArr, float[] fArr2) {
        return Intrinsics.areEqual(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m2445getimpl(float[] fArr, int i10, int i11) {
        return fArr[(i10 * 5) + i11];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2446hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m2447resetimpl(float[] fArr) {
        kotlin.collections.p.fill$default(fArr, 0.0f, 0, 0, 6, (Object) null);
        fArr[0] = 1.0f;
        fArr[12] = 1.0f;
        fArr[6] = 1.0f;
        fArr[18] = 1.0f;
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m2448setimpl(float[] fArr, int i10, int i11, float f10) {
        fArr[(i10 * 5) + i11] = f10;
    }

    /* JADX INFO: renamed from: set-jHG-Opc, reason: not valid java name */
    public static final void m2449setjHGOpc(float[] fArr, @NotNull float[] fArr2) {
        kotlin.collections.p.copyInto$default(fArr2, fArr, 0, 0, 0, 14, (Object) null);
    }

    /* JADX INFO: renamed from: setToRotateBlue-impl, reason: not valid java name */
    public static final void m2450setToRotateBlueimpl(float[] fArr, float f10) {
        m2447resetimpl(fArr);
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        fArr[6] = fCos;
        fArr[0] = fCos;
        fArr[1] = fSin;
        fArr[5] = -fSin;
    }

    /* JADX INFO: renamed from: setToRotateGreen-impl, reason: not valid java name */
    public static final void m2451setToRotateGreenimpl(float[] fArr, float f10) {
        m2447resetimpl(fArr);
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        fArr[12] = fCos;
        fArr[0] = fCos;
        fArr[2] = -fSin;
        fArr[10] = fSin;
    }

    /* JADX INFO: renamed from: setToRotateRed-impl, reason: not valid java name */
    public static final void m2452setToRotateRedimpl(float[] fArr, float f10) {
        m2447resetimpl(fArr);
        double d10 = (((double) f10) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        fArr[12] = fCos;
        fArr[6] = fCos;
        fArr[7] = fSin;
        fArr[11] = -fSin;
    }

    /* JADX INFO: renamed from: setToSaturation-impl, reason: not valid java name */
    public static final void m2453setToSaturationimpl(float[] fArr, float f10) {
        m2447resetimpl(fArr);
        float f11 = 1 - f10;
        float f12 = 0.213f * f11;
        float f13 = 0.715f * f11;
        float f14 = f11 * 0.072f;
        fArr[0] = f12 + f10;
        fArr[1] = f13;
        fArr[2] = f14;
        fArr[5] = f12;
        fArr[6] = f13 + f10;
        fArr[7] = f14;
        fArr[10] = f12;
        fArr[11] = f13;
        fArr[12] = f14 + f10;
    }

    /* JADX INFO: renamed from: setToScale-impl, reason: not valid java name */
    public static final void m2454setToScaleimpl(float[] fArr, float f10, float f11, float f12, float f13) {
        m2447resetimpl(fArr);
        fArr[0] = f10;
        fArr[6] = f11;
        fArr[12] = f12;
        fArr[18] = f13;
    }

    /* JADX INFO: renamed from: timesAssign-jHG-Opc, reason: not valid java name */
    public static final void m2455timesAssignjHGOpc(float[] fArr, @NotNull float[] fArr2) {
        float fA = a(fArr, fArr, 0, fArr2, 0);
        float fA2 = a(fArr, fArr, 0, fArr2, 1);
        float fA3 = a(fArr, fArr, 0, fArr2, 2);
        float fA4 = a(fArr, fArr, 0, fArr2, 3);
        float f10 = (fArr[0] * fArr2[4]) + (fArr[1] * fArr2[9]) + (fArr[2] * fArr2[14]) + (fArr[3] * fArr2[19]) + fArr[4];
        float fA5 = a(fArr, fArr, 1, fArr2, 0);
        float fA6 = a(fArr, fArr, 1, fArr2, 1);
        float fA7 = a(fArr, fArr, 1, fArr2, 2);
        float fA8 = a(fArr, fArr, 1, fArr2, 3);
        float f11 = (fArr[5] * fArr2[4]) + (fArr[6] * fArr2[9]) + (fArr[7] * fArr2[14]) + (fArr[8] * fArr2[19]) + fArr[9];
        float fA9 = a(fArr, fArr, 2, fArr2, 0);
        float fA10 = a(fArr, fArr, 2, fArr2, 1);
        float fA11 = a(fArr, fArr, 2, fArr2, 2);
        float fA12 = a(fArr, fArr, 2, fArr2, 3);
        float f12 = (fArr[10] * fArr2[4]) + (fArr[11] * fArr2[9]) + (fArr[12] * fArr2[14]) + (fArr[13] * fArr2[19]) + fArr[14];
        float fA13 = a(fArr, fArr, 3, fArr2, 0);
        float fA14 = a(fArr, fArr, 3, fArr2, 1);
        float fA15 = a(fArr, fArr, 3, fArr2, 2);
        float fA16 = a(fArr, fArr, 3, fArr2, 3);
        float f13 = (fArr[15] * fArr2[4]) + (fArr[16] * fArr2[9]) + (fArr[17] * fArr2[14]) + (fArr[18] * fArr2[19]) + fArr[19];
        fArr[0] = fA;
        fArr[1] = fA2;
        fArr[2] = fA3;
        fArr[3] = fA4;
        fArr[4] = f10;
        fArr[5] = fA5;
        fArr[6] = fA6;
        fArr[7] = fA7;
        fArr[8] = fA8;
        fArr[9] = f11;
        fArr[10] = fA9;
        fArr[11] = fA10;
        fArr[12] = fA11;
        fArr[13] = fA12;
        fArr[14] = f12;
        fArr[15] = fA13;
        fArr[16] = fA14;
        fArr[17] = fA15;
        fArr[18] = fA16;
        fArr[19] = f13;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2456toStringimpl(float[] fArr) {
        return "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
    }

    public boolean equals(Object obj) {
        return m2443equalsimpl(this.f8725a, obj);
    }

    @NotNull
    public final float[] getValues() {
        return this.f8725a;
    }

    public int hashCode() {
        return m2446hashCodeimpl(this.f8725a);
    }

    public String toString() {
        return m2456toStringimpl(this.f8725a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m2457unboximpl() {
        return this.f8725a;
    }
}
