package androidx.camera.core.processing.concurrent;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.c3;
import androidx.camera.core.e2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.a0;
import androidx.camera.core.processing.b1;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;
import androidx.camera.core.processing.p0;
import androidx.camera.core.processing.u0;
import androidx.camera.core.processing.util.e;
import androidx.camera.core.processing.z;
import androidx.core.util.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import n2.n;
import t2.c;

/* JADX INFO: loaded from: classes.dex */
public class DualSurfaceProcessorNode implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraInternal f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraInternal f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Out f3193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f3194e;

    public static class Out extends HashMap<c, p0> {
    }

    public class a implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0 f3195a;

        public a(p0 p0Var) {
            this.f3195a = p0Var;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (this.f3195a.getTargets() == 2 && (th2 instanceof CancellationException)) {
                e2.d("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            e2.w("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + b1.getHumanReadableName(this.f3195a.getTargets()), th2);
        }

        @Override // n2.c
        public void onSuccess(c3 c3Var) {
            i.checkNotNull(c3Var);
            try {
                DualSurfaceProcessorNode.this.f3190a.onOutputSurface(c3Var);
            } catch (ProcessingException e10) {
                e2.e("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    public static abstract class b {
        public static b of(p0 p0Var, p0 p0Var2, List<c> list) {
            return new androidx.camera.core.processing.concurrent.a(p0Var, p0Var2, list);
        }

        public abstract List<c> getOutConfigs();

        public abstract p0 getPrimarySurfaceEdge();

        public abstract p0 getSecondarySurfaceEdge();
    }

    public DualSurfaceProcessorNode(CameraInternal cameraInternal, CameraInternal cameraInternal2, u0 u0Var) {
        this.f3191b = cameraInternal;
        this.f3192c = cameraInternal2;
        this.f3190a = u0Var;
    }

    public static /* synthetic */ void a(DualSurfaceProcessorNode dualSurfaceProcessorNode) {
        Out out = dualSurfaceProcessorNode.f3193d;
        if (out != null) {
            Iterator<p0> it = out.values().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
    }

    private p0 f(p0 p0Var, e eVar) {
        Rect cropRect = eVar.getCropRect();
        int rotationDegrees = eVar.getRotationDegrees();
        boolean zIsMirroring = eVar.isMirroring();
        Matrix matrix = new Matrix(p0Var.getSensorToBufferTransform());
        matrix.postConcat(a0.getRectToRect(new RectF(cropRect), a0.sizeToRectF(eVar.getSize()), rotationDegrees, zIsMirroring));
        i.checkArgument(a0.isAspectRatioMatchingWithRoundingError(a0.getRotatedSize(cropRect, rotationDegrees), eVar.getSize()));
        Rect rectSizeToRect = a0.sizeToRect(eVar.getSize());
        return new p0(eVar.getTargets(), eVar.getFormat(), p0Var.getStreamSpec().toBuilder().setResolution(eVar.getSize()).build(), matrix, false, rectSizeToRect, p0Var.getRotationDegrees() - rotationDegrees, -1, p0Var.isMirroring() != zIsMirroring);
    }

    public final void c(CameraInternal cameraInternal, CameraInternal cameraInternal2, p0 p0Var, p0 p0Var2, Map.Entry entry) {
        p0 p0Var3 = (p0) entry.getValue();
        e2.d("DualSurfaceProcessorNode", "     -> outputEdge = " + p0Var3);
        Size resolution = p0Var.getStreamSpec().getResolution();
        Rect cropRect = ((c) entry.getKey()).getPrimaryOutConfig().getCropRect();
        if (!p0Var.hasCameraTransform()) {
            cameraInternal = null;
        }
        c3.a aVarOf = c3.a.of(resolution, cropRect, cameraInternal, ((c) entry.getKey()).getPrimaryOutConfig().getRotationDegrees(), ((c) entry.getKey()).getPrimaryOutConfig().isMirroring());
        Size resolution2 = p0Var2.getStreamSpec().getResolution();
        Rect cropRect2 = ((c) entry.getKey()).getSecondaryOutConfig().getCropRect();
        if (!p0Var2.hasCameraTransform()) {
            cameraInternal2 = null;
        }
        n.addCallback(p0Var3.createSurfaceOutputFuture(((c) entry.getKey()).getPrimaryOutConfig().getFormat(), aVarOf, c3.a.of(resolution2, cropRect2, cameraInternal2, ((c) entry.getKey()).getSecondaryOutConfig().getRotationDegrees(), ((c) entry.getKey()).getSecondaryOutConfig().isMirroring())), new a(p0Var3), androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
    }

    public final void d(CameraInternal cameraInternal, CameraInternal cameraInternal2, p0 p0Var, p0 p0Var2, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            final CameraInternal cameraInternal3 = cameraInternal;
            final CameraInternal cameraInternal4 = cameraInternal2;
            final p0 p0Var3 = p0Var;
            final p0 p0Var4 = p0Var2;
            c(cameraInternal3, cameraInternal4, p0Var3, p0Var4, entry);
            ((p0) entry.getValue()).addOnInvalidatedListener(new Runnable() { // from class: t2.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45861a.c(cameraInternal3, cameraInternal4, p0Var3, p0Var4, entry);
                }
            });
            cameraInternal = cameraInternal3;
            cameraInternal2 = cameraInternal4;
            p0Var = p0Var3;
            p0Var2 = p0Var4;
        }
    }

    public final void e(CameraInternal cameraInternal, p0 p0Var, boolean z10) {
        try {
            this.f3190a.onInputSurface(p0Var.createSurfaceRequest(cameraInternal, z10));
        } catch (ProcessingException e10) {
            e2.e("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    @Override // androidx.camera.core.processing.z
    public void release() {
        this.f3190a.release();
        androidx.camera.core.impl.utils.z.runOnMain(new Runnable() { // from class: t2.o
            @Override // java.lang.Runnable
            public final void run() {
                DualSurfaceProcessorNode.a(this.f45860a);
            }
        });
    }

    @Override // androidx.camera.core.processing.z
    public Out transform(b bVar) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        e2.d("DualSurfaceProcessorNode", "DualSurfaceProcessorNode Transform Processor = " + this.f3190a + "\n   primary input = " + bVar.getPrimarySurfaceEdge() + "\n   secondary input = " + bVar.getSecondarySurfaceEdge());
        Iterator<c> it = bVar.getOutConfigs().iterator();
        while (it.hasNext()) {
            e2.d("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f3194e = bVar;
        this.f3193d = new Out();
        p0 primarySurfaceEdge = this.f3194e.getPrimarySurfaceEdge();
        p0 secondarySurfaceEdge = this.f3194e.getSecondarySurfaceEdge();
        for (c cVar : this.f3194e.getOutConfigs()) {
            this.f3193d.put(cVar, f(primarySurfaceEdge, cVar.getPrimaryOutConfig()));
        }
        e(this.f3191b, primarySurfaceEdge, true);
        e(this.f3192c, secondarySurfaceEdge, false);
        d(this.f3191b, this.f3192c, primarySurfaceEdge, secondarySurfaceEdge, this.f3193d);
        return this.f3193d;
    }
}
