package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Comparable {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f34030b = m5602constructorimpl(0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f34031c = m5602constructorimpl(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f34032d = m5602constructorimpl(Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34033a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHairline-D9Ej5fM, reason: not valid java name */
        public final float m5620getHairlineD9Ej5fM() {
            return i.f34030b;
        }

        /* JADX INFO: renamed from: getInfinity-D9Ej5fM, reason: not valid java name */
        public final float m5621getInfinityD9Ej5fM() {
            return i.f34031c;
        }

        /* JADX INFO: renamed from: getUnspecified-D9Ej5fM, reason: not valid java name */
        public final float m5622getUnspecifiedD9Ej5fM() {
            return i.f34032d;
        }

        public a() {
        }

        /* JADX INFO: renamed from: getHairline-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5617getHairlineD9Ej5fM$annotations() {
        }

        /* JADX INFO: renamed from: getInfinity-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5618getInfinityD9Ej5fM$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m5619getUnspecifiedD9Ej5fM$annotations() {
        }
    }

    public /* synthetic */ i(float f10) {
        this.f34033a = f10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ i m5600boximpl(float f10) {
        return new i(f10);
    }

    /* JADX INFO: renamed from: div-0680j_4, reason: not valid java name */
    public static final float m5603div0680j_4(float f10, float f11) {
        return f10 / f11;
    }

    /* JADX INFO: renamed from: div-u2uoSUM, reason: not valid java name */
    public static final float m5604divu2uoSUM(float f10, float f11) {
        return m5602constructorimpl(f10 / f11);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5606equalsimpl(float f10, Object obj) {
        return (obj instanceof i) && Float.compare(f10, ((i) obj).m5616unboximpl()) == 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5607equalsimpl0(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5608hashCodeimpl(float f10) {
        return Float.floatToIntBits(f10);
    }

    /* JADX INFO: renamed from: minus-5rwHm24, reason: not valid java name */
    public static final float m5609minus5rwHm24(float f10, float f11) {
        return m5602constructorimpl(f10 - f11);
    }

    /* JADX INFO: renamed from: plus-5rwHm24, reason: not valid java name */
    public static final float m5610plus5rwHm24(float f10, float f11) {
        return m5602constructorimpl(f10 + f11);
    }

    /* JADX INFO: renamed from: times-u2uoSUM, reason: not valid java name */
    public static final float m5611timesu2uoSUM(float f10, float f11) {
        return m5602constructorimpl(f10 * f11);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5613toStringimpl(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    /* JADX INFO: renamed from: unaryMinus-D9Ej5fM, reason: not valid java name */
    public static final float m5614unaryMinusD9Ej5fM(float f10) {
        return m5602constructorimpl(-f10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m5615compareTo0680j_4(((i) obj).m5616unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-0680j_4, reason: not valid java name */
    public int m5615compareTo0680j_4(float f10) {
        return m5601compareTo0680j_4(this.f34033a, f10);
    }

    public boolean equals(Object obj) {
        return m5606equalsimpl(this.f34033a, obj);
    }

    public final float getValue() {
        return this.f34033a;
    }

    public int hashCode() {
        return m5608hashCodeimpl(this.f34033a);
    }

    @NotNull
    public String toString() {
        return m5613toStringimpl(this.f34033a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m5616unboximpl() {
        return this.f34033a;
    }

    /* JADX INFO: renamed from: compareTo-0680j_4, reason: not valid java name */
    public static int m5601compareTo0680j_4(float f10, float f11) {
        return Float.compare(f10, f11);
    }

    /* JADX INFO: renamed from: div-u2uoSUM, reason: not valid java name */
    public static final float m5605divu2uoSUM(float f10, int i10) {
        return m5602constructorimpl(f10 / i10);
    }

    /* JADX INFO: renamed from: times-u2uoSUM, reason: not valid java name */
    public static final float m5612timesu2uoSUM(float f10, int i10) {
        return m5602constructorimpl(f10 * i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m5602constructorimpl(float f10) {
        return f10;
    }
}
