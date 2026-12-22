package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10481b = m3446constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10482c = m3446constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10483d = m3446constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10484e = m3446constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10485a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAll-GVVA2EU, reason: not valid java name */
        public final int m3454getAllGVVA2EU() {
            return y.f10482c;
        }

        /* JADX INFO: renamed from: getNone-GVVA2EU, reason: not valid java name */
        public final int m3455getNoneGVVA2EU() {
            return y.f10481b;
        }

        /* JADX INFO: renamed from: getStyle-GVVA2EU, reason: not valid java name */
        public final int m3456getStyleGVVA2EU() {
            return y.f10484e;
        }

        /* JADX INFO: renamed from: getWeight-GVVA2EU, reason: not valid java name */
        public final int m3457getWeightGVVA2EU() {
            return y.f10483d;
        }

        public a() {
        }
    }

    public /* synthetic */ y(int i10) {
        this.f10485a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ y m3445boximpl(int i10) {
        return new y(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3446constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3447equalsimpl(int i10, Object obj) {
        return (obj instanceof y) && i10 == ((y) obj).m3453unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3448equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3449hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: isStyleOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3450isStyleOnimpl$ui_text_release(int i10) {
        return m3448equalsimpl0(i10, f10482c) || m3448equalsimpl0(i10, f10484e);
    }

    /* JADX INFO: renamed from: isWeightOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3451isWeightOnimpl$ui_text_release(int i10) {
        return m3448equalsimpl0(i10, f10482c) || m3448equalsimpl0(i10, f10483d);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3452toStringimpl(int i10) {
        return m3448equalsimpl0(i10, f10481b) ? "None" : m3448equalsimpl0(i10, f10482c) ? "All" : m3448equalsimpl0(i10, f10483d) ? "Weight" : m3448equalsimpl0(i10, f10484e) ? "Style" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3447equalsimpl(this.f10485a, obj);
    }

    public int hashCode() {
        return m3449hashCodeimpl(this.f10485a);
    }

    @NotNull
    public String toString() {
        return m3452toStringimpl(this.f10485a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3453unboximpl() {
        return this.f10485a;
    }
}
