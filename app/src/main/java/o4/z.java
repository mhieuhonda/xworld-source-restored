package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public final class z {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34058b = m5809constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f34059c = m5809constructorimpl(IjkMediaMeta.AV_CH_WIDE_RIGHT);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f34060d = m5809constructorimpl(IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34061a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEm-UIouoOA, reason: not valid java name */
        public final long m5815getEmUIouoOA() {
            return z.f34060d;
        }

        /* JADX INFO: renamed from: getSp-UIouoOA, reason: not valid java name */
        public final long m5816getSpUIouoOA() {
            return z.f34059c;
        }

        /* JADX INFO: renamed from: getUnspecified-UIouoOA, reason: not valid java name */
        public final long m5817getUnspecifiedUIouoOA() {
            return z.f34058b;
        }

        public a() {
        }
    }

    public /* synthetic */ z(long j10) {
        this.f34061a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ z m5808boximpl(long j10) {
        return new z(j10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5810equalsimpl(long j10, Object obj) {
        return (obj instanceof z) && j10 == ((z) obj).m5814unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5811equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5812hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5813toStringimpl(long j10) {
        return m5811equalsimpl0(j10, f34058b) ? "Unspecified" : m5811equalsimpl0(j10, f34059c) ? "Sp" : m5811equalsimpl0(j10, f34060d) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m5810equalsimpl(this.f34061a, obj);
    }

    public int hashCode() {
        return m5812hashCodeimpl(this.f34061a);
    }

    @NotNull
    public String toString() {
        return m5813toStringimpl(this.f34061a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5814unboximpl() {
        return this.f34061a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5809constructorimpl(long j10) {
        return j10;
    }
}
