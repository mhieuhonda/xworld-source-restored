package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i4 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8783b = m2563constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8784c = m2563constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8785d = m2563constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8786e = m2563constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8787a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHigh-f-v9h1I, reason: not valid java name */
        public final int m2569getHighfv9h1I() {
            return i4.f8786e;
        }

        /* JADX INFO: renamed from: getLow-f-v9h1I, reason: not valid java name */
        public final int m2570getLowfv9h1I() {
            return i4.f8784c;
        }

        /* JADX INFO: renamed from: getMedium-f-v9h1I, reason: not valid java name */
        public final int m2571getMediumfv9h1I() {
            return i4.f8785d;
        }

        /* JADX INFO: renamed from: getNone-f-v9h1I, reason: not valid java name */
        public final int m2572getNonefv9h1I() {
            return i4.f8783b;
        }

        public a() {
        }
    }

    public /* synthetic */ i4(int i10) {
        this.f8787a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ i4 m2562boximpl(int i10) {
        return new i4(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2563constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2564equalsimpl(int i10, Object obj) {
        return (obj instanceof i4) && i10 == ((i4) obj).m2568unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2565equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2566hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2567toStringimpl(int i10) {
        return m2565equalsimpl0(i10, f8783b) ? "None" : m2565equalsimpl0(i10, f8784c) ? "Low" : m2565equalsimpl0(i10, f8785d) ? "Medium" : m2565equalsimpl0(i10, f8786e) ? "High" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2564equalsimpl(this.f8787a, obj);
    }

    public final int getValue() {
        return this.f8787a;
    }

    public int hashCode() {
        return m2566hashCodeimpl(this.f8787a);
    }

    @NotNull
    public String toString() {
        return m2567toStringimpl(this.f8787a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2568unboximpl() {
        return this.f8787a;
    }
}
