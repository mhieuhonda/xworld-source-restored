package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import android.view.SurfaceHolder;
import c8.h;
import c8.i;
import c8.l;
import c8.o;
import com.google.zxing.client.android.AmbientLightManager;
import com.google.zxing.client.android.camera.open.OpenCameraInterface;
import com.journeyapps.barcodescanner.u;
import com.journeyapps.barcodescanner.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f19548n = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Camera f19549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Camera.CameraInfo f19550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c8.a f19551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AmbientLightManager f19552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19554f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f19556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f19557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f19558j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f19560l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraSettings f19555g = new CameraSettings();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19559k = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f19561m = new a();

    public final class a implements Camera.PreviewCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f19562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u f19563b;

        public a() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            u uVar = this.f19563b;
            o oVar = this.f19562a;
            if (uVar == null || oVar == null) {
                String unused = b.f19548n;
                if (oVar != null) {
                    oVar.onPreviewError(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                v vVar = new v(bArr, uVar.width, uVar.height, camera.getParameters().getPreviewFormat(), b.this.getCameraRotation());
                if (b.this.f19550b.facing == 1) {
                    vVar.setPreviewMirrored(true);
                }
                oVar.onPreview(vVar);
            } catch (RuntimeException e10) {
                Log.e(b.f19548n, "Camera preview failed", e10);
                oVar.onPreviewError(e10);
            }
        }

        public void setCallback(o oVar) {
            this.f19562a = oVar;
        }

        public void setResolution(u uVar) {
            this.f19563b = uVar;
        }
    }

    public b(Context context) {
        this.f19560l = context;
    }

    public static List e(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new u(previewSize.width, previewSize.height);
                arrayList.add(new u(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new u(size.width, size.height));
            }
        }
        return arrayList;
    }

    public final int c() {
        int rotation = this.f19556h.getRotation();
        int i10 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i10 = 90;
            } else if (rotation == 2) {
                i10 = 180;
            } else if (rotation == 3) {
                i10 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.f19550b;
        int i11 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i10) % 360)) % 360 : ((cameraInfo.orientation - i10) + 360) % 360;
        Log.i(f19548n, "Camera Display Orientation: " + i11);
        return i11;
    }

    public void changeCameraParameters(h hVar) {
        Camera camera = this.f19549a;
        if (camera != null) {
            try {
                camera.setParameters(hVar.a(camera.getParameters()));
            } catch (RuntimeException e10) {
                Log.e(f19548n, "Failed to change camera parameters", e10);
            }
        }
    }

    public void close() {
        Camera camera = this.f19549a;
        if (camera != null) {
            camera.release();
            this.f19549a = null;
        }
    }

    public void configure() {
        if (this.f19549a == null) {
            throw new RuntimeException("Camera not open");
        }
        h();
    }

    public final Camera.Parameters d() {
        Camera.Parameters parameters = this.f19549a.getParameters();
        String str = this.f19554f;
        if (str == null) {
            this.f19554f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    public final void f(int i10) {
        this.f19549a.setDisplayOrientation(i10);
    }

    public final void g(boolean z10) {
        Camera.Parameters parametersD = d();
        if (parametersD == null) {
            Log.w(f19548n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = f19548n;
        Log.i(str, "Initial camera parameters: " + parametersD.flatten());
        if (z10) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        com.journeyapps.barcodescanner.camera.a.setFocus(parametersD, this.f19555g.getFocusMode(), z10);
        if (!z10) {
            com.journeyapps.barcodescanner.camera.a.setTorch(parametersD, false);
            if (this.f19555g.isScanInverted()) {
                com.journeyapps.barcodescanner.camera.a.setInvertColor(parametersD);
            }
            if (this.f19555g.isBarcodeSceneModeEnabled()) {
                com.journeyapps.barcodescanner.camera.a.setBarcodeSceneMode(parametersD);
            }
            if (this.f19555g.isMeteringEnabled()) {
                com.journeyapps.barcodescanner.camera.a.setVideoStabilization(parametersD);
                com.journeyapps.barcodescanner.camera.a.setFocusArea(parametersD);
                com.journeyapps.barcodescanner.camera.a.setMetering(parametersD);
            }
        }
        List<u> listE = e(parametersD);
        if (listE.size() == 0) {
            this.f19557i = null;
        } else {
            u bestPreviewSize = this.f19556h.getBestPreviewSize(listE, isCameraRotated());
            this.f19557i = bestPreviewSize;
            parametersD.setPreviewSize(bestPreviewSize.width, bestPreviewSize.height);
        }
        if (Build.DEVICE.equals("glass-1")) {
            com.journeyapps.barcodescanner.camera.a.setBestPreviewFPS(parametersD);
        }
        Log.i(str, "Final camera parameters: " + parametersD.flatten());
        this.f19549a.setParameters(parametersD);
    }

    public Camera getCamera() {
        return this.f19549a;
    }

    public int getCameraRotation() {
        return this.f19559k;
    }

    public CameraSettings getCameraSettings() {
        return this.f19555g;
    }

    public l getDisplayConfiguration() {
        return this.f19556h;
    }

    public u getNaturalPreviewSize() {
        return this.f19558j;
    }

    public u getPreviewSize() {
        if (this.f19558j == null) {
            return null;
        }
        return isCameraRotated() ? this.f19558j.rotate() : this.f19558j;
    }

    public final void h() {
        try {
            int iC = c();
            this.f19559k = iC;
            f(iC);
        } catch (Exception unused) {
            Log.w(f19548n, "Failed to set rotation.");
        }
        try {
            g(false);
        } catch (Exception unused2) {
            try {
                g(true);
            } catch (Exception unused3) {
                Log.w(f19548n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f19549a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.f19558j = this.f19557i;
        } else {
            this.f19558j = new u(previewSize.width, previewSize.height);
        }
        this.f19561m.setResolution(this.f19558j);
    }

    public boolean isCameraRotated() {
        int i10 = this.f19559k;
        if (i10 != -1) {
            return i10 % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public boolean isOpen() {
        return this.f19549a != null;
    }

    public boolean isTorchOn() {
        String flashMode;
        Camera.Parameters parameters = this.f19549a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public void open() {
        Camera cameraOpen = OpenCameraInterface.open(this.f19555g.getRequestedCameraId());
        this.f19549a = cameraOpen;
        if (cameraOpen == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int cameraId = OpenCameraInterface.getCameraId(this.f19555g.getRequestedCameraId());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f19550b = cameraInfo;
        Camera.getCameraInfo(cameraId, cameraInfo);
    }

    public void requestPreviewFrame(o oVar) {
        Camera camera = this.f19549a;
        if (camera == null || !this.f19553e) {
            return;
        }
        this.f19561m.setCallback(oVar);
        camera.setOneShotPreviewCallback(this.f19561m);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.f19555g = cameraSettings;
    }

    public void setDisplayConfiguration(l lVar) {
        this.f19556h = lVar;
    }

    public void setPreviewDisplay(SurfaceHolder surfaceHolder) throws IOException {
        setPreviewDisplay(new i(surfaceHolder));
    }

    public void setTorch(boolean z10) {
        if (this.f19549a != null) {
            try {
                if (z10 != isTorchOn()) {
                    c8.a aVar = this.f19551c;
                    if (aVar != null) {
                        aVar.stop();
                    }
                    Camera.Parameters parameters = this.f19549a.getParameters();
                    com.journeyapps.barcodescanner.camera.a.setTorch(parameters, z10);
                    if (this.f19555g.isExposureEnabled()) {
                        com.journeyapps.barcodescanner.camera.a.setBestExposure(parameters, z10);
                    }
                    this.f19549a.setParameters(parameters);
                    c8.a aVar2 = this.f19551c;
                    if (aVar2 != null) {
                        aVar2.start();
                    }
                }
            } catch (RuntimeException e10) {
                Log.e(f19548n, "Failed to set torch", e10);
            }
        }
    }

    public void startPreview() {
        Camera camera = this.f19549a;
        if (camera == null || this.f19553e) {
            return;
        }
        camera.startPreview();
        this.f19553e = true;
        this.f19551c = new c8.a(this.f19549a, this.f19555g);
        AmbientLightManager ambientLightManager = new AmbientLightManager(this.f19560l, this, this.f19555g);
        this.f19552d = ambientLightManager;
        ambientLightManager.start();
    }

    public void stopPreview() {
        c8.a aVar = this.f19551c;
        if (aVar != null) {
            aVar.stop();
            this.f19551c = null;
        }
        AmbientLightManager ambientLightManager = this.f19552d;
        if (ambientLightManager != null) {
            ambientLightManager.stop();
            this.f19552d = null;
        }
        Camera camera = this.f19549a;
        if (camera == null || !this.f19553e) {
            return;
        }
        camera.stopPreview();
        this.f19561m.setCallback(null);
        this.f19553e = false;
    }

    public void setPreviewDisplay(i iVar) throws IOException {
        iVar.setPreview(this.f19549a);
    }
}
