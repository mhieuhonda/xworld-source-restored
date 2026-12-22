package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c6 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8612b = m2376constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8613c = m2376constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8614d = m2376constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8615a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getButt-KaPHkGw, reason: not valid java name */
        public final int m2382getButtKaPHkGw() {
            return c6.f8612b;
        }

        /* JADX INFO: renamed from: getRound-KaPHkGw, reason: not valid java name */
        public final int m2383getRoundKaPHkGw() {
            return c6.f8613c;
        }

        /* JADX INFO: renamed from: getSquare-KaPHkGw, reason: not valid java name */
        public final int m2384getSquareKaPHkGw() {
            return c6.f8614d;
        }

        public a() {
        }
    }

    public /* synthetic */ c6(int i10) {
        this.f8615a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c6 m2375boximpl(int i10) {
        return new c6(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2376constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2377equalsimpl(int i10, Object obj) {
        return (obj instanceof c6) && i10 == ((c6) obj).m2381unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2378equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2379hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2380toStringimpl(int i10) {
        return m2378equalsimpl0(i10, f8612b) ? "Butt" : m2378equalsimpl0(i10, f8613c) ? "Round" : m2378equalsimpl0(i10, f8614d) ? "Square" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2377equalsimpl(this.f8615a, obj);
    }

    public int hashCode() {
        return m2379hashCodeimpl(this.f8615a);
    }

    @NotNull
    public String toString() {
        return m2380toStringimpl(this.f8615a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2381unboximpl() {
        return this.f8615a;
    }
}
