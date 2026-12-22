package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.s6;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public final class t3 implements s6.b {
    public static final float MIN_DIGITAL_ZOOM = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.d0 f2260a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CallbackToFutureAdapter.a f2262c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f2261b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f2263d = null;

    public t3(androidx.camera.camera2.internal.compat.d0 d0Var) {
        this.f2260a = d0Var;
    }

    public static Rect a(Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void addRequestOption(a.C0714a c0714a) {
        Rect rect = this.f2261b;
        if (rect != null) {
            c0714a.setCaptureRequestOptionWithPriority(CaptureRequest.SCALER_CROP_REGION, rect, Config.OptionPriority.REQUIRED);
        }
    }

    public final Rect b() {
        return (Rect) androidx.core.util.i.checkNotNull((Rect) this.f2260a.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public Rect getCropSensorRegion() {
        Rect rect = this.f2261b;
        return rect != null ? rect : b();
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public float getMaxZoom() {
        Float f10 = (Float) this.f2260a.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < getMinZoom() ? getMinZoom() : f10.floatValue();
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public float getMinZoom() {
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void onCaptureResult(TotalCaptureResult totalCaptureResult) {
        if (this.f2262c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f2263d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f2262c.set(null);
            this.f2262c = null;
            this.f2263d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void resetZoom() {
        this.f2263d = null;
        this.f2261b = null;
        CallbackToFutureAdapter.a aVar = this.f2262c;
        if (aVar != null) {
            aVar.setException(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2262c = null;
        }
    }

    @Override // androidx.camera.camera2.internal.s6.b
    public void setZoomRatio(float f10, CallbackToFutureAdapter.a aVar) {
        this.f2261b = a(b(), f10);
        CallbackToFutureAdapter.a aVar2 = this.f2262c;
        if (aVar2 != null) {
            aVar2.setException(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f2263d = this.f2261b;
        this.f2262c = aVar;
    }
}
