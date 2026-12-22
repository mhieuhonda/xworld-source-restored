package l0;

import java.util.ArrayList;
import okhttp3.Call;
import tech.sud.gip.core.network.detection.INetworkDetectionFuture;

/* JADX INFO: loaded from: classes.dex */
public final class e implements INetworkDetectionFuture {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ j f32805Suddo;

    public e(j jVar) {
        this.f32805Suddo = jVar;
    }

    @Override // tech.sud.gip.core.network.detection.INetworkDetectionFuture
    public final void cancel() {
        j jVar = this.f32805Suddo;
        if (jVar.Sudint) {
            return;
        }
        jVar.Sudint = true;
        jVar.f32817Suddo = null;
        jVar.f32818Sudif = null;
        ArrayList arrayList = jVar.Sudcase;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            po.a aVar = (po.a) obj;
            Call call = aVar.f37762Suddo;
            if (call != null && !call.isExecuted()) {
                aVar.f37762Suddo.cancel();
            }
        }
    }

    @Override // tech.sud.gip.core.network.detection.INetworkDetectionFuture
    public final boolean isCanceled() {
        return this.f32805Suddo.Sudint;
    }
}
