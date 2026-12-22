package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c5 {

    @NotNull
    public static final a Companion = a.f8611a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8611a = new a();

        @NotNull
        /* JADX INFO: renamed from: combine-xh6zSI8, reason: not valid java name */
        public final c5 m2374combinexh6zSI8(int i10, @NotNull c5 c5Var, @NotNull c5 c5Var2) {
            c5 c5VarPath = a1.Path();
            if (c5VarPath.mo2370opN5in7k0(c5Var, c5Var2, i10)) {
                return c5VarPath;
            }
            throw new IllegalArgumentException("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
        }
    }

    void addArc(@NotNull z3.h hVar, float f10, float f11);

    void addArcRad(@NotNull z3.h hVar, float f10, float f11);

    void addOval(@NotNull z3.h hVar);

    /* JADX INFO: renamed from: addPath-Uv8p0NA, reason: not valid java name */
    void mo2368addPathUv8p0NA(@NotNull c5 c5Var, long j10);

    void addRect(@NotNull z3.h hVar);

    void addRoundRect(@NotNull z3.j jVar);

    void arcTo(@NotNull z3.h hVar, float f10, float f11, boolean z10);

    void arcToRad(@NotNull z3.h hVar, float f10, float f11, boolean z10);

    void close();

    void cubicTo(float f10, float f11, float f12, float f13, float f14, float f15);

    @NotNull
    z3.h getBounds();

    /* JADX INFO: renamed from: getFillType-Rg-k1Os, reason: not valid java name */
    int mo2369getFillTypeRgk1Os();

    boolean isConvex();

    boolean isEmpty();

    void lineTo(float f10, float f11);

    void moveTo(float f10, float f11);

    /* JADX INFO: renamed from: op-N5in7k0, reason: not valid java name */
    boolean mo2370opN5in7k0(@NotNull c5 c5Var, @NotNull c5 c5Var2, int i10);

    void quadraticBezierTo(float f10, float f11, float f12, float f13);

    void relativeCubicTo(float f10, float f11, float f12, float f13, float f14, float f15);

    void relativeLineTo(float f10, float f11);

    void relativeMoveTo(float f10, float f11);

    void relativeQuadraticBezierTo(float f10, float f11, float f12, float f13);

    void reset();

    void rewind();

    /* JADX INFO: renamed from: setFillType-oQ8Xj4U, reason: not valid java name */
    void mo2371setFillTypeoQ8Xj4U(int i10);

    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    void mo2372transform58bKbWc(@NotNull float[] fArr);

    /* JADX INFO: renamed from: translate-k-4lQ0M, reason: not valid java name */
    void mo2373translatek4lQ0M(long j10);
}
