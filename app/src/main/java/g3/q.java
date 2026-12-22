package g3;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.core.util.e f25065a;

    public static /* synthetic */ Object a(q qVar, Object obj, CallbackToFutureAdapter.a aVar) {
        androidx.core.util.e eVar = qVar.f25065a;
        if (eVar != null) {
            CallbackToFutureAdapter.a aVar2 = (CallbackToFutureAdapter.a) eVar.first;
            Objects.requireNonNull(aVar2);
            aVar2.setCancelled();
        }
        qVar.f25065a = new androidx.core.util.e(aVar, obj);
        return "PendingValue " + obj;
    }

    public void b(v1.a aVar) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        androidx.core.util.e eVar = this.f25065a;
        if (eVar != null) {
            ListenableFuture listenableFuture = (ListenableFuture) aVar.apply(eVar.second);
            CallbackToFutureAdapter.a aVar2 = (CallbackToFutureAdapter.a) this.f25065a.first;
            Objects.requireNonNull(aVar2);
            n2.n.propagate(listenableFuture, aVar2);
            this.f25065a = null;
        }
    }

    public ListenableFuture c(final Object obj) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: g3.p
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return q.a(this.f25059a, obj, aVar);
            }
        });
    }
}
