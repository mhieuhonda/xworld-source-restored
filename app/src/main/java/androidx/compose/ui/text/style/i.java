package androidx.compose.ui.text.style;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10711b = m3707constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10712c = m3707constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10713d = m3707constructorimpl(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10714e = m3707constructorimpl(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10715f = m3707constructorimpl(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10716g = m3707constructorimpl(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10717h = m3707constructorimpl(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10718a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-e0LSkKk, reason: not valid java name */
        public final int m3713getCentere0LSkKk() {
            return i.f10713d;
        }

        /* JADX INFO: renamed from: getEnd-e0LSkKk, reason: not valid java name */
        public final int m3714getEnde0LSkKk() {
            return i.f10716g;
        }

        /* JADX INFO: renamed from: getJustify-e0LSkKk, reason: not valid java name */
        public final int m3715getJustifye0LSkKk() {
            return i.f10714e;
        }

        /* JADX INFO: renamed from: getLeft-e0LSkKk, reason: not valid java name */
        public final int m3716getLefte0LSkKk() {
            return i.f10711b;
        }

        /* JADX INFO: renamed from: getRight-e0LSkKk, reason: not valid java name */
        public final int m3717getRighte0LSkKk() {
            return i.f10712c;
        }

        /* JADX INFO: renamed from: getStart-e0LSkKk, reason: not valid java name */
        public final int m3718getStarte0LSkKk() {
            return i.f10715f;
        }

        /* JADX INFO: renamed from: getUnspecified-e0LSkKk, reason: not valid java name */
        public final int m3719getUnspecifiede0LSkKk() {
            return i.f10717h;
        }

        @NotNull
        public final List<i> values() {
            return f0.listOf((Object[]) new i[]{i.m3706boximpl(m3716getLefte0LSkKk()), i.m3706boximpl(m3717getRighte0LSkKk()), i.m3706boximpl(m3713getCentere0LSkKk()), i.m3706boximpl(m3715getJustifye0LSkKk()), i.m3706boximpl(m3718getStarte0LSkKk()), i.m3706boximpl(m3714getEnde0LSkKk())});
        }

        public a() {
        }
    }

    public /* synthetic */ i(int i10) {
        this.f10718a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ i m3706boximpl(int i10) {
        return new i(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3707constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3708equalsimpl(int i10, Object obj) {
        return (obj instanceof i) && i10 == ((i) obj).m3712unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3709equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3710hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3711toStringimpl(int i10) {
        return m3709equalsimpl0(i10, f10711b) ? "Left" : m3709equalsimpl0(i10, f10712c) ? "Right" : m3709equalsimpl0(i10, f10713d) ? "Center" : m3709equalsimpl0(i10, f10714e) ? "Justify" : m3709equalsimpl0(i10, f10715f) ? "Start" : m3709equalsimpl0(i10, f10716g) ? "End" : m3709equalsimpl0(i10, f10717h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3708equalsimpl(this.f10718a, obj);
    }

    public int hashCode() {
        return m3710hashCodeimpl(this.f10718a);
    }

    @NotNull
    public String toString() {
        return m3711toStringimpl(this.f10718a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3712unboximpl() {
        return this.f10718a;
    }
}
