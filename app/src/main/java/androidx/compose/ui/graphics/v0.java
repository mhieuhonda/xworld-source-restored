package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.h5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f8886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f8887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f8888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f8889d;

    /* JADX WARN: Multi-variable type inference failed */
    public v0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void isConvex$annotations() {
    }

    public final boolean a(z3.h hVar) {
        if (Float.isNaN(hVar.getLeft())) {
            throw new IllegalStateException("Rect.left is NaN");
        }
        if (Float.isNaN(hVar.getTop())) {
            throw new IllegalStateException("Rect.top is NaN");
        }
        if (Float.isNaN(hVar.getRight())) {
            throw new IllegalStateException("Rect.right is NaN");
        }
        if (Float.isNaN(hVar.getBottom())) {
            throw new IllegalStateException("Rect.bottom is NaN");
        }
        return true;
    }

    @Override // androidx.compose.ui.graphics.c5
    public void addArc(@NotNull z3.h hVar, float f10, float f11) {
        if (!a(hVar)) {
            throw new IllegalStateException("invalid rect");
        }
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
        Path path = this.f8886a;
        RectF rectF2 = this.f8887b;
        Intrinsics.checkNotNull(rectF2);
        path.addArc(rectF2, f10, f11);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void addArcRad(@NotNull z3.h hVar, float f10, float f11) {
        addArc(hVar, h4.degrees(f10), h4.degrees(f11));
    }

    @Override // androidx.compose.ui.graphics.c5
    public void addOval(@NotNull z3.h hVar) {
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
        Path path = this.f8886a;
        RectF rectF2 = this.f8887b;
        Intrinsics.checkNotNull(rectF2);
        path.addOval(rectF2, Path.Direction.CCW);
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: addPath-Uv8p0NA */
    public void mo2368addPathUv8p0NA(@NotNull c5 c5Var, long j10) {
        Path path = this.f8886a;
        if (!(c5Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((v0) c5Var).getInternalPath(), z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
    }

    @Override // androidx.compose.ui.graphics.c5
    public void addRect(@NotNull z3.h hVar) {
        if (!a(hVar)) {
            throw new IllegalStateException("invalid rect");
        }
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
        Path path = this.f8886a;
        RectF rectF2 = this.f8887b;
        Intrinsics.checkNotNull(rectF2);
        path.addRect(rectF2, Path.Direction.CCW);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void addRoundRect(@NotNull z3.j jVar) {
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(jVar.getLeft(), jVar.getTop(), jVar.getRight(), jVar.getBottom());
        if (this.f8888c == null) {
            this.f8888c = new float[8];
        }
        float[] fArr = this.f8888c;
        Intrinsics.checkNotNull(fArr);
        fArr[0] = z3.a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs());
        fArr[1] = z3.a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs());
        fArr[2] = z3.a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs());
        fArr[3] = z3.a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs());
        fArr[4] = z3.a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs());
        fArr[5] = z3.a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs());
        fArr[6] = z3.a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs());
        fArr[7] = z3.a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs());
        Path path = this.f8886a;
        RectF rectF2 = this.f8887b;
        Intrinsics.checkNotNull(rectF2);
        float[] fArr2 = this.f8888c;
        Intrinsics.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void arcTo(@NotNull z3.h hVar, float f10, float f11, boolean z10) {
        float left = hVar.getLeft();
        float top = hVar.getTop();
        float right = hVar.getRight();
        float bottom = hVar.getBottom();
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(left, top, right, bottom);
        Path path = this.f8886a;
        RectF rectF2 = this.f8887b;
        Intrinsics.checkNotNull(rectF2);
        path.arcTo(rectF2, f10, f11, z10);
    }

    @Override // androidx.compose.ui.graphics.c5
    public /* bridge */ /* synthetic */ void arcToRad(@NotNull z3.h hVar, float f10, float f11, boolean z10) {
        b5.a(this, hVar, f10, f11, z10);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void close() {
        this.f8886a.close();
    }

    @Override // androidx.compose.ui.graphics.c5
    public void cubicTo(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f8886a.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.c5
    @NotNull
    public z3.h getBounds() {
        if (this.f8887b == null) {
            this.f8887b = new RectF();
        }
        RectF rectF = this.f8887b;
        Intrinsics.checkNotNull(rectF);
        this.f8886a.computeBounds(rectF, true);
        return new z3.h(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: getFillType-Rg-k1Os */
    public int mo2369getFillTypeRgk1Os() {
        return this.f8886a.getFillType() == Path.FillType.EVEN_ODD ? e5.Companion.m2465getEvenOddRgk1Os() : e5.Companion.m2466getNonZeroRgk1Os();
    }

    @NotNull
    public final Path getInternalPath() {
        return this.f8886a;
    }

    @Override // androidx.compose.ui.graphics.c5
    public boolean isConvex() {
        return this.f8886a.isConvex();
    }

    @Override // androidx.compose.ui.graphics.c5
    public boolean isEmpty() {
        return this.f8886a.isEmpty();
    }

    @Override // androidx.compose.ui.graphics.c5
    public void lineTo(float f10, float f11) {
        this.f8886a.lineTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void moveTo(float f10, float f11) {
        this.f8886a.moveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: op-N5in7k0 */
    public boolean mo2370opN5in7k0(@NotNull c5 c5Var, @NotNull c5 c5Var2, int i10) {
        h5.a aVar = h5.Companion;
        Path.Op op = h5.m2503equalsimpl0(i10, aVar.m2507getDifferenceb3I0S0c()) ? Path.Op.DIFFERENCE : h5.m2503equalsimpl0(i10, aVar.m2508getIntersectb3I0S0c()) ? Path.Op.INTERSECT : h5.m2503equalsimpl0(i10, aVar.m2509getReverseDifferenceb3I0S0c()) ? Path.Op.REVERSE_DIFFERENCE : h5.m2503equalsimpl0(i10, aVar.m2510getUnionb3I0S0c()) ? Path.Op.UNION : Path.Op.XOR;
        Path path = this.f8886a;
        if (!(c5Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((v0) c5Var).getInternalPath();
        if (c5Var2 instanceof v0) {
            return path.op(internalPath, ((v0) c5Var2).getInternalPath(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.c5
    public void quadraticBezierTo(float f10, float f11, float f12, float f13) {
        this.f8886a.quadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void relativeCubicTo(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f8886a.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void relativeLineTo(float f10, float f11) {
        this.f8886a.rLineTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void relativeMoveTo(float f10, float f11) {
        this.f8886a.rMoveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void relativeQuadraticBezierTo(float f10, float f11, float f12, float f13) {
        this.f8886a.rQuadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.c5
    public void reset() {
        this.f8886a.reset();
    }

    @Override // androidx.compose.ui.graphics.c5
    public void rewind() {
        this.f8886a.rewind();
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: setFillType-oQ8Xj4U */
    public void mo2371setFillTypeoQ8Xj4U(int i10) {
        this.f8886a.setFillType(e5.m2461equalsimpl0(i10, e5.Companion.m2465getEvenOddRgk1Os()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: transform-58bKbWc */
    public void mo2372transform58bKbWc(@NotNull float[] fArr) {
        if (this.f8889d == null) {
            this.f8889d = new Matrix();
        }
        Matrix matrix = this.f8889d;
        Intrinsics.checkNotNull(matrix);
        s0.m2708setFromEL8BTi8(matrix, fArr);
        Path path = this.f8886a;
        Matrix matrix2 = this.f8889d;
        Intrinsics.checkNotNull(matrix2);
        path.transform(matrix2);
    }

    @Override // androidx.compose.ui.graphics.c5
    /* JADX INFO: renamed from: translate-k-4lQ0M */
    public void mo2373translatek4lQ0M(long j10) {
        Matrix matrix = this.f8889d;
        if (matrix == null) {
            this.f8889d = new Matrix();
        } else {
            Intrinsics.checkNotNull(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f8889d;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setTranslate(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
        Path path = this.f8886a;
        Matrix matrix3 = this.f8889d;
        Intrinsics.checkNotNull(matrix3);
        path.transform(matrix3);
    }

    public v0(@NotNull Path path) {
        this.f8886a = path;
    }

    public /* synthetic */ v0(Path path, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Path() : path);
    }
}
