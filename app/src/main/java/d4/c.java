package d4;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24021b = m4676constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24022c = m4676constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24023d = m4676constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24024a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getKeyDown-CS__XNY, reason: not valid java name */
        public final int m4682getKeyDownCS__XNY() {
            return c.f24023d;
        }

        /* JADX INFO: renamed from: getKeyUp-CS__XNY, reason: not valid java name */
        public final int m4683getKeyUpCS__XNY() {
            return c.f24022c;
        }

        /* JADX INFO: renamed from: getUnknown-CS__XNY, reason: not valid java name */
        public final int m4684getUnknownCS__XNY() {
            return c.f24021b;
        }

        public a() {
        }
    }

    public /* synthetic */ c(int i10) {
        this.f24024a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m4675boximpl(int i10) {
        return new c(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4677equalsimpl(int i10, Object obj) {
        return (obj instanceof c) && i10 == ((c) obj).m4681unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4678equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4680toStringimpl(int i10) {
        return m4678equalsimpl0(i10, f24022c) ? "KeyUp" : m4678equalsimpl0(i10, f24023d) ? "KeyDown" : m4678equalsimpl0(i10, f24021b) ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4677equalsimpl(this.f24024a, obj);
    }

    public int hashCode() {
        return m4679hashCodeimpl(this.f24024a);
    }

    @NotNull
    public String toString() {
        return m4680toStringimpl(this.f24024a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4681unboximpl() {
        return this.f24024a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4676constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4679hashCodeimpl(int i10) {
        return i10;
    }
}
