package b;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ c f16017Suddo;

    public a(c cVar) {
        this.f16017Suddo = cVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        c cVar = this.f16017Suddo;
        c.Suddo(cVar.f16019Sudif);
        if (cVar.f16018Suddo.size() <= 0) {
            return;
        }
        cVar.f16018Suddo.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        c cVar = this.f16017Suddo;
        c.Suddo(cVar.f16019Sudif);
        if (cVar.f16018Suddo.size() <= 0) {
            return;
        }
        cVar.f16018Suddo.get(0).getClass();
        throw new ClassCastException();
    }
}
