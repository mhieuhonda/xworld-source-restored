package androidx.compose.ui.graphics;

import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {
    @NotNull
    /* JADX INFO: renamed from: ActualImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m2299ActualImageShaderF49vj9s(@NotNull p4 p4Var, int i10, int i11) {
        return new BitmapShader(r0.asAndroidBitmap(p4Var), d1.m2416toAndroidTileMode0vamqd0(i10), d1.m2416toAndroidTileMode0vamqd0(i11));
    }

    @NotNull
    /* JADX INFO: renamed from: ActualLinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m2300ActualLinearGradientShaderVjE6UOU(long j10, long j11, @NotNull List<b2> list, List<Float> list2, int i10) {
        a(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new LinearGradient(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), d1.m2416toAndroidTileMode0vamqd0(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: ActualRadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m2301ActualRadialGradientShader8uybcMk(long j10, float f10, @NotNull List<b2> list, List<Float> list2, int i10) {
        a(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new RadialGradient(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), f10, makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), d1.m2416toAndroidTileMode0vamqd0(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: ActualSweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m2302ActualSweepGradientShader9KIMszo(long j10, @NotNull List<b2> list, List<Float> list2) {
        a(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new SweepGradient(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors));
    }

    public static final void a(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    public static final int countTransparentColors(@NotNull List<b2> list) {
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int lastIndex = kotlin.collections.f0.getLastIndex(list);
        for (int i11 = 1; i11 < lastIndex; i11++) {
            if (b2.m2315getAlphaimpl(list.get(i11).m2323unboximpl()) == 0.0f) {
                i10++;
            }
        }
        return i10;
    }

    @NotNull
    public static final int[] makeTransparentColors(@NotNull List<b2> list, int i10) {
        int i11;
        int i12 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i12 < size) {
                iArr[i12] = d2.m2425toArgb8_81llA(list.get(i12).m2323unboximpl());
                i12++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i10];
        int lastIndex = kotlin.collections.f0.getLastIndex(list);
        int size2 = list.size();
        int i13 = 0;
        while (i12 < size2) {
            long jM2323unboximpl = list.get(i12).m2323unboximpl();
            if (b2.m2315getAlphaimpl(jM2323unboximpl) == 0.0f) {
                if (i12 == 0) {
                    i11 = i13 + 1;
                    iArr2[i13] = d2.m2425toArgb8_81llA(b2.m2312copywmQWz5c$default(list.get(1).m2323unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i12 == lastIndex) {
                    i11 = i13 + 1;
                    iArr2[i13] = d2.m2425toArgb8_81llA(b2.m2312copywmQWz5c$default(list.get(i12 - 1).m2323unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i14 = i13 + 1;
                    iArr2[i13] = d2.m2425toArgb8_81llA(b2.m2312copywmQWz5c$default(list.get(i12 - 1).m2323unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i13 += 2;
                    iArr2[i14] = d2.m2425toArgb8_81llA(b2.m2312copywmQWz5c$default(list.get(i12 + 1).m2323unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                i13 = i11;
            } else {
                iArr2[i13] = d2.m2425toArgb8_81llA(jM2323unboximpl);
                i13++;
            }
            i12++;
        }
        return iArr2;
    }

    public static final float[] makeTransparentStops(List<Float> list, @NotNull List<b2> list2, int i10) {
        if (i10 == 0) {
            if (list != null) {
                return kotlin.collections.p0.toFloatArray(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i10];
        fArr[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int lastIndex = kotlin.collections.f0.getLastIndex(list2);
        int i11 = 1;
        for (int i12 = 1; i12 < lastIndex; i12++) {
            long jM2323unboximpl = list2.get(i12).m2323unboximpl();
            float fFloatValue = list != null ? list.get(i12).floatValue() : i12 / kotlin.collections.f0.getLastIndex(list2);
            int i13 = i11 + 1;
            fArr[i11] = fFloatValue;
            if (b2.m2315getAlphaimpl(jM2323unboximpl) == 0.0f) {
                i11 += 2;
                fArr[i13] = fFloatValue;
            } else {
                i11 = i13;
            }
        }
        fArr[i11] = list != null ? list.get(kotlin.collections.f0.getLastIndex(list2)).floatValue() : 1.0f;
        return fArr;
    }
}
