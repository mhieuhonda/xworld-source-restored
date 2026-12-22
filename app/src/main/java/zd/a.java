package zd;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import net.mikaelzero.mojito.view.sketch.core.request.CancelCause;
import net.mikaelzero.mojito.view.sketch.core.request.ErrorCause;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView;

/* JADX INFO: loaded from: classes7.dex */
public class a implements net.mikaelzero.mojito.view.sketch.core.request.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f48169a;

    public a(FunctionCallbackView functionCallbackView) {
        this.f48169a = new WeakReference(functionCallbackView);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.d, net.mikaelzero.mojito.view.sketch.core.request.r
    public void onCanceled(@NonNull CancelCause cancelCause) {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48169a.get();
        if (functionCallbackView == null) {
            return;
        }
        if (functionCallbackView.getFunctions().c(cancelCause)) {
            functionCallbackView.invalidate();
        }
        net.mikaelzero.mojito.view.sketch.core.request.d dVar = functionCallbackView.f33760c;
        if (dVar != null) {
            dVar.onCanceled(cancelCause);
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.d
    public void onCompleted(@NonNull Drawable drawable, @NonNull ImageFrom imageFrom, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar) {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48169a.get();
        if (functionCallbackView == null) {
            return;
        }
        if (functionCallbackView.getFunctions().d(drawable, imageFrom, gVar)) {
            functionCallbackView.invalidate();
        }
        net.mikaelzero.mojito.view.sketch.core.request.d dVar = functionCallbackView.f33760c;
        if (dVar != null) {
            dVar.onCompleted(drawable, imageFrom, gVar);
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.d, net.mikaelzero.mojito.view.sketch.core.request.r
    public void onError(@NonNull ErrorCause errorCause) {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48169a.get();
        if (functionCallbackView == null) {
            return;
        }
        if (functionCallbackView.getFunctions().e(errorCause)) {
            functionCallbackView.invalidate();
        }
        net.mikaelzero.mojito.view.sketch.core.request.d dVar = functionCallbackView.f33760c;
        if (dVar != null) {
            dVar.onError(errorCause);
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.d, net.mikaelzero.mojito.view.sketch.core.request.r
    public void onStarted() {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48169a.get();
        if (functionCallbackView == null) {
            return;
        }
        if (functionCallbackView.getFunctions().f()) {
            functionCallbackView.invalidate();
        }
        net.mikaelzero.mojito.view.sketch.core.request.d dVar = functionCallbackView.f33760c;
        if (dVar != null) {
            dVar.onStarted();
        }
    }
}
