package androidx.compose.foundation.text.modifiers;

import a2.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final C0082a Companion = new C0082a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6182b = m907constructorimpl(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6183a;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.modifiers.a$a, reason: collision with other inner class name */
    public static final class C0082a {
        public /* synthetic */ C0082a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-L26CHvs, reason: not valid java name */
        public final long m916getUnspecifiedL26CHvs() {
            return a.f6182b;
        }

        public C0082a() {
        }
    }

    public /* synthetic */ a(long j10) {
        this.f6183a = j10;
    }

    public static long a(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m906boximpl(long j10) {
        return new a(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m908constructorimpl(@NotNull o4.e eVar) {
        return m907constructorimpl(eVar.getDensity(), eVar.getFontScale());
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m909equalsimpl(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).m915unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m910equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getDensity-impl, reason: not valid java name */
    public static final float m911getDensityimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getFontScale-impl, reason: not valid java name */
    public static final float m912getFontScaleimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m913hashCodeimpl(long j10) {
        return k.a(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m914toStringimpl(long j10) {
        return "InlineDensity(density=" + m911getDensityimpl(j10) + ", fontScale=" + m912getFontScaleimpl(j10) + ')';
    }

    public boolean equals(Object obj) {
        return m909equalsimpl(this.f6183a, obj);
    }

    public int hashCode() {
        return m913hashCodeimpl(this.f6183a);
    }

    @NotNull
    public String toString() {
        return m914toStringimpl(this.f6183a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m915unboximpl() {
        return this.f6183a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m907constructorimpl(float f10, float f11) {
        return a((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }
}
