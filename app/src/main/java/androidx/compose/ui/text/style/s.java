package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10745b = m3752constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10746c = m3752constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10747d = m3752constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10748a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getClip-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m3758getClipgIe3tQ8$annotations() {
        }

        /* JADX INFO: renamed from: getEllipsis-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m3759getEllipsisgIe3tQ8$annotations() {
        }

        /* JADX INFO: renamed from: getVisible-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m3760getVisiblegIe3tQ8$annotations() {
        }

        /* JADX INFO: renamed from: getClip-gIe3tQ8, reason: not valid java name */
        public final int m3761getClipgIe3tQ8() {
            return s.f10745b;
        }

        /* JADX INFO: renamed from: getEllipsis-gIe3tQ8, reason: not valid java name */
        public final int m3762getEllipsisgIe3tQ8() {
            return s.f10746c;
        }

        /* JADX INFO: renamed from: getVisible-gIe3tQ8, reason: not valid java name */
        public final int m3763getVisiblegIe3tQ8() {
            return s.f10747d;
        }

        public a() {
        }
    }

    public /* synthetic */ s(int i10) {
        this.f10748a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s m3751boximpl(int i10) {
        return new s(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3752constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3753equalsimpl(int i10, Object obj) {
        return (obj instanceof s) && i10 == ((s) obj).m3757unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3754equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3755hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3756toStringimpl(int i10) {
        return m3754equalsimpl0(i10, f10745b) ? "Clip" : m3754equalsimpl0(i10, f10746c) ? "Ellipsis" : m3754equalsimpl0(i10, f10747d) ? "Visible" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3753equalsimpl(this.f10748a, obj);
    }

    public int hashCode() {
        return m3755hashCodeimpl(this.f10748a);
    }

    @NotNull
    public String toString() {
        return m3756toStringimpl(this.f10748a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3757unboximpl() {
        return this.f10748a;
    }
}
