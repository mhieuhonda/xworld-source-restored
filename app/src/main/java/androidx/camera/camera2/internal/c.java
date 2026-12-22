package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.internal.s6;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s6.b {
    public static final float DEFAULT_ZOOM_RATIO = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.d0 f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Range f1754b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CallbackToFutureAdapter.a f1756d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1758f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1755c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1757e = 1.0f;

    public c(androidx.camera.camera2.internal.compat.d0 d0Var) {
        this.f1758f = false;
        this.f1753a = d0Var;
        this.f1754b = (Range) d0Var.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f1758f = d0Var.isZoomOverrideAvailable();
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void addRequestOption(a.C0714a c0714a) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f1755c);
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        c0714a.setCaptureRequestOptionWithPriority(key, fValueOf, optionPriority);
        if (this.f1758f) {
            a2.b.setSettingsOverrideZoom(c0714a, optionPriority);
        }
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public Rect getCropSensorRegion() {
        return (Rect) androidx.core.util.i.checkNotNull((Rect) this.f1753a.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public float getMaxZoom() {
        return ((Float) this.f1754b.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public float getMinZoom() {
        return ((Float) this.f1754b.getLower()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void onCaptureResult(TotalCaptureResult totalCaptureResult) {
        if (this.f1756d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f1757e == f10.floatValue()) {
                this.f1756d.set(null);
                this.f1756d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void resetZoom() {
        this.f1755c = 1.0f;
        CallbackToFutureAdapter.a aVar = this.f1756d;
        if (aVar != null) {
            aVar.setException(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f1756d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void setZoomRatio(float f10, CallbackToFutureAdapter.a aVar) {
        this.f1755c = f10;
        CallbackToFutureAdapter.a aVar2 = this.f1756d;
        if (aVar2 != null) {
            aVar2.setException(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f1757e = this.f1755c;
        this.f1756d = aVar;
    }
}
