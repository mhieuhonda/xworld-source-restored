package androidx.compose.ui.text;

import androidx.compose.ui.graphics.c5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10617g;

    public k(@NotNull j jVar, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f10611a = jVar;
        this.f10612b = i10;
        this.f10613c = i11;
        this.f10614d = i12;
        this.f10615e = i13;
        this.f10616f = f10;
        this.f10617g = f11;
    }

    public static /* synthetic */ k copy$default(k kVar, j jVar, int i10, int i11, int i12, int i13, float f10, float f11, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            jVar = kVar.f10611a;
        }
        if ((i14 & 2) != 0) {
            i10 = kVar.f10612b;
        }
        if ((i14 & 4) != 0) {
            i11 = kVar.f10613c;
        }
        if ((i14 & 8) != 0) {
            i12 = kVar.f10614d;
        }
        if ((i14 & 16) != 0) {
            i13 = kVar.f10615e;
        }
        if ((i14 & 32) != 0) {
            f10 = kVar.f10616f;
        }
        if ((i14 & 64) != 0) {
            f11 = kVar.f10617g;
        }
        float f12 = f10;
        float f13 = f11;
        int i15 = i13;
        int i16 = i11;
        return kVar.copy(jVar, i10, i16, i12, i15, f12, f13);
    }

    @NotNull
    public final j component1() {
        return this.f10611a;
    }

    public final int component2() {
        return this.f10612b;
    }

    public final int component3() {
        return this.f10613c;
    }

    public final int component4() {
        return this.f10614d;
    }

    public final int component5() {
        return this.f10615e;
    }

    public final float component6() {
        return this.f10616f;
    }

    public final float component7() {
        return this.f10617g;
    }

    @NotNull
    public final k copy(@NotNull j jVar, int i10, int i11, int i12, int i13, float f10, float f11) {
        return new k(jVar, i10, i11, i12, i13, f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f10611a, kVar.f10611a) && this.f10612b == kVar.f10612b && this.f10613c == kVar.f10613c && this.f10614d == kVar.f10614d && this.f10615e == kVar.f10615e && Float.compare(this.f10616f, kVar.f10616f) == 0 && Float.compare(this.f10617g, kVar.f10617g) == 0;
    }

    public final float getBottom() {
        return this.f10617g;
    }

    public final int getEndIndex() {
        return this.f10613c;
    }

    public final int getEndLineIndex() {
        return this.f10615e;
    }

    public final int getLength() {
        return this.f10613c - this.f10612b;
    }

    @NotNull
    public final j getParagraph() {
        return this.f10611a;
    }

    public final int getStartIndex() {
        return this.f10612b;
    }

    public final int getStartLineIndex() {
        return this.f10614d;
    }

    public final float getTop() {
        return this.f10616f;
    }

    public int hashCode() {
        return (((((((((((this.f10611a.hashCode() * 31) + this.f10612b) * 31) + this.f10613c) * 31) + this.f10614d) * 31) + this.f10615e) * 31) + Float.floatToIntBits(this.f10616f)) * 31) + Float.floatToIntBits(this.f10617g);
    }

    public final void setBottom(float f10) {
        this.f10617g = f10;
    }

    public final void setEndLineIndex(int i10) {
        this.f10615e = i10;
    }

    public final void setStartLineIndex(int i10) {
        this.f10614d = i10;
    }

    public final void setTop(float f10) {
        this.f10616f = f10;
    }

    @NotNull
    public final z3.h toGlobal(@NotNull z3.h hVar) {
        return hVar.m6884translatek4lQ0M(z3.g.Offset(0.0f, this.f10616f));
    }

    /* JADX INFO: renamed from: toGlobal-GEjPoXI, reason: not valid java name */
    public final long m3545toGlobalGEjPoXI(long j10) {
        return e0.TextRange(toGlobalIndex(d0.m3328getStartimpl(j10)), toGlobalIndex(d0.m3323getEndimpl(j10)));
    }

    public final int toGlobalIndex(int i10) {
        return i10 + this.f10612b;
    }

    public final int toGlobalLineIndex(int i10) {
        return i10 + this.f10614d;
    }

    public final float toGlobalYPosition(float f10) {
        return f10 + this.f10616f;
    }

    /* JADX INFO: renamed from: toLocal-MK-Hz9U, reason: not valid java name */
    public final long m3546toLocalMKHz9U(long j10) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10) - this.f10616f);
    }

    public final int toLocalIndex(int i10) {
        return kotlin.ranges.f.coerceIn(i10, this.f10612b, this.f10613c) - this.f10612b;
    }

    public final int toLocalLineIndex(int i10) {
        return i10 - this.f10614d;
    }

    public final float toLocalYPosition(float f10) {
        return f10 - this.f10616f;
    }

    @NotNull
    public String toString() {
        return "ParagraphInfo(paragraph=" + this.f10611a + ", startIndex=" + this.f10612b + ", endIndex=" + this.f10613c + ", startLineIndex=" + this.f10614d + ", endLineIndex=" + this.f10615e + ", top=" + this.f10616f + ", bottom=" + this.f10617g + ')';
    }

    @NotNull
    public final c5 toGlobal(@NotNull c5 c5Var) {
        c5Var.mo2373translatek4lQ0M(z3.g.Offset(0.0f, this.f10616f));
        return c5Var;
    }

    public /* synthetic */ k(j jVar, int i10, int i11, int i12, int i13, float f10, float f11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, i10, i11, (i14 & 8) != 0 ? -1 : i12, (i14 & 16) != 0 ? -1 : i13, (i14 & 32) != 0 ? -1.0f : f10, (i14 & 64) != 0 ? -1.0f : f11);
    }
}
