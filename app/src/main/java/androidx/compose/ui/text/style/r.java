package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f10737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f10738d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10740b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final r getAnimated() {
            return r.f10738d;
        }

        @NotNull
        public final r getStatic() {
            return r.f10737c;
        }

        public a() {
        }
    }

    public static final class b {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10741b = a(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10742c = a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f10743d = a(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10744a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getFontHinting-4e0Vf04, reason: not valid java name */
            public final int m3748getFontHinting4e0Vf04() {
                return b.f10742c;
            }

            /* JADX INFO: renamed from: getLinear-4e0Vf04, reason: not valid java name */
            public final int m3749getLinear4e0Vf04() {
                return b.f10741b;
            }

            /* JADX INFO: renamed from: getNone-4e0Vf04, reason: not valid java name */
            public final int m3750getNone4e0Vf04() {
                return b.f10743d;
            }

            public a() {
            }
        }

        public /* synthetic */ b(int i10) {
            this.f10744a = i10;
        }

        public static int a(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ b m3742boximpl(int i10) {
            return new b(i10);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3743equalsimpl(int i10, Object obj) {
            return (obj instanceof b) && i10 == ((b) obj).m3747unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3744equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3745hashCodeimpl(int i10) {
            return i10;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3746toStringimpl(int i10) {
            return m3744equalsimpl0(i10, f10741b) ? "Linearity.Linear" : m3744equalsimpl0(i10, f10742c) ? "Linearity.FontHinting" : m3744equalsimpl0(i10, f10743d) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m3743equalsimpl(this.f10744a, obj);
        }

        public int hashCode() {
            return m3745hashCodeimpl(this.f10744a);
        }

        @NotNull
        public String toString() {
            return m3746toStringimpl(this.f10744a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3747unboximpl() {
            return this.f10744a;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new a(defaultConstructorMarker);
        b.a aVar = b.Companion;
        f10737c = new r(aVar.m3748getFontHinting4e0Vf04(), false, defaultConstructorMarker);
        f10738d = new r(aVar.m3749getLinear4e0Vf04(), true, defaultConstructorMarker);
    }

    public /* synthetic */ r(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text_release$default, reason: not valid java name */
    public static /* synthetic */ r m3739copyJdDtMQo$ui_text_release$default(r rVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = rVar.f10739a;
        }
        if ((i11 & 2) != 0) {
            z10 = rVar.f10740b;
        }
        return rVar.m3740copyJdDtMQo$ui_text_release(i10, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text_release, reason: not valid java name */
    public final r m3740copyJdDtMQo$ui_text_release(int i10, boolean z10) {
        return new r(i10, z10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return b.m3744equalsimpl0(this.f10739a, rVar.f10739a) && this.f10740b == rVar.f10740b;
    }

    /* JADX INFO: renamed from: getLinearity-4e0Vf04$ui_text_release, reason: not valid java name */
    public final int m3741getLinearity4e0Vf04$ui_text_release() {
        return this.f10739a;
    }

    public final boolean getSubpixelTextPositioning$ui_text_release() {
        return this.f10740b;
    }

    public int hashCode() {
        return (b.m3745hashCodeimpl(this.f10739a) * 31) + androidx.compose.animation.f.a(this.f10740b);
    }

    @NotNull
    public String toString() {
        return Intrinsics.areEqual(this, f10737c) ? "TextMotion.Static" : Intrinsics.areEqual(this, f10738d) ? "TextMotion.Animated" : "Invalid";
    }

    public r(int i10, boolean z10) {
        this.f10739a = i10;
        this.f10740b = z10;
    }
}
