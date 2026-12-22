package androidx.compose.ui.node;

import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9622a;

    public /* synthetic */ l(long j10) {
        this.f9622a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ l m3129boximpl(long j10) {
        return new l(j10);
    }

    /* JADX INFO: renamed from: compareTo-S_HNhKs, reason: not valid java name */
    public static final int m3130compareToS_HNhKs(long j10, long j11) {
        boolean zM3136isInLayerimpl = m3136isInLayerimpl(j10);
        return zM3136isInLayerimpl != m3136isInLayerimpl(j11) ? zM3136isInLayerimpl ? -1 : 1 : (int) Math.signum(m3134getDistanceimpl(j10) - m3134getDistanceimpl(j11));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3131constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3132equalsimpl(long j10, Object obj) {
        return (obj instanceof l) && j10 == ((l) obj).m3138unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3133equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getDistance-impl, reason: not valid java name */
    public static final float m3134getDistanceimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3135hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isInLayer-impl, reason: not valid java name */
    public static final boolean m3136isInLayerimpl(long j10) {
        return ((int) (j10 & 4294967295L)) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3137toStringimpl(long j10) {
        return "DistanceAndInLayer(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m3132equalsimpl(this.f9622a, obj);
    }

    public final long getPackedValue() {
        return this.f9622a;
    }

    public int hashCode() {
        return m3135hashCodeimpl(this.f9622a);
    }

    public String toString() {
        return m3137toStringimpl(this.f9622a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3138unboximpl() {
        return this.f9622a;
    }
}
