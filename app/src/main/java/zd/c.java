package zd;

import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView;

/* JADX INFO: loaded from: classes7.dex */
public class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f48171a;

    public c(FunctionCallbackView functionCallbackView) {
        this.f48171a = new WeakReference(functionCallbackView);
    }

    public boolean a() {
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48171a.get();
        return (functionCallbackView == null || functionCallbackView.f33758a == null) ? false : true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        View.OnClickListener onClickListener;
        FunctionCallbackView functionCallbackView = (FunctionCallbackView) this.f48171a.get();
        if (functionCallbackView == null || (onClickListener = functionCallbackView.f33758a) == null) {
            return;
        }
        onClickListener.onClick(view);
    }
}
