package androidx.compose.material3;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7751b = m1997constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7752c = m1997constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7753a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getInput-jFl-4v0, reason: not valid java name */
        public final int m2003getInputjFl4v0() {
            return w0.f7752c;
        }

        /* JADX INFO: renamed from: getPicker-jFl-4v0, reason: not valid java name */
        public final int m2004getPickerjFl4v0() {
            return w0.f7751b;
        }

        public a() {
        }
    }

    public /* synthetic */ w0(int i10) {
        this.f7753a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ w0 m1996boximpl(int i10) {
        return new w0(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1997constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1998equalsimpl(int i10, Object obj) {
        return (obj instanceof w0) && i10 == ((w0) obj).m2002unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1999equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2000hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2001toStringimpl(int i10) {
        return m1999equalsimpl0(i10, f7751b) ? "Picker" : m1999equalsimpl0(i10, f7752c) ? "Input" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m1998equalsimpl(this.f7753a, obj);
    }

    public int hashCode() {
        return m2000hashCodeimpl(this.f7753a);
    }

    @NotNull
    public String toString() {
        return m2001toStringimpl(this.f7753a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2002unboximpl() {
        return this.f7753a;
    }
}
