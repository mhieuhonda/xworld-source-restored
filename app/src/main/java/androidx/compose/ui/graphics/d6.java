package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d6 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8721b = m2428constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8722c = m2428constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8723d = m2428constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8724a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getBevel-LxFBmk8, reason: not valid java name */
        public final int m2434getBevelLxFBmk8() {
            return d6.f8723d;
        }

        /* JADX INFO: renamed from: getMiter-LxFBmk8, reason: not valid java name */
        public final int m2435getMiterLxFBmk8() {
            return d6.f8721b;
        }

        /* JADX INFO: renamed from: getRound-LxFBmk8, reason: not valid java name */
        public final int m2436getRoundLxFBmk8() {
            return d6.f8722c;
        }

        public a() {
        }
    }

    public /* synthetic */ d6(int i10) {
        this.f8724a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d6 m2427boximpl(int i10) {
        return new d6(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2428constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2429equalsimpl(int i10, Object obj) {
        return (obj instanceof d6) && i10 == ((d6) obj).m2433unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2430equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2431hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2432toStringimpl(int i10) {
        return m2430equalsimpl0(i10, f8721b) ? "Miter" : m2430equalsimpl0(i10, f8722c) ? "Round" : m2430equalsimpl0(i10, f8723d) ? "Bevel" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2429equalsimpl(this.f8724a, obj);
    }

    public int hashCode() {
        return m2431hashCodeimpl(this.f8724a);
    }

    @NotNull
    public String toString() {
        return m2432toStringimpl(this.f8724a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2433unboximpl() {
        return this.f8724a;
    }
}
