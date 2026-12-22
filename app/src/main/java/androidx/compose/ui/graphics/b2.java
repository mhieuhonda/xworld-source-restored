package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.Rgb;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f8590b = d2.Color(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8591c = d2.Color(4282664004L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f8592d = d2.Color(4287137928L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f8593e = d2.Color(4291611852L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f8594f = d2.Color(4294967295L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f8595g = d2.Color(4294901760L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f8596h = d2.Color(4278255360L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f8597i = d2.Color(4278190335L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f8598j = d2.Color(4294967040L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f8599k = d2.Color(4278255615L);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f8600l = d2.Color(4294902015L);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f8601m = d2.Color(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f8602n = d2.Color(0.0f, 0.0f, 0.0f, 0.0f, androidx.compose.ui.graphics.colorspace.g.INSTANCE.getUnspecified$ui_graphics_release());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8603a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getBlack-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2324getBlack0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getBlue-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2325getBlue0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getCyan-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2326getCyan0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getDarkGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2327getDarkGray0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2328getGray0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getGreen-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2329getGreen0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getLightGray-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2330getLightGray0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getMagenta-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2331getMagenta0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getRed-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2332getRed0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getTransparent-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2333getTransparent0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2334getUnspecified0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getWhite-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2335getWhite0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: getYellow-0d7_KjU$annotations, reason: not valid java name */
        public static /* synthetic */ void m2336getYellow0d7_KjU$annotations() {
        }

        /* JADX INFO: renamed from: hsl-JlNiLsg$default, reason: not valid java name */
        public static /* synthetic */ long m2337hslJlNiLsg$default(a aVar, float f10, float f11, float f12, float f13, Rgb rgb, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                f13 = 1.0f;
            }
            float f14 = f13;
            if ((i10 & 16) != 0) {
                rgb = androidx.compose.ui.graphics.colorspace.g.INSTANCE.getSrgb();
            }
            return aVar.m2352hslJlNiLsg(f10, f11, f12, f14, rgb);
        }

        /* JADX INFO: renamed from: hsv-JlNiLsg$default, reason: not valid java name */
        public static /* synthetic */ long m2338hsvJlNiLsg$default(a aVar, float f10, float f11, float f12, float f13, Rgb rgb, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                f13 = 1.0f;
            }
            float f14 = f13;
            if ((i10 & 16) != 0) {
                rgb = androidx.compose.ui.graphics.colorspace.g.INSTANCE.getSrgb();
            }
            return aVar.m2353hsvJlNiLsg(f10, f11, f12, f14, rgb);
        }

        public final float a(int i10, float f10, float f11, float f12) {
            float f13 = (i10 + (f10 / 30.0f)) % 12.0f;
            return f12 - ((f11 * Math.min(f12, 1.0f - f12)) * Math.max(-1.0f, Math.min(f13 - 3, Math.min(9 - f13, 1.0f))));
        }

        public final float b(int i10, float f10, float f11, float f12) {
            float f13 = (i10 + (f10 / 60.0f)) % 6.0f;
            return f12 - ((f11 * f12) * Math.max(0.0f, Math.min(f13, Math.min(4 - f13, 1.0f))));
        }

        /* JADX INFO: renamed from: getBlack-0d7_KjU, reason: not valid java name */
        public final long m2339getBlack0d7_KjU() {
            return b2.f8590b;
        }

        /* JADX INFO: renamed from: getBlue-0d7_KjU, reason: not valid java name */
        public final long m2340getBlue0d7_KjU() {
            return b2.f8597i;
        }

        /* JADX INFO: renamed from: getCyan-0d7_KjU, reason: not valid java name */
        public final long m2341getCyan0d7_KjU() {
            return b2.f8599k;
        }

        /* JADX INFO: renamed from: getDarkGray-0d7_KjU, reason: not valid java name */
        public final long m2342getDarkGray0d7_KjU() {
            return b2.f8591c;
        }

        /* JADX INFO: renamed from: getGray-0d7_KjU, reason: not valid java name */
        public final long m2343getGray0d7_KjU() {
            return b2.f8592d;
        }

        /* JADX INFO: renamed from: getGreen-0d7_KjU, reason: not valid java name */
        public final long m2344getGreen0d7_KjU() {
            return b2.f8596h;
        }

        /* JADX INFO: renamed from: getLightGray-0d7_KjU, reason: not valid java name */
        public final long m2345getLightGray0d7_KjU() {
            return b2.f8593e;
        }

        /* JADX INFO: renamed from: getMagenta-0d7_KjU, reason: not valid java name */
        public final long m2346getMagenta0d7_KjU() {
            return b2.f8600l;
        }

        /* JADX INFO: renamed from: getRed-0d7_KjU, reason: not valid java name */
        public final long m2347getRed0d7_KjU() {
            return b2.f8595g;
        }

        /* JADX INFO: renamed from: getTransparent-0d7_KjU, reason: not valid java name */
        public final long m2348getTransparent0d7_KjU() {
            return b2.f8601m;
        }

        /* JADX INFO: renamed from: getUnspecified-0d7_KjU, reason: not valid java name */
        public final long m2349getUnspecified0d7_KjU() {
            return b2.f8602n;
        }

        /* JADX INFO: renamed from: getWhite-0d7_KjU, reason: not valid java name */
        public final long m2350getWhite0d7_KjU() {
            return b2.f8594f;
        }

        /* JADX INFO: renamed from: getYellow-0d7_KjU, reason: not valid java name */
        public final long m2351getYellow0d7_KjU() {
            return b2.f8598j;
        }

        /* JADX INFO: renamed from: hsl-JlNiLsg, reason: not valid java name */
        public final long m2352hslJlNiLsg(float f10, float f11, float f12, float f13, @NotNull Rgb rgb) {
            if (0.0f <= f10 && f10 <= 360.0f && 0.0f <= f11 && f11 <= 1.0f && 0.0f <= f12 && f12 <= 1.0f) {
                return d2.Color(a(0, f10, f11, f12), a(8, f10, f11, f12), a(4, f10, f11, f12), f13, rgb);
            }
            throw new IllegalArgumentException(("HSL (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)").toString());
        }

        /* JADX INFO: renamed from: hsv-JlNiLsg, reason: not valid java name */
        public final long m2353hsvJlNiLsg(float f10, float f11, float f12, float f13, @NotNull Rgb rgb) {
            if (0.0f <= f10 && f10 <= 360.0f && 0.0f <= f11 && f11 <= 1.0f && 0.0f <= f12 && f12 <= 1.0f) {
                return d2.Color(b(5, f10, f11, f12), b(3, f10, f11, f12), b(1, f10, f11, f12), f13, rgb);
            }
            throw new IllegalArgumentException(("HSV (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)").toString());
        }

        public a() {
        }
    }

    public /* synthetic */ b2(long j10) {
        this.f8603a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b2 m2303boximpl(long j10) {
        return new b2(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m2304component1impl(long j10) {
        return m2319getRedimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m2305component2impl(long j10) {
        return m2318getGreenimpl(j10);
    }

    /* JADX INFO: renamed from: component3-impl, reason: not valid java name */
    public static final float m2306component3impl(long j10) {
        return m2316getBlueimpl(j10);
    }

    /* JADX INFO: renamed from: component4-impl, reason: not valid java name */
    public static final float m2307component4impl(long j10) {
        return m2315getAlphaimpl(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component5-impl, reason: not valid java name */
    public static final androidx.compose.ui.graphics.colorspace.c m2308component5impl(long j10) {
        return m2317getColorSpaceimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2309constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: convert-vNxB06k, reason: not valid java name */
    public static final long m2310convertvNxB06k(long j10, @NotNull androidx.compose.ui.graphics.colorspace.c cVar) {
        androidx.compose.ui.graphics.colorspace.c cVarM2317getColorSpaceimpl = m2317getColorSpaceimpl(j10);
        return Intrinsics.areEqual(cVar, cVarM2317getColorSpaceimpl) ? j10 : androidx.compose.ui.graphics.colorspace.d.m2400connectYBCOT_4$default(cVarM2317getColorSpaceimpl, cVar, 0, 2, null).mo2402transformToColorwmQWz5c$ui_graphics_release(m2319getRedimpl(j10), m2318getGreenimpl(j10), m2316getBlueimpl(j10), m2315getAlphaimpl(j10));
    }

    /* JADX INFO: renamed from: copy-wmQWz5c, reason: not valid java name */
    public static final long m2311copywmQWz5c(long j10, float f10, float f11, float f12, float f13) {
        return d2.Color(f11, f12, f13, f10, m2317getColorSpaceimpl(j10));
    }

    /* JADX INFO: renamed from: copy-wmQWz5c$default, reason: not valid java name */
    public static /* synthetic */ long m2312copywmQWz5c$default(long j10, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m2315getAlphaimpl(j10);
        }
        float f14 = f10;
        if ((i10 & 2) != 0) {
            f11 = m2319getRedimpl(j10);
        }
        float f15 = f11;
        if ((i10 & 4) != 0) {
            f12 = m2318getGreenimpl(j10);
        }
        float f16 = f12;
        if ((i10 & 8) != 0) {
            f13 = m2316getBlueimpl(j10);
        }
        return m2311copywmQWz5c(j10, f14, f15, f16, f13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2313equalsimpl(long j10, Object obj) {
        return (obj instanceof b2) && j10 == ((b2) obj).m2323unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2314equalsimpl0(long j10, long j11) {
        return kotlin.r.m4999equalsimpl0(j10, j11);
    }

    public static /* synthetic */ void getAlpha$annotations() {
    }

    /* JADX INFO: renamed from: getAlpha-impl, reason: not valid java name */
    public static final float m2315getAlphaimpl(long j10) {
        float fUlongToDouble;
        float f10;
        if (kotlin.r.m4997constructorimpl(63 & j10) == 0) {
            fUlongToDouble = (float) kotlin.w.ulongToDouble(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 56) & 255));
            f10 = 255.0f;
        } else {
            fUlongToDouble = (float) kotlin.w.ulongToDouble(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 6) & 1023));
            f10 = 1023.0f;
        }
        return fUlongToDouble / f10;
    }

    public static /* synthetic */ void getBlue$annotations() {
    }

    /* JADX INFO: renamed from: getBlue-impl, reason: not valid java name */
    public static final float m2316getBlueimpl(long j10) {
        return kotlin.r.m4997constructorimpl(63 & j10) == 0 ? ((float) kotlin.w.ulongToDouble(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 32) & 255))) / 255.0f : j4.m2598toFloatimpl(j4.m2582constructorimpl((short) kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    public static /* synthetic */ void getColorSpace$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: getColorSpace-impl, reason: not valid java name */
    public static final androidx.compose.ui.graphics.colorspace.c m2317getColorSpaceimpl(long j10) {
        androidx.compose.ui.graphics.colorspace.g gVar = androidx.compose.ui.graphics.colorspace.g.INSTANCE;
        return gVar.getColorSpacesArray$ui_graphics_release()[(int) kotlin.r.m4997constructorimpl(j10 & 63)];
    }

    public static /* synthetic */ void getGreen$annotations() {
    }

    /* JADX INFO: renamed from: getGreen-impl, reason: not valid java name */
    public static final float m2318getGreenimpl(long j10) {
        return kotlin.r.m4997constructorimpl(63 & j10) == 0 ? ((float) kotlin.w.ulongToDouble(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 40) & 255))) / 255.0f : j4.m2598toFloatimpl(j4.m2582constructorimpl((short) kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    public static /* synthetic */ void getRed$annotations() {
    }

    /* JADX INFO: renamed from: getRed-impl, reason: not valid java name */
    public static final float m2319getRedimpl(long j10) {
        return kotlin.r.m4997constructorimpl(63 & j10) == 0 ? ((float) kotlin.w.ulongToDouble(kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 48) & 255))) / 255.0f : j4.m2598toFloatimpl(j4.m2582constructorimpl((short) kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(j10 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2320hashCodeimpl(long j10) {
        return kotlin.r.m5000hashCodeimpl(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2321toStringimpl(long j10) {
        return "Color(" + m2319getRedimpl(j10) + ", " + m2318getGreenimpl(j10) + ", " + m2316getBlueimpl(j10) + ", " + m2315getAlphaimpl(j10) + ", " + m2317getColorSpaceimpl(j10).getName() + ')';
    }

    public boolean equals(Object obj) {
        return m2313equalsimpl(this.f8603a, obj);
    }

    /* JADX INFO: renamed from: getValue-s-VKNKU, reason: not valid java name */
    public final long m2322getValuesVKNKU() {
        return this.f8603a;
    }

    public int hashCode() {
        return m2320hashCodeimpl(this.f8603a);
    }

    @NotNull
    public String toString() {
        return m2321toStringimpl(this.f8603a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2323unboximpl() {
        return this.f8603a;
    }
}
