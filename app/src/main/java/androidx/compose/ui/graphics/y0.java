package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.PathMeasure;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f9103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f9104c;

    public y0(@NotNull PathMeasure pathMeasure) {
        this.f9102a = pathMeasure;
    }

    @Override // androidx.compose.ui.graphics.g5
    public float getLength() {
        return this.f9102a.getLength();
    }

    @Override // androidx.compose.ui.graphics.g5
    /* JADX INFO: renamed from: getPosition-tuRUvjQ */
    public long mo2495getPositiontuRUvjQ(float f10) {
        if (this.f9103b == null) {
            this.f9103b = new float[2];
        }
        if (this.f9104c == null) {
            this.f9104c = new float[2];
        }
        if (!this.f9102a.getPosTan(f10, this.f9103b, this.f9104c)) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        float[] fArr = this.f9103b;
        Intrinsics.checkNotNull(fArr);
        float f11 = fArr[0];
        float[] fArr2 = this.f9103b;
        Intrinsics.checkNotNull(fArr2);
        return z3.g.Offset(f11, fArr2[1]);
    }

    @Override // androidx.compose.ui.graphics.g5
    public boolean getSegment(float f10, float f11, @NotNull c5 c5Var, boolean z10) {
        PathMeasure pathMeasure = this.f9102a;
        if (c5Var instanceof v0) {
            return pathMeasure.getSegment(f10, f11, ((v0) c5Var).getInternalPath(), z10);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.g5
    /* JADX INFO: renamed from: getTangent-tuRUvjQ */
    public long mo2496getTangenttuRUvjQ(float f10) {
        if (this.f9103b == null) {
            this.f9103b = new float[2];
        }
        if (this.f9104c == null) {
            this.f9104c = new float[2];
        }
        if (!this.f9102a.getPosTan(f10, this.f9103b, this.f9104c)) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        float[] fArr = this.f9104c;
        Intrinsics.checkNotNull(fArr);
        float f11 = fArr[0];
        float[] fArr2 = this.f9104c;
        Intrinsics.checkNotNull(fArr2);
        return z3.g.Offset(f11, fArr2[1]);
    }

    @Override // androidx.compose.ui.graphics.g5
    public void setPath(c5 c5Var, boolean z10) {
        Path internalPath;
        PathMeasure pathMeasure = this.f9102a;
        if (c5Var == null) {
            internalPath = null;
        } else {
            if (!(c5Var instanceof v0)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            internalPath = ((v0) c5Var).getInternalPath();
        }
        pathMeasure.setPath(internalPath, z10);
    }
}
