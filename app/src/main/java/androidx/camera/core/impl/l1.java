package androidx.camera.core.impl;

import androidx.camera.core.impl.y2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f2770b = new l1(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListenableFuture f2771a;

    public l1(Object obj) {
        this.f2771a = n2.n.immediateFuture(obj);
    }

    public static /* synthetic */ void a(l1 l1Var, y2.a aVar) {
        l1Var.getClass();
        try {
            aVar.onNewData(l1Var.f2771a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    public static <U> y2 withValue(U u10) {
        return u10 == null ? f2770b : new l1(u10);
    }

    @Override // androidx.camera.core.impl.y2
    public void addObserver(Executor executor, final y2.a aVar) {
        this.f2771a.addListener(new Runnable() { // from class: androidx.camera.core.impl.k1
            @Override // java.lang.Runnable
            public final void run() {
                l1.a(this.f2757a, aVar);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.y2
    public ListenableFuture<Object> fetchData() {
        return this.f2771a;
    }

    @Override // androidx.camera.core.impl.y2
    public void removeObserver(y2.a aVar) {
    }
}
