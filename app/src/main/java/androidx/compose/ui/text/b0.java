package androidx.compose.ui.text;

import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f10340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MultiParagraph f10341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f10345f;

    public /* synthetic */ b0(a0 a0Var, MultiParagraph multiParagraph, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, multiParagraph, j10);
    }

    /* JADX INFO: renamed from: copy-O0kMr_c$default, reason: not valid java name */
    public static /* synthetic */ b0 m3310copyO0kMr_c$default(b0 b0Var, a0 a0Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a0Var = b0Var.f10340a;
        }
        if ((i10 & 2) != 0) {
            j10 = b0Var.f10342c;
        }
        return b0Var.m3311copyO0kMr_c(a0Var, j10);
    }

    public static /* synthetic */ int getLineEnd$default(b0 b0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return b0Var.getLineEnd(i10, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-O0kMr_c, reason: not valid java name */
    public final b0 m3311copyO0kMr_c(@NotNull a0 a0Var, long j10) {
        return new b0(a0Var, this.f10341b, j10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.areEqual(this.f10340a, b0Var.f10340a) && Intrinsics.areEqual(this.f10341b, b0Var.f10341b) && o4.u.m5760equalsimpl0(this.f10342c, b0Var.f10342c) && this.f10343d == b0Var.f10343d && this.f10344e == b0Var.f10344e && Intrinsics.areEqual(this.f10345f, b0Var.f10345f);
    }

    @NotNull
    public final ResolvedTextDirection getBidiRunDirection(int i10) {
        return this.f10341b.getBidiRunDirection(i10);
    }

    @NotNull
    public final z3.h getBoundingBox(int i10) {
        return this.f10341b.getBoundingBox(i10);
    }

    @NotNull
    public final z3.h getCursorRect(int i10) {
        return this.f10341b.getCursorRect(i10);
    }

    public final boolean getDidOverflowHeight() {
        return this.f10341b.getDidExceedMaxLines() || ((float) o4.u.m5761getHeightimpl(this.f10342c)) < this.f10341b.getHeight();
    }

    public final boolean getDidOverflowWidth() {
        return ((float) o4.u.m5762getWidthimpl(this.f10342c)) < this.f10341b.getWidth();
    }

    public final float getFirstBaseline() {
        return this.f10343d;
    }

    public final boolean getHasVisualOverflow() {
        return getDidOverflowWidth() || getDidOverflowHeight();
    }

    public final float getHorizontalPosition(int i10, boolean z10) {
        return this.f10341b.getHorizontalPosition(i10, z10);
    }

    public final float getLastBaseline() {
        return this.f10344e;
    }

    @NotNull
    public final a0 getLayoutInput() {
        return this.f10340a;
    }

    public final float getLineBottom(int i10) {
        return this.f10341b.getLineBottom(i10);
    }

    public final int getLineCount() {
        return this.f10341b.getLineCount();
    }

    public final int getLineEnd(int i10, boolean z10) {
        return this.f10341b.getLineEnd(i10, z10);
    }

    public final int getLineForOffset(int i10) {
        return this.f10341b.getLineForOffset(i10);
    }

    public final int getLineForVerticalPosition(float f10) {
        return this.f10341b.getLineForVerticalPosition(f10);
    }

    public final float getLineLeft(int i10) {
        return this.f10341b.getLineLeft(i10);
    }

    public final float getLineRight(int i10) {
        return this.f10341b.getLineRight(i10);
    }

    public final int getLineStart(int i10) {
        return this.f10341b.getLineStart(i10);
    }

    public final float getLineTop(int i10) {
        return this.f10341b.getLineTop(i10);
    }

    @NotNull
    public final MultiParagraph getMultiParagraph() {
        return this.f10341b;
    }

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public final int m3312getOffsetForPositionk4lQ0M(long j10) {
        return this.f10341b.m3275getOffsetForPositionk4lQ0M(j10);
    }

    @NotNull
    public final ResolvedTextDirection getParagraphDirection(int i10) {
        return this.f10341b.getParagraphDirection(i10);
    }

    @NotNull
    public final c5 getPathForRange(int i10, int i11) {
        return this.f10341b.getPathForRange(i10, i11);
    }

    @NotNull
    public final List<z3.h> getPlaceholderRects() {
        return this.f10345f;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m3313getSizeYbymL2g() {
        return this.f10342c;
    }

    /* JADX INFO: renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    public final long m3314getWordBoundaryjx7JFs(int i10) {
        return this.f10341b.m3276getWordBoundaryjx7JFs(i10);
    }

    public int hashCode() {
        return (((((((((this.f10340a.hashCode() * 31) + this.f10341b.hashCode()) * 31) + o4.u.m5763hashCodeimpl(this.f10342c)) * 31) + Float.floatToIntBits(this.f10343d)) * 31) + Float.floatToIntBits(this.f10344e)) * 31) + this.f10345f.hashCode();
    }

    public final boolean isLineEllipsized(int i10) {
        return this.f10341b.isLineEllipsized(i10);
    }

    @NotNull
    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f10340a + ", multiParagraph=" + this.f10341b + ", size=" + ((Object) o4.u.m5765toStringimpl(this.f10342c)) + ", firstBaseline=" + this.f10343d + ", lastBaseline=" + this.f10344e + ", placeholderRects=" + this.f10345f + ')';
    }

    public b0(a0 a0Var, MultiParagraph multiParagraph, long j10) {
        this.f10340a = a0Var;
        this.f10341b = multiParagraph;
        this.f10342c = j10;
        this.f10343d = multiParagraph.getFirstBaseline();
        this.f10344e = multiParagraph.getLastBaseline();
        this.f10345f = multiParagraph.getPlaceholderRects();
    }
}
