package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.ui.graphics.j5;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f8739a = h0.f8746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f8740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f8741c;

    public static /* synthetic */ void getInternalCanvas$annotations() {
    }

    public final void a(List list, z4 z4Var, int i10) {
        if (list.size() >= 2) {
            Paint paintAsFrameworkPaint = z4Var.asFrameworkPaint();
            int i11 = 0;
            while (i11 < list.size() - 1) {
                long jM6857unboximpl = ((z3.f) list.get(i11)).m6857unboximpl();
                long jM6857unboximpl2 = ((z3.f) list.get(i11 + 1)).m6857unboximpl();
                this.f8739a.drawLine(z3.f.m6847getXimpl(jM6857unboximpl), z3.f.m6848getYimpl(jM6857unboximpl), z3.f.m6847getXimpl(jM6857unboximpl2), z3.f.m6848getYimpl(jM6857unboximpl2), paintAsFrameworkPaint);
                i11 += i10;
            }
        }
    }

    public final void b(List list, z4 z4Var) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            long jM6857unboximpl = ((z3.f) list.get(i10)).m6857unboximpl();
            this.f8739a.drawPoint(z3.f.m6847getXimpl(jM6857unboximpl), z3.f.m6848getYimpl(jM6857unboximpl), z4Var.asFrameworkPaint());
        }
    }

    public final void c(float[] fArr, z4 z4Var, int i10) {
        if (fArr.length < 4 || fArr.length % 2 != 0) {
            return;
        }
        Paint paintAsFrameworkPaint = z4Var.asFrameworkPaint();
        int i11 = 0;
        while (i11 < fArr.length - 3) {
            this.f8739a.drawLine(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], paintAsFrameworkPaint);
            i11 += i10 * 2;
        }
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    public void mo50clipPathmtrdDE(@NotNull c5 c5Var, int i10) {
        Canvas canvas = this.f8739a;
        if (!(c5Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((v0) c5Var).getInternalPath(), m2484toRegionOp7u2Bmg(i10));
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: clipRect-N_I0leg */
    public void mo51clipRectN_I0leg(float f10, float f11, float f12, float f13, int i10) {
        this.f8739a.clipRect(f10, f11, f12, f13, m2484toRegionOp7u2Bmg(i10));
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: clipRect-mtrdD-E */
    public /* bridge */ /* synthetic */ void mo52clipRectmtrdDE(@NotNull z3.h hVar, int i10) {
        s1.a(this, hVar, i10);
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: concat-58bKbWc */
    public void mo53concat58bKbWc(@NotNull float[] fArr) {
        if (v4.m2758isIdentity58bKbWc(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        s0.m2708setFromEL8BTi8(matrix, fArr);
        this.f8739a.concat(matrix);
    }

    public final void d(float[] fArr, z4 z4Var, int i10) {
        if (fArr.length % 2 == 0) {
            Paint paintAsFrameworkPaint = z4Var.asFrameworkPaint();
            int i11 = 0;
            while (i11 < fArr.length - 1) {
                this.f8739a.drawPoint(fArr[i11], fArr[i11 + 1], paintAsFrameworkPaint);
                i11 += i10;
            }
        }
    }

    @Override // androidx.compose.ui.graphics.t1
    public void disableZ() {
        w1.INSTANCE.enableZ(this.f8739a, false);
    }

    @Override // androidx.compose.ui.graphics.t1
    public /* bridge */ /* synthetic */ void drawArc(@NotNull z3.h hVar, float f10, float f11, boolean z10, @NotNull z4 z4Var) {
        s1.b(this, hVar, f10, f11, z10, z4Var);
    }

    @Override // androidx.compose.ui.graphics.t1
    public /* bridge */ /* synthetic */ void drawArcRad(@NotNull z3.h hVar, float f10, float f11, boolean z10, @NotNull z4 z4Var) {
        s1.c(this, hVar, f10, f11, z10, z4Var);
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    public void mo54drawCircle9KIMszo(long j10, float f10, @NotNull z4 z4Var) {
        this.f8739a.drawCircle(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), f10, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    public void mo55drawImaged4ec7I(@NotNull p4 p4Var, long j10, @NotNull z4 z4Var) {
        this.f8739a.drawBitmap(r0.asAndroidBitmap(p4Var), z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    public void mo56drawImageRectHPBpro0(@NotNull p4 p4Var, long j10, long j11, long j12, long j13, @NotNull z4 z4Var) {
        if (this.f8740b == null) {
            this.f8740b = new Rect();
            this.f8741c = new Rect();
        }
        Canvas canvas = this.f8739a;
        Bitmap bitmapAsAndroidBitmap = r0.asAndroidBitmap(p4Var);
        Rect rect = this.f8740b;
        Intrinsics.checkNotNull(rect);
        rect.left = o4.q.m5720getXimpl(j10);
        rect.top = o4.q.m5721getYimpl(j10);
        rect.right = o4.q.m5720getXimpl(j10) + o4.u.m5762getWidthimpl(j11);
        rect.bottom = o4.q.m5721getYimpl(j10) + o4.u.m5761getHeightimpl(j11);
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.f8741c;
        Intrinsics.checkNotNull(rect2);
        rect2.left = o4.q.m5720getXimpl(j12);
        rect2.top = o4.q.m5721getYimpl(j12);
        rect2.right = o4.q.m5720getXimpl(j12) + o4.u.m5762getWidthimpl(j13);
        rect2.bottom = o4.q.m5721getYimpl(j12) + o4.u.m5761getHeightimpl(j13);
        canvas.drawBitmap(bitmapAsAndroidBitmap, rect, rect2, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    public void mo57drawLineWko1d7g(long j10, long j11, @NotNull z4 z4Var) {
        this.f8739a.drawLine(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11), z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    public /* bridge */ /* synthetic */ void drawOval(@NotNull z3.h hVar, @NotNull z4 z4Var) {
        s1.d(this, hVar, z4Var);
    }

    @Override // androidx.compose.ui.graphics.t1
    public void drawPath(@NotNull c5 c5Var, @NotNull z4 z4Var) {
        Canvas canvas = this.f8739a;
        if (!(c5Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((v0) c5Var).getInternalPath(), z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawPoints-O7TthRY */
    public void mo58drawPointsO7TthRY(int i10, @NotNull List<z3.f> list, @NotNull z4 z4Var) {
        j5.a aVar = j5.Companion;
        if (j5.m2622equalsimpl0(i10, aVar.m2626getLinesr_lszbg())) {
            a(list, z4Var, 2);
        } else if (j5.m2622equalsimpl0(i10, aVar.m2628getPolygonr_lszbg())) {
            a(list, z4Var, 1);
        } else if (j5.m2622equalsimpl0(i10, aVar.m2627getPointsr_lszbg())) {
            b(list, z4Var);
        }
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawRawPoints-O7TthRY */
    public void mo59drawRawPointsO7TthRY(int i10, @NotNull float[] fArr, @NotNull z4 z4Var) {
        if (fArr.length % 2 != 0) {
            throw new IllegalArgumentException("points must have an even number of values");
        }
        j5.a aVar = j5.Companion;
        if (j5.m2622equalsimpl0(i10, aVar.m2626getLinesr_lszbg())) {
            c(fArr, z4Var, 2);
        } else if (j5.m2622equalsimpl0(i10, aVar.m2628getPolygonr_lszbg())) {
            c(fArr, z4Var, 1);
        } else if (j5.m2622equalsimpl0(i10, aVar.m2627getPointsr_lszbg())) {
            d(fArr, z4Var, 2);
        }
    }

    @Override // androidx.compose.ui.graphics.t1
    public /* bridge */ /* synthetic */ void drawRect(@NotNull z3.h hVar, @NotNull z4 z4Var) {
        s1.e(this, hVar, z4Var);
    }

    @Override // androidx.compose.ui.graphics.t1
    public void drawRoundRect(float f10, float f11, float f12, float f13, float f14, float f15, @NotNull z4 z4Var) {
        this.f8739a.drawRoundRect(f10, f11, f12, f13, f14, f15, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    /* JADX INFO: renamed from: drawVertices-TPEHhCM */
    public void mo60drawVerticesTPEHhCM(@NotNull Vertices vertices, int i10, @NotNull z4 z4Var) {
        this.f8739a.drawVertices(e1.m2437toAndroidVertexModeJOOmi9M(vertices.m2278getVertexModec2xauaI()), vertices.getPositions().length, vertices.getPositions(), 0, vertices.getTextureCoordinates(), 0, vertices.getColors(), 0, vertices.getIndices(), 0, vertices.getIndices().length, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    public void enableZ() {
        w1.INSTANCE.enableZ(this.f8739a, true);
    }

    @NotNull
    public final Canvas getInternalCanvas() {
        return this.f8739a;
    }

    @Override // androidx.compose.ui.graphics.t1
    public void restore() {
        this.f8739a.restore();
    }

    @Override // androidx.compose.ui.graphics.t1
    public void rotate(float f10) {
        this.f8739a.rotate(f10);
    }

    @Override // androidx.compose.ui.graphics.t1
    public void save() {
        this.f8739a.save();
    }

    @Override // androidx.compose.ui.graphics.t1
    public void saveLayer(@NotNull z3.h hVar, @NotNull z4 z4Var) {
        this.f8739a.saveLayer(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), z4Var.asFrameworkPaint(), 31);
    }

    @Override // androidx.compose.ui.graphics.t1
    public void scale(float f10, float f11) {
        this.f8739a.scale(f10, f11);
    }

    public final void setInternalCanvas(@NotNull Canvas canvas) {
        this.f8739a = canvas;
    }

    @Override // androidx.compose.ui.graphics.t1
    public void skew(float f10, float f11) {
        this.f8739a.skew(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.t1
    public /* bridge */ /* synthetic */ void skewRad(float f10, float f11) {
        s1.f(this, f10, f11);
    }

    @NotNull
    /* JADX INFO: renamed from: toRegionOp--7u2Bmg, reason: not valid java name */
    public final Region.Op m2484toRegionOp7u2Bmg(int i10) {
        return a2.m2282equalsimpl0(i10, a2.Companion.m2286getDifferencertfAjoo()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // androidx.compose.ui.graphics.t1
    public void translate(float f10, float f11) {
        this.f8739a.translate(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.t1
    public void drawArc(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @NotNull z4 z4Var) {
        this.f8739a.drawArc(f10, f11, f12, f13, f14, f15, z10, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    public void drawOval(float f10, float f11, float f12, float f13, @NotNull z4 z4Var) {
        this.f8739a.drawOval(f10, f11, f12, f13, z4Var.asFrameworkPaint());
    }

    @Override // androidx.compose.ui.graphics.t1
    public void drawRect(float f10, float f11, float f12, float f13, @NotNull z4 z4Var) {
        this.f8739a.drawRect(f10, f11, f12, f13, z4Var.asFrameworkPaint());
    }
}
