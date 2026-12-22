package androidx.compose.runtime.snapshots;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8267a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getComposition-6f8NoZ8, reason: not valid java name */
        public final int m2192getComposition6f8NoZ8() {
            return f.m2183constructorimpl(1);
        }

        /* JADX INFO: renamed from: getSnapshotFlow-6f8NoZ8, reason: not valid java name */
        public final int m2193getSnapshotFlow6f8NoZ8() {
            return f.m2183constructorimpl(4);
        }

        /* JADX INFO: renamed from: getSnapshotStateObserver-6f8NoZ8, reason: not valid java name */
        public final int m2194getSnapshotStateObserver6f8NoZ8() {
            return f.m2183constructorimpl(2);
        }

        public a() {
        }
    }

    public /* synthetic */ f(int i10) {
        this.f8267a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f m2182boximpl(int i10) {
        return new f(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2183constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ int m2184constructorimpl$default(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return m2183constructorimpl(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2185equalsimpl(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).m2191unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2186equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2187hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: isReadIn-h_f27i8, reason: not valid java name */
    public static final boolean m2188isReadInh_f27i8(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2189toStringimpl(int i10) {
        return "ReaderKind(mask=" + i10 + ')';
    }

    /* JADX INFO: renamed from: withReadIn-3QSx2Dw, reason: not valid java name */
    public static final int m2190withReadIn3QSx2Dw(int i10, int i11) {
        return m2183constructorimpl(i10 | i11);
    }

    public boolean equals(Object obj) {
        return m2185equalsimpl(this.f8267a, obj);
    }

    public final int getMask() {
        return this.f8267a;
    }

    public int hashCode() {
        return m2187hashCodeimpl(this.f8267a);
    }

    public String toString() {
        return m2189toStringimpl(this.f8267a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2191unboximpl() {
        return this.f8267a;
    }
}
