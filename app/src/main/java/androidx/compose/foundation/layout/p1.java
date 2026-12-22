package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f5294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f5295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f5297m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5298a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAllowLeftInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m667getAllowLeftInLtrJoeWqyM$foundation_layout_release() {
            return p1.f5286b;
        }

        /* JADX INFO: renamed from: getAllowLeftInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m668getAllowLeftInRtlJoeWqyM$foundation_layout_release() {
            return p1.f5288d;
        }

        /* JADX INFO: renamed from: getAllowRightInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m669getAllowRightInLtrJoeWqyM$foundation_layout_release() {
            return p1.f5287c;
        }

        /* JADX INFO: renamed from: getAllowRightInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m670getAllowRightInRtlJoeWqyM$foundation_layout_release() {
            return p1.f5289e;
        }

        /* JADX INFO: renamed from: getBottom-JoeWqyM, reason: not valid java name */
        public final int m671getBottomJoeWqyM() {
            return p1.f5293i;
        }

        /* JADX INFO: renamed from: getEnd-JoeWqyM, reason: not valid java name */
        public final int m672getEndJoeWqyM() {
            return p1.f5291g;
        }

        /* JADX INFO: renamed from: getHorizontal-JoeWqyM, reason: not valid java name */
        public final int m673getHorizontalJoeWqyM() {
            return p1.f5296l;
        }

        /* JADX INFO: renamed from: getLeft-JoeWqyM, reason: not valid java name */
        public final int m674getLeftJoeWqyM() {
            return p1.f5294j;
        }

        /* JADX INFO: renamed from: getRight-JoeWqyM, reason: not valid java name */
        public final int m675getRightJoeWqyM() {
            return p1.f5295k;
        }

        /* JADX INFO: renamed from: getStart-JoeWqyM, reason: not valid java name */
        public final int m676getStartJoeWqyM() {
            return p1.f5290f;
        }

        /* JADX INFO: renamed from: getTop-JoeWqyM, reason: not valid java name */
        public final int m677getTopJoeWqyM() {
            return p1.f5292h;
        }

        /* JADX INFO: renamed from: getVertical-JoeWqyM, reason: not valid java name */
        public final int m678getVerticalJoeWqyM() {
            return p1.f5297m;
        }

        public a() {
        }
    }

    static {
        int iA = a(8);
        f5286b = iA;
        int iA2 = a(4);
        f5287c = iA2;
        int iA3 = a(2);
        f5288d = iA3;
        int iA4 = a(1);
        f5289e = iA4;
        f5290f = m664plusgK_yJZ4(iA, iA4);
        f5291g = m664plusgK_yJZ4(iA2, iA3);
        int iA5 = a(16);
        f5292h = iA5;
        int iA6 = a(32);
        f5293i = iA6;
        int iM664plusgK_yJZ4 = m664plusgK_yJZ4(iA, iA3);
        f5294j = iM664plusgK_yJZ4;
        int iM664plusgK_yJZ42 = m664plusgK_yJZ4(iA2, iA4);
        f5295k = iM664plusgK_yJZ42;
        f5296l = m664plusgK_yJZ4(iM664plusgK_yJZ4, iM664plusgK_yJZ42);
        f5297m = m664plusgK_yJZ4(iA5, iA6);
    }

    public /* synthetic */ p1(int i10) {
        this.f5298a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    public static final String b(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = f5290f;
        if ((i10 & i11) == i11) {
            c(sb2, "Start");
        }
        int i12 = f5294j;
        if ((i10 & i12) == i12) {
            c(sb2, "Left");
        }
        int i13 = f5292h;
        if ((i10 & i13) == i13) {
            c(sb2, "Top");
        }
        int i14 = f5291g;
        if ((i10 & i14) == i14) {
            c(sb2, "End");
        }
        int i15 = f5295k;
        if ((i10 & i15) == i15) {
            c(sb2, "Right");
        }
        int i16 = f5293i;
        if ((i10 & i16) == i16) {
            c(sb2, "Bottom");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ p1 m659boximpl(int i10) {
        return new p1(i10);
    }

    public static final void c(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m660equalsimpl(int i10, Object obj) {
        return (obj instanceof p1) && i10 == ((p1) obj).m666unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m661equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hasAny-bkgdKaI$foundation_layout_release, reason: not valid java name */
    public static final boolean m662hasAnybkgdKaI$foundation_layout_release(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m663hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: plus-gK_yJZ4, reason: not valid java name */
    public static final int m664plusgK_yJZ4(int i10, int i11) {
        return a(i10 | i11);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m665toStringimpl(int i10) {
        return "WindowInsetsSides(" + b(i10) + ')';
    }

    public boolean equals(Object obj) {
        return m660equalsimpl(this.f5298a, obj);
    }

    public int hashCode() {
        return m663hashCodeimpl(this.f5298a);
    }

    @NotNull
    public String toString() {
        return m665toStringimpl(this.f5298a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m666unboximpl() {
        return this.f5298a;
    }
}
