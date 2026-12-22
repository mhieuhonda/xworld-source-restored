package androidx.compose.foundation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4779b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4780c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4781d = a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4782a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getBehind-B_4ceCc, reason: not valid java name */
        public final int m383getBehindB_4ceCc() {
            return d.f4779b;
        }

        /* JADX INFO: renamed from: getMediaOverlay-B_4ceCc, reason: not valid java name */
        public final int m384getMediaOverlayB_4ceCc() {
            return d.f4780c;
        }

        /* JADX INFO: renamed from: getOnTop-B_4ceCc, reason: not valid java name */
        public final int m385getOnTopB_4ceCc() {
            return d.f4781d;
        }

        public a() {
        }
    }

    public /* synthetic */ d(int i10) {
        this.f4782a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d m377boximpl(int i10) {
        return new d(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m378equalsimpl(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).m382unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m379equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m380hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m381toStringimpl(int i10) {
        return "AndroidExternalSurfaceZOrder(zOrder=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m378equalsimpl(this.f4782a, obj);
    }

    public final int getZOrder() {
        return this.f4782a;
    }

    public int hashCode() {
        return m380hashCodeimpl(this.f4782a);
    }

    public String toString() {
        return m381toStringimpl(this.f4782a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m382unboximpl() {
        return this.f4782a;
    }
}
