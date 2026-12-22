package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f34047e = new s(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34051d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final s getZero() {
            return s.f34047e;
        }

        public a() {
        }

        public static /* synthetic */ void getZero$annotations() {
        }
    }

    public s(int i10, int i11, int i12, int i13) {
        this.f34048a = i10;
        this.f34049b = i11;
        this.f34050c = i12;
        this.f34051d = i13;
    }

    public static /* synthetic */ s copy$default(s sVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = sVar.f34048a;
        }
        if ((i14 & 2) != 0) {
            i11 = sVar.f34049b;
        }
        if ((i14 & 4) != 0) {
            i12 = sVar.f34050c;
        }
        if ((i14 & 8) != 0) {
            i13 = sVar.f34051d;
        }
        return sVar.copy(i10, i11, i12, i13);
    }

    public final int component1() {
        return this.f34048a;
    }

    public final int component2() {
        return this.f34049b;
    }

    public final int component3() {
        return this.f34050c;
    }

    public final int component4() {
        return this.f34051d;
    }

    /* JADX INFO: renamed from: contains--gyyYBs, reason: not valid java name */
    public final boolean m5739containsgyyYBs(long j10) {
        return q.m5720getXimpl(j10) >= this.f34048a && q.m5720getXimpl(j10) < this.f34050c && q.m5721getYimpl(j10) >= this.f34049b && q.m5721getYimpl(j10) < this.f34051d;
    }

    @NotNull
    public final s copy(int i10, int i11, int i12, int i13) {
        return new s(i10, i11, i12, i13);
    }

    @NotNull
    public final s deflate(int i10) {
        return inflate(-i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f34048a == sVar.f34048a && this.f34049b == sVar.f34049b && this.f34050c == sVar.f34050c && this.f34051d == sVar.f34051d;
    }

    public final int getBottom() {
        return this.f34051d;
    }

    /* JADX INFO: renamed from: getBottomCenter-nOcc-ac, reason: not valid java name */
    public final long m5740getBottomCenternOccac() {
        return r.IntOffset(this.f34048a + (getWidth() / 2), this.f34051d);
    }

    /* JADX INFO: renamed from: getBottomLeft-nOcc-ac, reason: not valid java name */
    public final long m5741getBottomLeftnOccac() {
        return r.IntOffset(this.f34048a, this.f34051d);
    }

    /* JADX INFO: renamed from: getBottomRight-nOcc-ac, reason: not valid java name */
    public final long m5742getBottomRightnOccac() {
        return r.IntOffset(this.f34050c, this.f34051d);
    }

    /* JADX INFO: renamed from: getCenter-nOcc-ac, reason: not valid java name */
    public final long m5743getCenternOccac() {
        return r.IntOffset(this.f34048a + (getWidth() / 2), this.f34049b + (getHeight() / 2));
    }

    /* JADX INFO: renamed from: getCenterLeft-nOcc-ac, reason: not valid java name */
    public final long m5744getCenterLeftnOccac() {
        return r.IntOffset(this.f34048a, this.f34049b + (getHeight() / 2));
    }

    /* JADX INFO: renamed from: getCenterRight-nOcc-ac, reason: not valid java name */
    public final long m5745getCenterRightnOccac() {
        return r.IntOffset(this.f34050c, this.f34049b + (getHeight() / 2));
    }

    public final int getHeight() {
        return this.f34051d - this.f34049b;
    }

    public final int getLeft() {
        return this.f34048a;
    }

    public final int getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getRight() {
        return this.f34050c;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m5746getSizeYbymL2g() {
        return v.IntSize(getWidth(), getHeight());
    }

    public final int getTop() {
        return this.f34049b;
    }

    /* JADX INFO: renamed from: getTopCenter-nOcc-ac, reason: not valid java name */
    public final long m5747getTopCenternOccac() {
        return r.IntOffset(this.f34048a + (getWidth() / 2), this.f34049b);
    }

    /* JADX INFO: renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m5748getTopLeftnOccac() {
        return r.IntOffset(this.f34048a, this.f34049b);
    }

    /* JADX INFO: renamed from: getTopRight-nOcc-ac, reason: not valid java name */
    public final long m5749getTopRightnOccac() {
        return r.IntOffset(this.f34050c, this.f34049b);
    }

    public final int getWidth() {
        return this.f34050c - this.f34048a;
    }

    public int hashCode() {
        return (((((this.f34048a * 31) + this.f34049b) * 31) + this.f34050c) * 31) + this.f34051d;
    }

    @NotNull
    public final s inflate(int i10) {
        return new s(this.f34048a - i10, this.f34049b - i10, this.f34050c + i10, this.f34051d + i10);
    }

    @NotNull
    public final s intersect(@NotNull s sVar) {
        return new s(Math.max(this.f34048a, sVar.f34048a), Math.max(this.f34049b, sVar.f34049b), Math.min(this.f34050c, sVar.f34050c), Math.min(this.f34051d, sVar.f34051d));
    }

    public final boolean isEmpty() {
        return this.f34048a >= this.f34050c || this.f34049b >= this.f34051d;
    }

    public final boolean overlaps(@NotNull s sVar) {
        return this.f34050c > sVar.f34048a && sVar.f34050c > this.f34048a && this.f34051d > sVar.f34049b && sVar.f34051d > this.f34049b;
    }

    @NotNull
    public String toString() {
        return "IntRect.fromLTRB(" + this.f34048a + ", " + this.f34049b + ", " + this.f34050c + ", " + this.f34051d + ')';
    }

    @NotNull
    public final s translate(int i10, int i11) {
        return new s(this.f34048a + i10, this.f34049b + i11, this.f34050c + i10, this.f34051d + i11);
    }

    @NotNull
    /* JADX INFO: renamed from: translate--gyyYBs, reason: not valid java name */
    public final s m5750translategyyYBs(long j10) {
        return new s(this.f34048a + q.m5720getXimpl(j10), this.f34049b + q.m5721getYimpl(j10), this.f34050c + q.m5720getXimpl(j10), this.f34051d + q.m5721getYimpl(j10));
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getLeft$annotations() {
    }

    public static /* synthetic */ void getRight$annotations() {
    }

    /* JADX INFO: renamed from: getSize-YbymL2g$annotations, reason: not valid java name */
    public static /* synthetic */ void m5738getSizeYbymL2g$annotations() {
    }

    public static /* synthetic */ void getTop$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    public static /* synthetic */ void isEmpty$annotations() {
    }
}
