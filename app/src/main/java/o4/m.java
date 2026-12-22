package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import o4.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f34042c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34043a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-MYxV2XQ, reason: not valid java name */
        public final long m5709getUnspecifiedMYxV2XQ() {
            return m.f34042c;
        }

        /* JADX INFO: renamed from: getZero-MYxV2XQ, reason: not valid java name */
        public final long m5710getZeroMYxV2XQ() {
            return m.f34041b;
        }

        public a() {
        }
    }

    static {
        float f10 = 0;
        f34041b = j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(f10), i.m5602constructorimpl(f10));
        i.a aVar = i.Companion;
        f34042c = j.m5624DpSizeYgX7TsA(aVar.m5622getUnspecifiedD9Ej5fM(), aVar.m5622getUnspecifiedD9Ej5fM());
    }

    public /* synthetic */ m(long j10) {
        this.f34043a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ m m5688boximpl(long j10) {
        return new m(j10);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public static final float m5689component1D9Ej5fM(long j10) {
        return m5700getWidthD9Ej5fM(j10);
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public static final float m5690component2D9Ej5fM(long j10) {
        return m5698getHeightD9Ej5fM(j10);
    }

    /* JADX INFO: renamed from: copy-DwJknco, reason: not valid java name */
    public static final long m5692copyDwJknco(long j10, float f10, float f11) {
        return j.m5624DpSizeYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: copy-DwJknco$default, reason: not valid java name */
    public static /* synthetic */ long m5693copyDwJknco$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m5700getWidthD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m5698getHeightD9Ej5fM(j10);
        }
        return m5692copyDwJknco(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m5695divGh9hcWk(long j10, int i10) {
        float f10 = i10;
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) / f10), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) / f10));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5696equalsimpl(long j10, Object obj) {
        return (obj instanceof m) && j10 == ((m) obj).m5708unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5697equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m5698getHeightD9Ej5fM(long j10) {
        if (j10 == f34042c) {
            throw new IllegalStateException("DpSize is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return i.m5602constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m5700getWidthD9Ej5fM(long j10) {
        if (j10 == f34042c) {
            throw new IllegalStateException("DpSize is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return i.m5602constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5702hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: minus-e_xh8Ic, reason: not valid java name */
    public static final long m5703minuse_xh8Ic(long j10, long j11) {
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) - m5700getWidthD9Ej5fM(j11)), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) - m5698getHeightD9Ej5fM(j11)));
    }

    /* JADX INFO: renamed from: plus-e_xh8Ic, reason: not valid java name */
    public static final long m5704pluse_xh8Ic(long j10, long j11) {
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) + m5700getWidthD9Ej5fM(j11)), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) + m5698getHeightD9Ej5fM(j11)));
    }

    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m5706timesGh9hcWk(long j10, int i10) {
        float f10 = i10;
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) * f10), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) * f10));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5707toStringimpl(long j10) {
        if (j10 == Companion.m5709getUnspecifiedMYxV2XQ()) {
            return "DpSize.Unspecified";
        }
        return ((Object) i.m5613toStringimpl(m5700getWidthD9Ej5fM(j10))) + " x " + ((Object) i.m5613toStringimpl(m5698getHeightD9Ej5fM(j10)));
    }

    public boolean equals(Object obj) {
        return m5696equalsimpl(this.f34043a, obj);
    }

    public int hashCode() {
        return m5702hashCodeimpl(this.f34043a);
    }

    @NotNull
    public String toString() {
        return m5707toStringimpl(this.f34043a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5708unboximpl() {
        return this.f34043a;
    }

    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m5694divGh9hcWk(long j10, float f10) {
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) / f10), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) / f10));
    }

    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m5705timesGh9hcWk(long j10, float f10) {
        return j.m5624DpSizeYgX7TsA(i.m5602constructorimpl(m5700getWidthD9Ej5fM(j10) * f10), i.m5602constructorimpl(m5698getHeightD9Ej5fM(j10) * f10));
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5699getHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5701getWidthD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5691constructorimpl(long j10) {
        return j10;
    }
}
