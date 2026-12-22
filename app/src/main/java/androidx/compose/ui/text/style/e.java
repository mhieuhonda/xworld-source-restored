package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10674b = a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10675c = a(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10676d = a(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10677a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAuto-vmbZdU8, reason: not valid java name */
        public final int m3625getAutovmbZdU8() {
            return e.f10675c;
        }

        /* JADX INFO: renamed from: getNone-vmbZdU8, reason: not valid java name */
        public final int m3626getNonevmbZdU8() {
            return e.f10674b;
        }

        /* JADX INFO: renamed from: getUnspecified-vmbZdU8, reason: not valid java name */
        public final int m3627getUnspecifiedvmbZdU8() {
            return e.f10676d;
        }

        public a() {
        }
    }

    public /* synthetic */ e(int i10) {
        this.f10677a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e m3619boximpl(int i10) {
        return new e(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3620equalsimpl(int i10, Object obj) {
        return (obj instanceof e) && i10 == ((e) obj).m3624unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3621equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3622hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3623toStringimpl(int i10) {
        return m3621equalsimpl0(i10, f10674b) ? "Hyphens.None" : m3621equalsimpl0(i10, f10675c) ? "Hyphens.Auto" : m3621equalsimpl0(i10, f10676d) ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3620equalsimpl(this.f10677a, obj);
    }

    public int hashCode() {
        return m3622hashCodeimpl(this.f10677a);
    }

    @NotNull
    public String toString() {
        return m3623toStringimpl(this.f10677a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3624unboximpl() {
        return this.f10677a;
    }
}
