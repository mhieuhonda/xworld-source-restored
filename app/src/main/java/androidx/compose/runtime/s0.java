package androidx.compose.runtime;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8173b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8174c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8175d = a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8176a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getGroup-ULZAiWs, reason: not valid java name */
        public final int m2173getGroupULZAiWs() {
            return s0.f8173b;
        }

        /* JADX INFO: renamed from: getNode-ULZAiWs, reason: not valid java name */
        public final int m2174getNodeULZAiWs() {
            return s0.f8174c;
        }

        /* JADX INFO: renamed from: getReusableNode-ULZAiWs, reason: not valid java name */
        public final int m2175getReusableNodeULZAiWs() {
            return s0.f8175d;
        }

        public a() {
        }
    }

    public /* synthetic */ s0(int i10) {
        this.f8176a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s0 m2165boximpl(int i10) {
        return new s0(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2166equalsimpl(int i10, Object obj) {
        return (obj instanceof s0) && i10 == ((s0) obj).m2172unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2167equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2168hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: isNode-impl, reason: not valid java name */
    public static final boolean m2169isNodeimpl(int i10) {
        return i10 != Companion.m2173getGroupULZAiWs();
    }

    /* JADX INFO: renamed from: isReusable-impl, reason: not valid java name */
    public static final boolean m2170isReusableimpl(int i10) {
        return i10 != Companion.m2174getNodeULZAiWs();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2171toStringimpl(int i10) {
        return "GroupKind(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m2166equalsimpl(this.f8176a, obj);
    }

    public final int getValue() {
        return this.f8176a;
    }

    public int hashCode() {
        return m2168hashCodeimpl(this.f8176a);
    }

    public String toString() {
        return m2171toStringimpl(this.f8176a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2172unboximpl() {
        return this.f8176a;
    }
}
