package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10478b = m3435constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10479c = m3435constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10480a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getItalic-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m3441getItalic_LCdwA$annotations() {
        }

        /* JADX INFO: renamed from: getNormal-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m3442getNormal_LCdwA$annotations() {
        }

        /* JADX INFO: renamed from: getItalic-_-LCdwA, reason: not valid java name */
        public final int m3443getItalic_LCdwA() {
            return x.f10479c;
        }

        /* JADX INFO: renamed from: getNormal-_-LCdwA, reason: not valid java name */
        public final int m3444getNormal_LCdwA() {
            return x.f10478b;
        }

        @NotNull
        public final List<x> values() {
            return kotlin.collections.f0.listOf((Object[]) new x[]{x.m3434boximpl(m3444getNormal_LCdwA()), x.m3434boximpl(m3443getItalic_LCdwA())});
        }

        public a() {
        }
    }

    public /* synthetic */ x(int i10) {
        this.f10480a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ x m3434boximpl(int i10) {
        return new x(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3435constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3436equalsimpl(int i10, Object obj) {
        return (obj instanceof x) && i10 == ((x) obj).m3440unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3437equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3438hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3439toStringimpl(int i10) {
        return m3437equalsimpl0(i10, f10478b) ? "Normal" : m3437equalsimpl0(i10, f10479c) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3436equalsimpl(this.f10480a, obj);
    }

    public final int getValue() {
        return this.f10480a;
    }

    public int hashCode() {
        return m3438hashCodeimpl(this.f10480a);
    }

    @NotNull
    public String toString() {
        return m3439toStringimpl(this.f10480a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3440unboximpl() {
        return this.f10480a;
    }
}
