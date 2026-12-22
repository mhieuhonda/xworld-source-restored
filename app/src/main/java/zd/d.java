package zd;

import java.lang.ref.WeakReference;
import net.mikaelzero.mojito.view.sketch.core.request.j;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView;

/* JADX INFO: loaded from: classes7.dex */
public class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f48172a;

    public d(FunctionCallbackView functionCallbackView) {
        this.f48172a = new WeakReference(functionCallbackView);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.j
    public void onUpdateDownloadProgress(int i10, int i11) {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48172a.get();
        if (functionCallbackView == null) {
            return;
        }
        if (functionCallbackView.getFunctions().m(i10, i11)) {
            functionCallbackView.invalidate();
        }
        j jVar = functionCallbackView.f33761d;
        if (jVar != null) {
            jVar.onUpdateDownloadProgress(i10, i11);
        }
    }
}
