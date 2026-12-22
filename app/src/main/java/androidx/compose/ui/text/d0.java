package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10366b = e0.TextRange(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10367a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getZero-d9O1mEE, reason: not valid java name */
        public final long m3333getZerod9O1mEE() {
            return d0.f10366b;
        }

        public a() {
        }
    }

    public /* synthetic */ d0(long j10) {
        this.f10367a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d0 m3316boximpl(long j10) {
        return new d0(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3317constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: contains-5zc-tL8, reason: not valid java name */
    public static final boolean m3318contains5zctL8(long j10, long j11) {
        return m3326getMinimpl(j10) <= m3326getMinimpl(j11) && m3325getMaximpl(j11) <= m3325getMaximpl(j10);
    }

    /* JADX INFO: renamed from: contains-impl, reason: not valid java name */
    public static final boolean m3319containsimpl(long j10, int i10) {
        return i10 < m3325getMaximpl(j10) && m3326getMinimpl(j10) <= i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3320equalsimpl(long j10, Object obj) {
        return (obj instanceof d0) && j10 == ((d0) obj).m3332unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3321equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m3322getCollapsedimpl(long j10) {
        return m3328getStartimpl(j10) == m3323getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m3323getEndimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: getLength-impl, reason: not valid java name */
    public static final int m3324getLengthimpl(long j10) {
        return m3325getMaximpl(j10) - m3326getMinimpl(j10);
    }

    /* JADX INFO: renamed from: getMax-impl, reason: not valid java name */
    public static final int m3325getMaximpl(long j10) {
        return m3328getStartimpl(j10) > m3323getEndimpl(j10) ? m3328getStartimpl(j10) : m3323getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getMin-impl, reason: not valid java name */
    public static final int m3326getMinimpl(long j10) {
        return m3328getStartimpl(j10) > m3323getEndimpl(j10) ? m3323getEndimpl(j10) : m3328getStartimpl(j10);
    }

    /* JADX INFO: renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m3327getReversedimpl(long j10) {
        return m3328getStartimpl(j10) > m3323getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m3328getStartimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3329hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: intersects-5zc-tL8, reason: not valid java name */
    public static final boolean m3330intersects5zctL8(long j10, long j11) {
        return m3326getMinimpl(j10) < m3325getMaximpl(j11) && m3326getMinimpl(j11) < m3325getMaximpl(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3331toStringimpl(long j10) {
        return "TextRange(" + m3328getStartimpl(j10) + ", " + m3323getEndimpl(j10) + ')';
    }

    public boolean equals(Object obj) {
        return m3320equalsimpl(this.f10367a, obj);
    }

    public int hashCode() {
        return m3329hashCodeimpl(this.f10367a);
    }

    @NotNull
    public String toString() {
        return m3331toStringimpl(this.f10367a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3332unboximpl() {
        return this.f10367a;
    }
}
