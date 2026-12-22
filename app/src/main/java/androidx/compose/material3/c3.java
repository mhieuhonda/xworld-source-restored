package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c3 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7355b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7356c = a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7357a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHour-JiIwxys, reason: not valid java name */
        public final int m1583getHourJiIwxys() {
            return c3.f7355b;
        }

        /* JADX INFO: renamed from: getMinute-JiIwxys, reason: not valid java name */
        public final int m1584getMinuteJiIwxys() {
            return c3.f7356c;
        }

        public a() {
        }
    }

    public /* synthetic */ c3(int i10) {
        this.f7357a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c3 m1577boximpl(int i10) {
        return new c3(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1578equalsimpl(int i10, Object obj) {
        return (obj instanceof c3) && i10 == ((c3) obj).m1582unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1579equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1580hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1581toStringimpl(int i10) {
        return "Selection(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m1578equalsimpl(this.f7357a, obj);
    }

    public final int getValue() {
        return this.f7357a;
    }

    public int hashCode() {
        return m1580hashCodeimpl(this.f7357a);
    }

    public String toString() {
        return m1581toStringimpl(this.f7357a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1582unboximpl() {
        return this.f7357a;
    }
}
