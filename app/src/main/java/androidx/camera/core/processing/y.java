package androidx.camera.core.processing;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.x1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3337a;

    public y(androidx.camera.core.q qVar) {
        androidx.core.util.i.checkArgument(qVar.getTargets() == 4);
        this.f3337a = qVar.getExecutor();
        qVar.getImageProcessor();
        throw null;
    }

    public static /* synthetic */ Object a(final y yVar, final x1.a aVar, final CallbackToFutureAdapter.a aVar2) {
        yVar.f3337a.execute(new Runnable() { // from class: androidx.camera.core.processing.x
            @Override // java.lang.Runnable
            public final void run() {
                y.b(this.f3333a, aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public static /* synthetic */ void b(y yVar, x1.a aVar, CallbackToFutureAdapter.a aVar2) {
        yVar.getClass();
        throw null;
    }

    public x1.b safeProcess(final x1.a aVar) throws ImageCaptureException {
        try {
            androidx.appcompat.app.d0.a(CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.processing.w
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
                public final Object attachCompleter(CallbackToFutureAdapter.a aVar2) {
                    return y.a(this.f3330a, aVar, aVar2);
                }
            }).get());
            return null;
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
