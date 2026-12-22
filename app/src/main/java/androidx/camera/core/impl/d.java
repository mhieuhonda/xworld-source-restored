package androidx.camera.core.impl;

import android.util.Range;
import android.util.Rational;
import androidx.camera.core.UseCase;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends z1 {
    public static final int CAMERA_OPERATION_AE_REGION = 3;
    public static final int CAMERA_OPERATION_AF_REGION = 2;
    public static final int CAMERA_OPERATION_AUTO_FOCUS = 1;
    public static final int CAMERA_OPERATION_AWB_REGION = 4;
    public static final int CAMERA_OPERATION_EXPOSURE_COMPENSATION = 7;
    public static final int CAMERA_OPERATION_EXTENSION_STRENGTH = 8;
    public static final int CAMERA_OPERATION_FLASH = 5;
    public static final int CAMERA_OPERATION_TORCH = 6;
    public static final int CAMERA_OPERATION_ZOOM = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f2683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f2686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.lifecycle.g0 f2687f;

    public class a implements androidx.camera.core.q0 {
        public a() {
        }

        @Override // androidx.camera.core.q0
        public int getExposureCompensationIndex() {
            return 0;
        }

        @Override // androidx.camera.core.q0
        public Range<Integer> getExposureCompensationRange() {
            return new Range<>(0, 0);
        }

        @Override // androidx.camera.core.q0
        public Rational getExposureCompensationStep() {
            return Rational.ZERO;
        }

        @Override // androidx.camera.core.q0
        public boolean isExposureCompensationSupported() {
            return false;
        }
    }

    public d(j0 j0Var, y yVar) {
        super(j0Var);
        this.f2684c = false;
        this.f2685d = false;
        this.f2687f = null;
        this.f2683b = j0Var;
        this.f2686e = yVar;
        yVar.getSessionProcessor(null);
        setPostviewSupported(yVar.isPostviewSupported());
        setCaptureProcessProgressSupported(yVar.isCaptureProcessProgressSupported());
    }

    public static float getPercentageByRatio(float f10, float f11, float f12) {
        if (f12 == f11) {
            return 0.0f;
        }
        if (f10 == f12) {
            return 1.0f;
        }
        if (f10 == f11) {
            return 0.0f;
        }
        float f13 = 1.0f / f11;
        return ((1.0f / f10) - f13) / ((1.0f / f12) - f13);
    }

    public static float getZoomRatioByPercentage(float f10, float f11, float f12) {
        if (f10 == 1.0f) {
            return f12;
        }
        if (f10 == 0.0f) {
            return f11;
        }
        double d10 = 1.0f / f11;
        return (float) z4.a.clamp(1.0d / (d10 + ((((double) (1.0f / f12)) - d10) * ((double) f10))), f11, f12);
    }

    public y getCameraConfig() {
        return this.f2686e;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public /* bridge */ /* synthetic */ androidx.camera.core.w getCameraIdentifier() {
        return i0.b(this);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public androidx.camera.core.q0 getExposureState() {
        return !androidx.camera.core.impl.utils.x.isOperationSupported(null, 7) ? new a() : this.f2683b.getExposureState();
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public j0 getImplementation() {
        return this.f2683b;
    }

    public m3 getSessionProcessor() {
        return null;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public androidx.lifecycle.g0 getTorchState() {
        return !androidx.camera.core.impl.utils.x.isOperationSupported(null, 6) ? new androidx.lifecycle.k0(0) : this.f2683b.getTorchState();
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public androidx.lifecycle.g0 getZoomState() {
        return !androidx.camera.core.impl.utils.x.isOperationSupported(null, 0) ? new androidx.lifecycle.k0(o2.f.create(1.0f, 1.0f, 1.0f, 0.0f)) : this.f2683b.getZoomState();
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public boolean hasFlashUnit() {
        if (androidx.camera.core.impl.utils.x.isOperationSupported(null, 5)) {
            return this.f2683b.hasFlashUnit();
        }
        return false;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public boolean isCaptureProcessProgressSupported() {
        return this.f2685d;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public /* bridge */ /* synthetic */ boolean isFeatureGroupSupported(androidx.camera.core.y2 y2Var) {
        return i0.n(this, y2Var);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0, androidx.camera.core.y
    public boolean isFocusMeteringSupported(androidx.camera.core.s0 s0Var) {
        androidx.camera.core.s0 modifiedFocusMeteringAction = androidx.camera.core.impl.utils.x.getModifiedFocusMeteringAction(null, s0Var);
        if (modifiedFocusMeteringAction == null) {
            return false;
        }
        return this.f2683b.isFocusMeteringSupported(modifiedFocusMeteringAction);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public boolean isPostviewSupported() {
        return this.f2684c;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public boolean isPreviewStabilizationSupported() {
        return super.isPreviewStabilizationSupported();
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public /* bridge */ /* synthetic */ boolean isResolvedFeatureGroupSupported(h2.b bVar, androidx.camera.core.y2 y2Var) {
        return i0.t(this, bVar, y2Var);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public /* bridge */ /* synthetic */ boolean isUseCaseCombinationSupported(List list) {
        return i0.v(this, list);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public boolean isVideoStabilizationSupported() {
        return super.isVideoStabilizationSupported();
    }

    public void setCaptureProcessProgressSupported(boolean z10) {
        this.f2685d = z10;
    }

    public void setPostviewSupported(boolean z10) {
        this.f2684c = z10;
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public /* bridge */ /* synthetic */ boolean isUseCaseCombinationSupported(List list, int i10) {
        return i0.w(this, list, i10);
    }

    @Override // androidx.camera.core.impl.z1, androidx.camera.core.impl.j0
    public boolean isUseCaseCombinationSupported(List<UseCase> list, int i10, boolean z10) {
        return this.f2683b.isUseCaseCombinationSupported(list, i10, z10, this.f2686e);
    }
}
