package net.mikaelzero.mojito.view.sketch.core.viewfun;

import ae.d;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.f;
import net.mikaelzero.mojito.view.sketch.core.request.y;
import zd.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FunctionPropertyView extends FunctionCallbackView {
    public FunctionPropertyView(@NonNull Context context) {
        super(context);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public abstract /* synthetic */ f displayAssetImage(@NonNull String str);

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public abstract /* synthetic */ f displayContentImage(@NonNull String str);

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public abstract /* synthetic */ f displayImage(@NonNull String str);

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public abstract /* synthetic */ f displayResourceImage(int i10);

    public d getZoomer() {
        if (getFunctions().f48179b != null) {
            return getFunctions().f48179b.getZoomer();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public boolean isZoomEnabled() {
        return getFunctions().f48179b != null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView, nd.f
    public abstract /* synthetic */ boolean redisplay(y yVar);

    public void setZoomEnabled(boolean z10) {
        if (z10 == isZoomEnabled()) {
            return;
        }
        if (!z10) {
            getFunctions().f48179b.a("setZoomEnabled");
            getFunctions().f48179b = null;
        } else {
            b bVar = new b(this);
            bVar.onDrawableChanged("setZoomEnabled", null, getDrawable());
            getFunctions().f48179b = bVar;
        }
    }

    public FunctionPropertyView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FunctionPropertyView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
