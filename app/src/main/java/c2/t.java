package c2;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.e1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import c2.t;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f16402b = DesugarCollections.synchronizedList(new ArrayList());

    public static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListenableFuture f16403a = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: c2.s
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return t.a.a(this.f16400a, aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CallbackToFutureAdapter.a f16404b;

        public static /* synthetic */ Object a(a aVar, CallbackToFutureAdapter.a aVar2) {
            aVar.f16404b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        public final void b() {
            CallbackToFutureAdapter.a aVar = this.f16404b;
            if (aVar != null) {
                aVar.set(null);
                this.f16404b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            b();
        }
    }

    public t(boolean z10) {
        this.f16401a = z10;
    }

    public static /* synthetic */ void a(t tVar, a aVar, ListenableFuture listenableFuture) {
        tVar.getClass();
        Objects.toString(aVar);
        tVar.toString();
        tVar.f16402b.remove(listenableFuture);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    public final CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final ListenableFuture listenableFuture = aVar.f16403a;
        this.f16402b.add(listenableFuture);
        toString();
        listenableFuture.addListener(new Runnable() { // from class: c2.q
            @Override // java.lang.Runnable
            public final void run() {
                t.a(this.f16397a, aVar, listenableFuture);
            }
        }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        return aVar;
    }

    public CameraCaptureSession.CaptureCallback createMonitorListener(CameraCaptureSession.CaptureCallback captureCallback) {
        return shouldMonitorRequest() ? e1.createComboCallback(c(), captureCallback) : captureCallback;
    }

    public ListenableFuture<Void> getRequestsProcessedFuture() {
        return this.f16402b.isEmpty() ? n2.n.immediateFuture(null) : n2.n.nonCancellationPropagating(n2.n.transform(n2.n.successfulAsList(new ArrayList(this.f16402b)), new v1.a() { // from class: c2.r
            @Override // v1.a
            public final Object apply(Object obj) {
                return t.b((List) obj);
            }
        }, androidx.camera.core.impl.utils.executor.c.directExecutor()));
    }

    public boolean shouldMonitorRequest() {
        return this.f16401a;
    }

    public void stop() {
        LinkedList linkedList = new LinkedList(this.f16402b);
        while (!linkedList.isEmpty()) {
            ListenableFuture listenableFuture = (ListenableFuture) linkedList.poll();
            Objects.requireNonNull(listenableFuture);
            listenableFuture.cancel(true);
        }
    }
}
