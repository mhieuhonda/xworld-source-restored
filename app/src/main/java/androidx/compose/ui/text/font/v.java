package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10474b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10475c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10476d = a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10477a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAsync-PKNRLFQ, reason: not valid java name */
        public final int m3428getAsyncPKNRLFQ() {
            return v.f10476d;
        }

        /* JADX INFO: renamed from: getBlocking-PKNRLFQ, reason: not valid java name */
        public final int m3429getBlockingPKNRLFQ() {
            return v.f10474b;
        }

        /* JADX INFO: renamed from: getOptionalLocal-PKNRLFQ, reason: not valid java name */
        public final int m3430getOptionalLocalPKNRLFQ() {
            return v.f10475c;
        }

        public a() {
        }
    }

    public /* synthetic */ v(int i10) {
        this.f10477a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ v m3422boximpl(int i10) {
        return new v(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3423equalsimpl(int i10, Object obj) {
        return (obj instanceof v) && i10 == ((v) obj).m3427unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3424equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3425hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3426toStringimpl(int i10) {
        if (m3424equalsimpl0(i10, f10474b)) {
            return "Blocking";
        }
        if (m3424equalsimpl0(i10, f10475c)) {
            return "Optional";
        }
        if (m3424equalsimpl0(i10, f10476d)) {
            return "Async";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m3423equalsimpl(this.f10477a, obj);
    }

    public final int getValue() {
        return this.f10477a;
    }

    public int hashCode() {
        return m3425hashCodeimpl(this.f10477a);
    }

    @NotNull
    public String toString() {
        return m3426toStringimpl(this.f10477a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3427unboximpl() {
        return this.f10477a;
    }
}
