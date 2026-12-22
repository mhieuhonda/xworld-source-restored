package androidx.compose.ui.platform;

import android.graphics.Matrix;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f9958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f9959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f9960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f9961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f9962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9963f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9964g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9965h = true;

    public c2(@NotNull Function2<Object, ? super Matrix, Unit> function2) {
        this.f9958a = function2;
    }

    /* JADX INFO: renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public final float[] m3194calculateInverseMatrixbWbORWo(Object obj) {
        float[] fArrM2734constructorimpl$default = this.f9962e;
        if (fArrM2734constructorimpl$default == null) {
            fArrM2734constructorimpl$default = androidx.compose.ui.graphics.u4.m2734constructorimpl$default(null, 1, null);
            this.f9962e = fArrM2734constructorimpl$default;
        }
        if (this.f9964g) {
            this.f9965h = a2.m3189invertToJiSxe2E(m3195calculateMatrixGrdbGEg(obj), fArrM2734constructorimpl$default);
            this.f9964g = false;
        }
        if (this.f9965h) {
            return fArrM2734constructorimpl$default;
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public final float[] m3195calculateMatrixGrdbGEg(Object obj) {
        float[] fArrM2734constructorimpl$default = this.f9961d;
        if (fArrM2734constructorimpl$default == null) {
            fArrM2734constructorimpl$default = androidx.compose.ui.graphics.u4.m2734constructorimpl$default(null, 1, null);
            this.f9961d = fArrM2734constructorimpl$default;
        }
        if (!this.f9963f) {
            return fArrM2734constructorimpl$default;
        }
        Matrix matrix = this.f9959b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f9959b = matrix;
        }
        this.f9958a.invoke(obj, matrix);
        Matrix matrix2 = this.f9960c;
        if (matrix2 == null || !Intrinsics.areEqual(matrix, matrix2)) {
            androidx.compose.ui.graphics.s0.m2709setFromtUYjHk(fArrM2734constructorimpl$default, matrix);
            this.f9959b = matrix2;
            this.f9960c = matrix;
        }
        this.f9963f = false;
        return fArrM2734constructorimpl$default;
    }

    public final void invalidate() {
        this.f9963f = true;
        this.f9964g = true;
    }
}
