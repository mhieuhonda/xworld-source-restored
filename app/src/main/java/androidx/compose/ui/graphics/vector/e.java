package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.f;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8992a = new ArrayList(32);

    @NotNull
    public final e arcTo(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        this.f8992a.add(new f.a(f10, f11, f12, z10, z11, f13, f14));
        return this;
    }

    @NotNull
    public final e arcToRelative(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        this.f8992a.add(new f.j(f10, f11, f12, z10, z11, f13, f14));
        return this;
    }

    @NotNull
    public final e close() {
        this.f8992a.add(f.b.INSTANCE);
        return this;
    }

    @NotNull
    public final e curveTo(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f8992a.add(new f.c(f10, f11, f12, f13, f14, f15));
        return this;
    }

    @NotNull
    public final e curveToRelative(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f8992a.add(new f.k(f10, f11, f12, f13, f14, f15));
        return this;
    }

    @NotNull
    public final List<f> getNodes() {
        return this.f8992a;
    }

    @NotNull
    public final e horizontalLineTo(float f10) {
        this.f8992a.add(new f.d(f10));
        return this;
    }

    @NotNull
    public final e horizontalLineToRelative(float f10) {
        this.f8992a.add(new f.l(f10));
        return this;
    }

    @NotNull
    public final e lineTo(float f10, float f11) {
        this.f8992a.add(new f.e(f10, f11));
        return this;
    }

    @NotNull
    public final e lineToRelative(float f10, float f11) {
        this.f8992a.add(new f.m(f10, f11));
        return this;
    }

    @NotNull
    public final e moveTo(float f10, float f11) {
        this.f8992a.add(new f.C0143f(f10, f11));
        return this;
    }

    @NotNull
    public final e moveToRelative(float f10, float f11) {
        this.f8992a.add(new f.n(f10, f11));
        return this;
    }

    @NotNull
    public final e quadTo(float f10, float f11, float f12, float f13) {
        this.f8992a.add(new f.g(f10, f11, f12, f13));
        return this;
    }

    @NotNull
    public final e quadToRelative(float f10, float f11, float f12, float f13) {
        this.f8992a.add(new f.o(f10, f11, f12, f13));
        return this;
    }

    @NotNull
    public final e reflectiveCurveTo(float f10, float f11, float f12, float f13) {
        this.f8992a.add(new f.h(f10, f11, f12, f13));
        return this;
    }

    @NotNull
    public final e reflectiveCurveToRelative(float f10, float f11, float f12, float f13) {
        this.f8992a.add(new f.p(f10, f11, f12, f13));
        return this;
    }

    @NotNull
    public final e reflectiveQuadTo(float f10, float f11) {
        this.f8992a.add(new f.i(f10, f11));
        return this;
    }

    @NotNull
    public final e reflectiveQuadToRelative(float f10, float f11) {
        this.f8992a.add(new f.q(f10, f11));
        return this;
    }

    @NotNull
    public final e verticalLineTo(float f10) {
        this.f8992a.add(new f.s(f10));
        return this;
    }

    @NotNull
    public final e verticalLineToRelative(float f10) {
        this.f8992a.add(new f.r(f10));
        return this;
    }
}
