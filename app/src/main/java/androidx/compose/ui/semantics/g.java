package androidx.compose.ui.semantics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10166b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10167c = a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10168a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAssertive-0phEisY, reason: not valid java name */
        public final int m3243getAssertive0phEisY() {
            return g.f10167c;
        }

        /* JADX INFO: renamed from: getPolite-0phEisY, reason: not valid java name */
        public final int m3244getPolite0phEisY() {
            return g.f10166b;
        }

        public a() {
        }
    }

    public /* synthetic */ g(int i10) {
        this.f10168a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ g m3237boximpl(int i10) {
        return new g(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3238equalsimpl(int i10, Object obj) {
        return (obj instanceof g) && i10 == ((g) obj).m3242unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3239equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3240hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3241toStringimpl(int i10) {
        return m3239equalsimpl0(i10, f10166b) ? "Polite" : m3239equalsimpl0(i10, f10167c) ? "Assertive" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m3238equalsimpl(this.f10168a, obj);
    }

    public int hashCode() {
        return m3240hashCodeimpl(this.f10168a);
    }

    @NotNull
    public String toString() {
        return m3241toStringimpl(this.f10168a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3242unboximpl() {
        return this.f10168a;
    }
}
