package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f6 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8734b = m2474constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8735c = m2474constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8736d = m2474constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8737e = m2474constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8738a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getClamp-3opZhB0, reason: not valid java name */
        public final int m2480getClamp3opZhB0() {
            return f6.f8734b;
        }

        /* JADX INFO: renamed from: getDecal-3opZhB0, reason: not valid java name */
        public final int m2481getDecal3opZhB0() {
            return f6.f8737e;
        }

        /* JADX INFO: renamed from: getMirror-3opZhB0, reason: not valid java name */
        public final int m2482getMirror3opZhB0() {
            return f6.f8736d;
        }

        /* JADX INFO: renamed from: getRepeated-3opZhB0, reason: not valid java name */
        public final int m2483getRepeated3opZhB0() {
            return f6.f8735c;
        }

        public a() {
        }
    }

    public /* synthetic */ f6(int i10) {
        this.f8738a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f6 m2473boximpl(int i10) {
        return new f6(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2474constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2475equalsimpl(int i10, Object obj) {
        return (obj instanceof f6) && i10 == ((f6) obj).m2479unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2476equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2477hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2478toStringimpl(int i10) {
        return m2476equalsimpl0(i10, f8734b) ? "Clamp" : m2476equalsimpl0(i10, f8735c) ? "Repeated" : m2476equalsimpl0(i10, f8736d) ? "Mirror" : m2476equalsimpl0(i10, f8737e) ? "Decal" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2475equalsimpl(this.f8738a, obj);
    }

    public int hashCode() {
        return m2477hashCodeimpl(this.f8738a);
    }

    @NotNull
    public String toString() {
        return m2478toStringimpl(this.f8738a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2479unboximpl() {
        return this.f8738a;
    }
}
