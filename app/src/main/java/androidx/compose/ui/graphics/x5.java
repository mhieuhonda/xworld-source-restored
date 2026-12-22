package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x5 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x5 f9098d = new x5(0, 0, 0.0f, 7, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9101c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        @NotNull
        public final x5 getNone() {
            return x5.f9098d;
        }

        public a() {
        }
    }

    public /* synthetic */ x5(long j10, long j11, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10);
    }

    /* JADX INFO: renamed from: copy-qcb84PM$default, reason: not valid java name */
    public static /* synthetic */ x5 m2806copyqcb84PM$default(x5 x5Var, long j10, long j11, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = x5Var.f9099a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = x5Var.f9100b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            f10 = x5Var.f9101c;
        }
        return x5Var.m2809copyqcb84PM(j12, j13, f10);
    }

    public static /* synthetic */ void getBlurRadius$annotations() {
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m2807getColor0d7_KjU$annotations() {
    }

    /* JADX INFO: renamed from: getOffset-F1C5BW0$annotations, reason: not valid java name */
    public static /* synthetic */ void m2808getOffsetF1C5BW0$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: copy-qcb84PM, reason: not valid java name */
    public final x5 m2809copyqcb84PM(long j10, long j11, float f10) {
        return new x5(j10, j11, f10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5)) {
            return false;
        }
        x5 x5Var = (x5) obj;
        return b2.m2314equalsimpl0(this.f9099a, x5Var.f9099a) && z3.f.m6844equalsimpl0(this.f9100b, x5Var.f9100b) && this.f9101c == x5Var.f9101c;
    }

    public final float getBlurRadius() {
        return this.f9101c;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m2810getColor0d7_KjU() {
        return this.f9099a;
    }

    /* JADX INFO: renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m2811getOffsetF1C5BW0() {
        return this.f9100b;
    }

    public int hashCode() {
        return (((b2.m2320hashCodeimpl(this.f9099a) * 31) + z3.f.m6849hashCodeimpl(this.f9100b)) * 31) + Float.floatToIntBits(this.f9101c);
    }

    @NotNull
    public String toString() {
        return "Shadow(color=" + ((Object) b2.m2321toStringimpl(this.f9099a)) + ", offset=" + ((Object) z3.f.m6855toStringimpl(this.f9100b)) + ", blurRadius=" + this.f9101c + ')';
    }

    public x5(long j10, long j11, float f10) {
        this.f9099a = j10;
        this.f9100b = j11;
        this.f9101c = f10;
    }

    public /* synthetic */ x5(long j10, long j11, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? d2.Color(4278190080L) : j10, (i10 & 2) != 0 ? z3.f.Companion.m6863getZeroF1C5BW0() : j11, (i10 & 4) != 0 ? 0.0f : f10, null);
    }
}
