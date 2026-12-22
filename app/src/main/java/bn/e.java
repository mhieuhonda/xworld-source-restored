package bn;

import android.content.ComponentName;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class e extends w1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f16332a;

    public e(f fVar) {
        this.f16332a = new WeakReference(fVar);
    }

    @Override // w1.g
    public void onCustomTabsServiceConnected(ComponentName componentName, w1.d dVar) {
        f fVar = (f) this.f16332a.get();
        if (fVar != null) {
            fVar.onServiceConnected(dVar);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        f fVar = (f) this.f16332a.get();
        if (fVar != null) {
            fVar.onServiceDisconnected();
        }
    }
}
