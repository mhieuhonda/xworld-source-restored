package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10666c;

    public /* synthetic */ s(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, i10);
    }

    /* JADX INFO: renamed from: copy-K8Q-__8$default, reason: not valid java name */
    public static /* synthetic */ s m3595copyK8Q__8$default(s sVar, long j10, long j11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = sVar.f10664a;
        }
        long j12 = j10;
        if ((i11 & 2) != 0) {
            j11 = sVar.f10665b;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            i10 = sVar.f10666c;
        }
        return sVar.m3596copyK8Q__8(j12, j13, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-K8Q-__8, reason: not valid java name */
    public final s m3596copyK8Q__8(long j10, long j11, int i10) {
        return new s(j10, j11, i10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return o4.x.m5780equalsimpl0(this.f10664a, sVar.f10664a) && o4.x.m5780equalsimpl0(this.f10665b, sVar.f10665b) && t.m3767equalsimpl0(this.f10666c, sVar.f10666c);
    }

    /* JADX INFO: renamed from: getHeight-XSAIIZE, reason: not valid java name */
    public final long m3597getHeightXSAIIZE() {
        return this.f10665b;
    }

    /* JADX INFO: renamed from: getPlaceholderVerticalAlign-J6kI3mc, reason: not valid java name */
    public final int m3598getPlaceholderVerticalAlignJ6kI3mc() {
        return this.f10666c;
    }

    /* JADX INFO: renamed from: getWidth-XSAIIZE, reason: not valid java name */
    public final long m3599getWidthXSAIIZE() {
        return this.f10664a;
    }

    public int hashCode() {
        return (((o4.x.m5784hashCodeimpl(this.f10664a) * 31) + o4.x.m5784hashCodeimpl(this.f10665b)) * 31) + t.m3768hashCodeimpl(this.f10666c);
    }

    @NotNull
    public String toString() {
        return "Placeholder(width=" + ((Object) o4.x.m5790toStringimpl(this.f10664a)) + ", height=" + ((Object) o4.x.m5790toStringimpl(this.f10665b)) + ", placeholderVerticalAlign=" + ((Object) t.m3769toStringimpl(this.f10666c)) + ')';
    }

    public s(long j10, long j11, int i10) {
        this.f10664a = j10;
        this.f10665b = j11;
        this.f10666c = i10;
        if (o4.y.m5801isUnspecifiedR2X_6o(j10)) {
            throw new IllegalArgumentException("width cannot be TextUnit.Unspecified");
        }
        if (o4.y.m5801isUnspecifiedR2X_6o(j11)) {
            throw new IllegalArgumentException("height cannot be TextUnit.Unspecified");
        }
    }
}
