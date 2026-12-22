package androidx.compose.ui.input.nestedscroll;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9121b = m2821constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9122c = m2821constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9123d = m2821constructorimpl(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9124e = m2821constructorimpl(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9125a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getRelocate-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m2827getRelocateWNlRxjI$annotations() {
        }

        /* JADX INFO: renamed from: getDrag-WNlRxjI, reason: not valid java name */
        public final int m2828getDragWNlRxjI() {
            return d.f9121b;
        }

        /* JADX INFO: renamed from: getFling-WNlRxjI, reason: not valid java name */
        public final int m2829getFlingWNlRxjI() {
            return d.f9122c;
        }

        /* JADX INFO: renamed from: getRelocate-WNlRxjI, reason: not valid java name */
        public final int m2830getRelocateWNlRxjI() {
            return d.f9123d;
        }

        /* JADX INFO: renamed from: getWheel-WNlRxjI, reason: not valid java name */
        public final int m2831getWheelWNlRxjI() {
            return d.f9124e;
        }

        public a() {
        }
    }

    public /* synthetic */ d(int i10) {
        this.f9125a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d m2820boximpl(int i10) {
        return new d(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2821constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2822equalsimpl(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).m2826unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2823equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2824hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2825toStringimpl(int i10) {
        return m2823equalsimpl0(i10, f9121b) ? "Drag" : m2823equalsimpl0(i10, f9122c) ? "Fling" : m2823equalsimpl0(i10, f9123d) ? "Relocate" : m2823equalsimpl0(i10, f9124e) ? "Wheel" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m2822equalsimpl(this.f9125a, obj);
    }

    public int hashCode() {
        return m2824hashCodeimpl(this.f9125a);
    }

    @NotNull
    public String toString() {
        return m2825toStringimpl(this.f9125a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2826unboximpl() {
        return this.f9125a;
    }
}
