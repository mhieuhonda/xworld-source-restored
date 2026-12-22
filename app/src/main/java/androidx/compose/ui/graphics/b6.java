package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b6 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8605b = m2355constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8606c = m2355constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8607d = m2355constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8608a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getMorph-Ypspkwk, reason: not valid java name */
        public final int m2361getMorphYpspkwk() {
            return b6.f8607d;
        }

        /* JADX INFO: renamed from: getRotate-Ypspkwk, reason: not valid java name */
        public final int m2362getRotateYpspkwk() {
            return b6.f8606c;
        }

        /* JADX INFO: renamed from: getTranslate-Ypspkwk, reason: not valid java name */
        public final int m2363getTranslateYpspkwk() {
            return b6.f8605b;
        }

        public a() {
        }
    }

    public /* synthetic */ b6(int i10) {
        this.f8608a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b6 m2354boximpl(int i10) {
        return new b6(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2355constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2356equalsimpl(int i10, Object obj) {
        return (obj instanceof b6) && i10 == ((b6) obj).m2360unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2357equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2358hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2359toStringimpl(int i10) {
        return m2357equalsimpl0(i10, f8605b) ? "Translate" : m2357equalsimpl0(i10, f8606c) ? "Rotate" : m2357equalsimpl0(i10, f8607d) ? "Morph" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2356equalsimpl(this.f8608a, obj);
    }

    public int hashCode() {
        return m2358hashCodeimpl(this.f8608a);
    }

    @NotNull
    public String toString() {
        return m2359toStringimpl(this.f8608a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2360unboximpl() {
        return this.f8608a;
    }
}
