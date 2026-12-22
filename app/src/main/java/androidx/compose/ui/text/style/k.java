package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10723b = m3721constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10724c = m3721constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10725d = m3721constructorimpl(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10726e = m3721constructorimpl(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10727f = m3721constructorimpl(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10728g = m3721constructorimpl(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10729a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getContent-s_7X-co, reason: not valid java name */
        public final int m3727getContents_7Xco() {
            return k.f10725d;
        }

        /* JADX INFO: renamed from: getContentOrLtr-s_7X-co, reason: not valid java name */
        public final int m3728getContentOrLtrs_7Xco() {
            return k.f10726e;
        }

        /* JADX INFO: renamed from: getContentOrRtl-s_7X-co, reason: not valid java name */
        public final int m3729getContentOrRtls_7Xco() {
            return k.f10727f;
        }

        /* JADX INFO: renamed from: getLtr-s_7X-co, reason: not valid java name */
        public final int m3730getLtrs_7Xco() {
            return k.f10723b;
        }

        /* JADX INFO: renamed from: getRtl-s_7X-co, reason: not valid java name */
        public final int m3731getRtls_7Xco() {
            return k.f10724c;
        }

        /* JADX INFO: renamed from: getUnspecified-s_7X-co, reason: not valid java name */
        public final int m3732getUnspecifieds_7Xco() {
            return k.f10728g;
        }

        public a() {
        }
    }

    public /* synthetic */ k(int i10) {
        this.f10729a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ k m3720boximpl(int i10) {
        return new k(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3721constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3722equalsimpl(int i10, Object obj) {
        return (obj instanceof k) && i10 == ((k) obj).m3726unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3723equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3724hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3725toStringimpl(int i10) {
        return m3723equalsimpl0(i10, f10723b) ? "Ltr" : m3723equalsimpl0(i10, f10724c) ? "Rtl" : m3723equalsimpl0(i10, f10725d) ? "Content" : m3723equalsimpl0(i10, f10726e) ? "ContentOrLtr" : m3723equalsimpl0(i10, f10727f) ? "ContentOrRtl" : m3723equalsimpl0(i10, f10728g) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3722equalsimpl(this.f10729a, obj);
    }

    public int hashCode() {
        return m3724hashCodeimpl(this.f10729a);
    }

    @NotNull
    public String toString() {
        return m3725toStringimpl(this.f10729a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3726unboximpl() {
        return this.f10729a;
    }
}
