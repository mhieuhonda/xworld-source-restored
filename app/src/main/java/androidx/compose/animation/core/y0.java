package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4537b = a(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4538c = a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4539a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDelay-Eo1U57Q, reason: not valid java name */
        public final int m283getDelayEo1U57Q() {
            return y0.f4537b;
        }

        /* JADX INFO: renamed from: getFastForward-Eo1U57Q, reason: not valid java name */
        public final int m284getFastForwardEo1U57Q() {
            return y0.f4538c;
        }

        public a() {
        }
    }

    public /* synthetic */ y0(int i10) {
        this.f4539a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ y0 m277boximpl(int i10) {
        return new y0(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m278equalsimpl(int i10, Object obj) {
        return (obj instanceof y0) && i10 == ((y0) obj).m282unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m279equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m280hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m281toStringimpl(int i10) {
        return "StartOffsetType(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m278equalsimpl(this.f4539a, obj);
    }

    public int hashCode() {
        return m280hashCodeimpl(this.f4539a);
    }

    public String toString() {
        return m281toStringimpl(this.f4539a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m282unboximpl() {
        return this.f4539a;
    }
}
