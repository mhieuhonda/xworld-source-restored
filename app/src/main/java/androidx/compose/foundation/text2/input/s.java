package androidx.compose.foundation.text2.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6649b = m1109constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6650c = m1109constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6651d = m1109constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6652a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHidden-pyid5Pk, reason: not valid java name */
        public final int m1115getHiddenpyid5Pk() {
            return s.f6651d;
        }

        /* JADX INFO: renamed from: getRevealLastTyped-pyid5Pk, reason: not valid java name */
        public final int m1116getRevealLastTypedpyid5Pk() {
            return s.f6650c;
        }

        /* JADX INFO: renamed from: getVisible-pyid5Pk, reason: not valid java name */
        public final int m1117getVisiblepyid5Pk() {
            return s.f6649b;
        }

        public a() {
        }
    }

    public /* synthetic */ s(int i10) {
        this.f6652a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s m1108boximpl(int i10) {
        return new s(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1109constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1110equalsimpl(int i10, Object obj) {
        return (obj instanceof s) && i10 == ((s) obj).m1114unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1111equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1112hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1113toStringimpl(int i10) {
        return "TextObfuscationMode(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m1110equalsimpl(this.f6652a, obj);
    }

    public final int getValue() {
        return this.f6652a;
    }

    public int hashCode() {
        return m1112hashCodeimpl(this.f6652a);
    }

    public String toString() {
        return m1113toStringimpl(this.f6652a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1114unboximpl() {
        return this.f6652a;
    }
}
