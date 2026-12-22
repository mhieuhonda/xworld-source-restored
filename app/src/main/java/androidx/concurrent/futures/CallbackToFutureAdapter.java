package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CallbackToFutureAdapter {

    public static final class FutureGarbageCollectedException extends Throwable {
        public FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f10884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f10885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.concurrent.futures.b f10886c = androidx.concurrent.futures.b.create();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10887d;

        public void a() {
            this.f10884a = null;
            this.f10885b = null;
            this.f10886c.set(null);
        }

        public void addCancellationListener(@NonNull Runnable runnable, @NonNull Executor executor) {
            androidx.concurrent.futures.b bVar = this.f10886c;
            if (bVar != null) {
                bVar.addListener(runnable, executor);
            }
        }

        public final void b() {
            this.f10884a = null;
            this.f10885b = null;
            this.f10886c = null;
        }

        public void finalize() {
            androidx.concurrent.futures.b bVar;
            c cVar = this.f10885b;
            if (cVar != null && !cVar.isDone()) {
                cVar.c(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f10884a));
            }
            if (this.f10887d || (bVar = this.f10886c) == null) {
                return;
            }
            bVar.set(null);
        }

        public boolean set(Object obj) {
            this.f10887d = true;
            c cVar = this.f10885b;
            boolean z10 = cVar != null && cVar.b(obj);
            if (z10) {
                b();
            }
            return z10;
        }

        public boolean setCancelled() {
            this.f10887d = true;
            c cVar = this.f10885b;
            boolean z10 = cVar != null && cVar.a(true);
            if (z10) {
                b();
            }
            return z10;
        }

        public boolean setException(@NonNull Throwable th2) {
            this.f10887d = true;
            c cVar = this.f10885b;
            boolean z10 = cVar != null && cVar.c(th2);
            if (z10) {
                b();
            }
            return z10;
        }
    }

    public interface b {
        Object attachCompleter(@NonNull a aVar) throws Exception;
    }

    public static final class c implements ListenableFuture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f10888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractResolvableFuture f10889b = new a();

        public class a extends AbstractResolvableFuture {
            public a() {
            }

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            public String pendingToString() {
                a aVar = (a) c.this.f10888a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f10884a + "]";
            }
        }

        public c(a aVar) {
            this.f10888a = new WeakReference(aVar);
        }

        public boolean a(boolean z10) {
            return this.f10889b.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f10889b.addListener(runnable, executor);
        }

        public boolean b(Object obj) {
            return this.f10889b.set(obj);
        }

        public boolean c(Throwable th2) {
            return this.f10889b.setException(th2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a aVar = (a) this.f10888a.get();
            boolean zCancel = this.f10889b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() throws ExecutionException, InterruptedException {
            return this.f10889b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f10889b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f10889b.isDone();
        }

        public String toString() {
            return this.f10889b.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f10889b.get(j10, timeUnit);
        }
    }

    @NonNull
    public static <T> ListenableFuture<T> getFuture(@NonNull b bVar) {
        a aVar = new a();
        c cVar = new c(aVar);
        aVar.f10885b = cVar;
        aVar.f10884a = bVar.getClass();
        try {
            Object objAttachCompleter = bVar.attachCompleter(aVar);
            if (objAttachCompleter == null) {
                return cVar;
            }
            aVar.f10884a = objAttachCompleter;
            return cVar;
        } catch (Exception e10) {
            cVar.c(e10);
            return cVar;
        }
    }
}
