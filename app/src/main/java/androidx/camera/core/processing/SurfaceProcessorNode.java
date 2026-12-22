package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.c3;
import androidx.camera.core.e2;
import androidx.camera.core.impl.CameraInternal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceProcessorNode implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f3167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraInternal f3168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Out f3169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f3170d;

    public static class Out extends HashMap<androidx.camera.core.processing.util.e, p0> {
    }

    public class a implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0 f3171a;

        public a(p0 p0Var) {
            this.f3171a = p0Var;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (this.f3171a.getTargets() == 2 && (th2 instanceof CancellationException)) {
                e2.d("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            e2.w("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + b1.getHumanReadableName(this.f3171a.getTargets()), th2);
        }

        @Override // n2.c
        public void onSuccess(c3 c3Var) {
            androidx.core.util.i.checkNotNull(c3Var);
            try {
                SurfaceProcessorNode.this.f3167a.onOutputSurface(c3Var);
            } catch (ProcessingException e10) {
                e2.e("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    public static abstract class b {
        public static b of(p0 p0Var, List<androidx.camera.core.processing.util.e> list) {
            return new c(p0Var, list);
        }

        public abstract List<androidx.camera.core.processing.util.e> getOutConfigs();

        public abstract p0 getSurfaceEdge();
    }

    public SurfaceProcessorNode(CameraInternal cameraInternal, u0 u0Var) {
        this.f3168b = cameraInternal;
        this.f3167a = u0Var;
    }

    public static /* synthetic */ void b(Map map, SurfaceRequest.g gVar) {
        for (Map.Entry entry : map.entrySet()) {
            int rotationDegrees = gVar.getRotationDegrees() - ((androidx.camera.core.processing.util.e) entry.getKey()).getRotationDegrees();
            if (((androidx.camera.core.processing.util.e) entry.getKey()).isMirroring()) {
                rotationDegrees = -rotationDegrees;
            }
            ((p0) entry.getValue()).updateTransformation(androidx.camera.core.impl.utils.a0.within360(rotationDegrees), -1);
        }
    }

    public static /* synthetic */ void c(SurfaceProcessorNode surfaceProcessorNode) {
        Out out = surfaceProcessorNode.f3169c;
        if (out != null) {
            Iterator<p0> it = out.values().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
    }

    public final void d(p0 p0Var, Map.Entry entry) {
        p0 p0Var2 = (p0) entry.getValue();
        e2.d("SurfaceProcessorNode", "     -> outputEdge = " + p0Var2);
        n2.n.addCallback(p0Var2.createSurfaceOutputFuture(((androidx.camera.core.processing.util.e) entry.getKey()).getFormat(), c3.a.of(p0Var.getStreamSpec().getResolution(), ((androidx.camera.core.processing.util.e) entry.getKey()).getCropRect(), p0Var.hasCameraTransform() ? this.f3168b : null, ((androidx.camera.core.processing.util.e) entry.getKey()).getRotationDegrees(), ((androidx.camera.core.processing.util.e) entry.getKey()).isMirroring()), null), new a(p0Var2), androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
    }

    public final void e(final p0 p0Var, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            d(p0Var, entry);
            ((p0) entry.getValue()).addOnInvalidatedListener(new Runnable() { // from class: androidx.camera.core.processing.v0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3327a.d(p0Var, entry);
                }
            });
        }
    }

    public final void f(p0 p0Var) {
        try {
            this.f3167a.onInputSurface(p0Var.createSurfaceRequest(this.f3168b));
        } catch (ProcessingException e10) {
            e2.e("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    public void g(p0 p0Var, final Map map) {
        p0Var.addTransformationUpdateListener(new androidx.core.util.b() { // from class: androidx.camera.core.processing.w0
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                SurfaceProcessorNode.b(map, (SurfaceRequest.g) obj);
            }
        });
    }

    public u0 getSurfaceProcessor() {
        return this.f3167a;
    }

    public final p0 h(p0 p0Var, androidx.camera.core.processing.util.e eVar) {
        Rect rectSizeToRect;
        Rect cropRect = eVar.getCropRect();
        int rotationDegrees = eVar.getRotationDegrees();
        boolean zIsMirroring = eVar.isMirroring();
        Matrix matrix = new Matrix(p0Var.getSensorToBufferTransform());
        Matrix rectToRect = androidx.camera.core.impl.utils.a0.getRectToRect(new RectF(cropRect), androidx.camera.core.impl.utils.a0.sizeToRectF(eVar.getSize()), rotationDegrees, zIsMirroring);
        matrix.postConcat(rectToRect);
        androidx.core.util.i.checkArgument(androidx.camera.core.impl.utils.a0.isAspectRatioMatchingWithRoundingError(androidx.camera.core.impl.utils.a0.getRotatedSize(cropRect, rotationDegrees), eVar.getSize()));
        if (eVar.shouldRespectInputCropRect()) {
            androidx.core.util.i.checkArgument(eVar.getCropRect().contains(p0Var.getCropRect()), String.format("Output crop rect %s must contain input crop rect %s", eVar.getCropRect(), p0Var.getCropRect()));
            rectSizeToRect = new Rect();
            RectF rectF = new RectF(p0Var.getCropRect());
            rectToRect.mapRect(rectF);
            rectF.round(rectSizeToRect);
        } else {
            rectSizeToRect = androidx.camera.core.impl.utils.a0.sizeToRect(eVar.getSize());
        }
        Rect rect = rectSizeToRect;
        return new p0(eVar.getTargets(), eVar.getFormat(), p0Var.getStreamSpec().toBuilder().setResolution(eVar.getSize()).build(), matrix, false, rect, p0Var.getRotationDegrees() - rotationDegrees, -1, p0Var.isMirroring() != zIsMirroring);
    }

    @Override // androidx.camera.core.processing.z
    public void release() {
        this.f3167a.release();
        androidx.camera.core.impl.utils.z.runOnMain(new Runnable() { // from class: androidx.camera.core.processing.x0
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceProcessorNode.c(this.f3336a);
            }
        });
    }

    @Override // androidx.camera.core.processing.z
    public Out transform(b bVar) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        e2.d("SurfaceProcessorNode", "SurfaceProcessorNode Transform (Processor=" + this.f3167a + "\n   inputEdge = " + bVar.getSurfaceEdge());
        Iterator<androidx.camera.core.processing.util.e> it = bVar.getOutConfigs().iterator();
        while (it.hasNext()) {
            e2.d("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f3170d = bVar;
        this.f3169c = new Out();
        p0 surfaceEdge = bVar.getSurfaceEdge();
        for (androidx.camera.core.processing.util.e eVar : bVar.getOutConfigs()) {
            this.f3169c.put(eVar, h(surfaceEdge, eVar));
        }
        f(surfaceEdge);
        e(surfaceEdge, this.f3169c);
        g(surfaceEdge, this.f3169c);
        return this.f3169c;
    }
}
