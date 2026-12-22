package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import e2.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class n2 {

    public static class a {
        public static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    public static void a(androidx.camera.core.impl.g1 g1Var, CaptureRequest.Builder builder) {
        Range<Integer> expectedFrameRateRange = g1Var.getExpectedFrameRateRange();
        if (!expectedFrameRateRange.equals(androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, expectedFrameRateRange);
        }
        androidx.camera.core.e2.d("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + expectedFrameRateRange);
    }

    public static void b(CaptureRequest.Builder builder, Config config) {
        e2.n nVarBuild = n.a.from(config).build();
        for (Config.a aVar : nVarBuild.listOptions()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.getToken();
            try {
                builder.set(key, nVarBuild.retrieveOption(aVar));
            } catch (IllegalArgumentException unused) {
                androidx.camera.core.e2.e("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static CaptureRequest build(androidx.camera.core.impl.g1 g1Var, CameraDevice cameraDevice, Map<DeferrableSurface, Surface> map, boolean z10, c2.z zVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listE = e(g1Var.getSurfaces(), map);
        if (listE.isEmpty()) {
            return null;
        }
        androidx.camera.core.impl.u cameraCaptureResult = g1Var.getCameraCaptureResult();
        if (g1Var.getTemplateType() == 5 && cameraCaptureResult != null && (cameraCaptureResult.getCaptureResult() instanceof TotalCaptureResult)) {
            androidx.camera.core.e2.d("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) cameraCaptureResult.getCaptureResult());
        } else {
            androidx.camera.core.e2.d("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (g1Var.getTemplateType() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(g1Var.getTemplateType());
            }
        }
        c(builderCreateCaptureRequest, g1Var.getTemplateType(), zVar);
        a(g1Var, builderCreateCaptureRequest);
        d(g1Var, builderCreateCaptureRequest);
        Config implementationOptions = g1Var.getImplementationOptions();
        Config.a aVar = androidx.camera.core.impl.g1.OPTION_ROTATION;
        if (implementationOptions.containsOption(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) g1Var.getImplementationOptions().retrieveOption(aVar));
        }
        Config implementationOptions2 = g1Var.getImplementationOptions();
        Config.a aVar2 = androidx.camera.core.impl.g1.OPTION_JPEG_QUALITY;
        if (implementationOptions2.containsOption(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) g1Var.getImplementationOptions().retrieveOption(aVar2)).byteValue()));
        }
        b(builderCreateCaptureRequest, g1Var.getImplementationOptions());
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it.next());
        }
        builderCreateCaptureRequest.setTag(g1Var.getTagBundle());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest buildWithoutTarget(androidx.camera.core.impl.g1 g1Var, CameraDevice cameraDevice, c2.z zVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        androidx.camera.core.e2.d("Camera2CaptureRequestBuilder", "template type = " + g1Var.getTemplateType());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(g1Var.getTemplateType());
        c(builderCreateCaptureRequest, g1Var.getTemplateType(), zVar);
        a(g1Var, builderCreateCaptureRequest);
        b(builderCreateCaptureRequest, g1Var.getImplementationOptions());
        return builderCreateCaptureRequest.build();
    }

    public static void c(CaptureRequest.Builder builder, int i10, c2.z zVar) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : zVar.getOverrideParams(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    public static void d(androidx.camera.core.impl.g1 g1Var, CaptureRequest.Builder builder) {
        Integer numF = f(g1Var);
        if (numF != null) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numF);
        }
        androidx.camera.core.e2.d("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + numF);
    }

    public static List e(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((DeferrableSurface) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    public static Integer f(androidx.camera.core.impl.g1 g1Var) {
        if (g1Var.getPreviewStabilizationMode() == 1 || g1Var.getVideoStabilizationMode() == 1) {
            return 0;
        }
        if (g1Var.getPreviewStabilizationMode() == 2) {
            return 2;
        }
        return g1Var.getVideoStabilizationMode() == 2 ? 1 : null;
    }
}
