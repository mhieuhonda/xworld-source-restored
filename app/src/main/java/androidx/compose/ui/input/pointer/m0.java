package androidx.compose.ui.input.pointer;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9200b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9201c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9202d = a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9203e = a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9204f = a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9205a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEraser-T8wyACA, reason: not valid java name */
        public final int m2874getEraserT8wyACA() {
            return m0.f9204f;
        }

        /* JADX INFO: renamed from: getMouse-T8wyACA, reason: not valid java name */
        public final int m2875getMouseT8wyACA() {
            return m0.f9202d;
        }

        /* JADX INFO: renamed from: getStylus-T8wyACA, reason: not valid java name */
        public final int m2876getStylusT8wyACA() {
            return m0.f9203e;
        }

        /* JADX INFO: renamed from: getTouch-T8wyACA, reason: not valid java name */
        public final int m2877getTouchT8wyACA() {
            return m0.f9201c;
        }

        /* JADX INFO: renamed from: getUnknown-T8wyACA, reason: not valid java name */
        public final int m2878getUnknownT8wyACA() {
            return m0.f9200b;
        }

        public a() {
        }
    }

    public /* synthetic */ m0(int i10) {
        this.f9205a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ m0 m2868boximpl(int i10) {
        return new m0(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2869equalsimpl(int i10, Object obj) {
        return (obj instanceof m0) && i10 == ((m0) obj).m2873unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2870equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2871hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2872toStringimpl(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    public boolean equals(Object obj) {
        return m2869equalsimpl(this.f9205a, obj);
    }

    public int hashCode() {
        return m2871hashCodeimpl(this.f9205a);
    }

    @NotNull
    public String toString() {
        return m2872toStringimpl(this.f9205a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2873unboximpl() {
        return this.f9205a;
    }
}
