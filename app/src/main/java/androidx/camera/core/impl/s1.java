package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class s1 {

    public class a implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CallbackToFutureAdapter.a f2865b;

        public a(boolean z10, CallbackToFutureAdapter.a aVar) {
            this.f2864a = z10;
            this.f2865b = aVar;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.f2865b.setException(th2);
            } else {
                this.f2865b.set(Collections.EMPTY_LIST);
            }
        }

        @Override // n2.c
        public void onSuccess(List<Surface> list) {
            androidx.core.util.i.checkNotNull(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f2864a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f2865b.set(arrayList);
        }
    }

    public static /* synthetic */ Object a(final ListenableFuture listenableFuture, Executor executor, boolean z10, Collection collection, CallbackToFutureAdapter.a aVar) {
        aVar.addCancellationListener(new Runnable() { // from class: androidx.camera.core.impl.r1
            @Override // java.lang.Runnable
            public final void run() {
                listenableFuture.cancel(true);
            }
        }, executor);
        n2.n.addCallback(listenableFuture, new a(z10, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    public static void decrementAll(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().decrementUseCount();
        }
    }

    public static void incrementAll(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).incrementUseCount();
                i10++;
            } catch (DeferrableSurface.SurfaceClosedException e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).decrementUseCount();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    public static ListenableFuture<List<Surface>> surfaceListWithTimeout(final Collection<DeferrableSurface> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(n2.n.nonCancellationPropagating(it.next().getSurface()));
        }
        final ListenableFuture listenableFutureMakeTimeoutFuture = n2.n.makeTimeoutFuture(j10, scheduledExecutorService, n2.n.successfulAsList(arrayList));
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.impl.q1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return s1.a(listenableFutureMakeTimeoutFuture, executor, z10, collection, aVar);
            }
        });
    }

    public static boolean tryIncrementAll(List<DeferrableSurface> list) {
        try {
            incrementAll(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}
