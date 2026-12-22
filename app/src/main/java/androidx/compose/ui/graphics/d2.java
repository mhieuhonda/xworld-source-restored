package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d2 {
    public static final long Color(float f10, float f11, float f12, float f13, @NotNull androidx.compose.ui.graphics.colorspace.c cVar) {
        float minValue = cVar.getMinValue(0);
        if (f10 <= cVar.getMaxValue(0) && minValue <= f10) {
            float minValue2 = cVar.getMinValue(1);
            if (f11 <= cVar.getMaxValue(1) && minValue2 <= f11) {
                float minValue3 = cVar.getMinValue(2);
                if (f12 <= cVar.getMaxValue(2) && minValue3 <= f12 && 0.0f <= f13 && f13 <= 1.0f) {
                    if (cVar.isSrgb()) {
                        return b2.m2309constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl((((((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f13 * 255.0f) + 0.5f)) << 24)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((f12 * 255.0f) + 0.5f))) & 4294967295L) << 32));
                    }
                    if (cVar.getComponentCount() != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int id$ui_graphics_release = cVar.getId$ui_graphics_release();
                    if (id$ui_graphics_release == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    short sM2581constructorimpl = j4.m2581constructorimpl(f10);
                    return b2.m2309constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j4.m2581constructorimpl(f11)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(sM2581constructorimpl) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48)) | kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j4.m2581constructorimpl(f12)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16)) | kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6)) | kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(id$ui_graphics_release) & 63)));
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f10 + ", green = " + f11 + ", blue = " + f12 + ", alpha = " + f13 + " outside the range for " + cVar).toString());
    }

    public static /* synthetic */ long Color$default(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            cVar = androidx.compose.ui.graphics.colorspace.g.INSTANCE.getSrgb();
        }
        return Color(f10, f11, f12, f13, cVar);
    }

    public static final float a(float f10) {
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        return f10;
    }

    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m2417compositeOverOWjLjI(long j10, long j11) {
        long jM2310convertvNxB06k = b2.m2310convertvNxB06k(j10, b2.m2317getColorSpaceimpl(j11));
        float fM2315getAlphaimpl = b2.m2315getAlphaimpl(j11);
        float fM2315getAlphaimpl2 = b2.m2315getAlphaimpl(jM2310convertvNxB06k);
        float f10 = 1.0f - fM2315getAlphaimpl2;
        float f11 = (fM2315getAlphaimpl * f10) + fM2315getAlphaimpl2;
        return Color(f11 == 0.0f ? 0.0f : ((b2.m2319getRedimpl(jM2310convertvNxB06k) * fM2315getAlphaimpl2) + ((b2.m2319getRedimpl(j11) * fM2315getAlphaimpl) * f10)) / f11, f11 == 0.0f ? 0.0f : ((b2.m2318getGreenimpl(jM2310convertvNxB06k) * fM2315getAlphaimpl2) + ((b2.m2318getGreenimpl(j11) * fM2315getAlphaimpl) * f10)) / f11, f11 != 0.0f ? ((b2.m2316getBlueimpl(jM2310convertvNxB06k) * fM2315getAlphaimpl2) + ((b2.m2316getBlueimpl(j11) * fM2315getAlphaimpl) * f10)) / f11 : 0.0f, f11, b2.m2317getColorSpaceimpl(j11));
    }

    /* JADX INFO: renamed from: isSpecified-8_81llA, reason: not valid java name */
    public static final boolean m2418isSpecified8_81llA(long j10) {
        return j10 != b2.Companion.m2349getUnspecified0d7_KjU();
    }

    /* JADX INFO: renamed from: isSpecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m2419isSpecified8_81llA$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-8_81llA, reason: not valid java name */
    public static final boolean m2420isUnspecified8_81llA(long j10) {
        return j10 == b2.Companion.m2349getUnspecified0d7_KjU();
    }

    /* JADX INFO: renamed from: isUnspecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m2421isUnspecified8_81llA$annotations(long j10) {
    }

    /* JADX INFO: renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m2422lerpjxsXWHM(long j10, long j11, float f10) {
        androidx.compose.ui.graphics.colorspace.c oklab = androidx.compose.ui.graphics.colorspace.g.INSTANCE.getOklab();
        long jM2310convertvNxB06k = b2.m2310convertvNxB06k(j10, oklab);
        long jM2310convertvNxB06k2 = b2.m2310convertvNxB06k(j11, oklab);
        float fM2315getAlphaimpl = b2.m2315getAlphaimpl(jM2310convertvNxB06k);
        float fM2319getRedimpl = b2.m2319getRedimpl(jM2310convertvNxB06k);
        float fM2318getGreenimpl = b2.m2318getGreenimpl(jM2310convertvNxB06k);
        float fM2316getBlueimpl = b2.m2316getBlueimpl(jM2310convertvNxB06k);
        float fM2315getAlphaimpl2 = b2.m2315getAlphaimpl(jM2310convertvNxB06k2);
        float fM2319getRedimpl2 = b2.m2319getRedimpl(jM2310convertvNxB06k2);
        float fM2318getGreenimpl2 = b2.m2318getGreenimpl(jM2310convertvNxB06k2);
        float fM2316getBlueimpl2 = b2.m2316getBlueimpl(jM2310convertvNxB06k2);
        return b2.m2310convertvNxB06k(Color(q4.b.lerp(fM2319getRedimpl, fM2319getRedimpl2, f10), q4.b.lerp(fM2318getGreenimpl, fM2318getGreenimpl2, f10), q4.b.lerp(fM2316getBlueimpl, fM2316getBlueimpl2, f10), q4.b.lerp(fM2315getAlphaimpl, fM2315getAlphaimpl2, f10), oklab), b2.m2317getColorSpaceimpl(j11));
    }

    /* JADX INFO: renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m2423luminance8_81llA(long j10) {
        androidx.compose.ui.graphics.colorspace.c cVarM2317getColorSpaceimpl = b2.m2317getColorSpaceimpl(j10);
        if (!androidx.compose.ui.graphics.colorspace.b.m2389equalsimpl0(cVarM2317getColorSpaceimpl.m2398getModelxdoWZVw(), androidx.compose.ui.graphics.colorspace.b.Companion.m2396getRgbxdoWZVw())) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) androidx.compose.ui.graphics.colorspace.b.m2392toStringimpl(cVarM2317getColorSpaceimpl.m2398getModelxdoWZVw()))).toString());
        }
        Intrinsics.checkNotNull(cVarM2317getColorSpaceimpl, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        androidx.compose.ui.graphics.colorspace.i eotfFunc$ui_graphics_release = ((Rgb) cVarM2317getColorSpaceimpl).getEotfFunc$ui_graphics_release();
        return a((float) ((eotfFunc$ui_graphics_release.invoke(b2.m2319getRedimpl(j10)) * 0.2126d) + (eotfFunc$ui_graphics_release.invoke(b2.m2318getGreenimpl(j10)) * 0.7152d) + (eotfFunc$ui_graphics_release.invoke(b2.m2316getBlueimpl(j10)) * 0.0722d)));
    }

    /* JADX INFO: renamed from: takeOrElse-DxMtmZc, reason: not valid java name */
    public static final long m2424takeOrElseDxMtmZc(long j10, @NotNull Function0<b2> function0) {
        return j10 != b2.Companion.m2349getUnspecified0d7_KjU() ? j10 : function0.invoke().m2323unboximpl();
    }

    /* JADX INFO: renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m2425toArgb8_81llA(long j10) {
        return (int) kotlin.r.m4997constructorimpl(b2.m2310convertvNxB06k(j10, androidx.compose.ui.graphics.colorspace.g.INSTANCE.getSrgb()) >>> 32);
    }

    public static /* synthetic */ long Color$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 255;
        }
        return Color(i10, i11, i12, i13);
    }

    public static final long Color(int i10) {
        return b2.m2309constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(i10) << 32));
    }

    public static final long Color(long j10) {
        return b2.m2309constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10) & 4294967295L) << 32));
    }

    public static final long Color(int i10, int i11, int i12, int i13) {
        return Color(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }
}
