package s6;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes3.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f45529g = androidx.work.j.tagWithPrefix("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.a f45530a = androidx.work.impl.utils.futures.a.create();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f45531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r6.r f45532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListenableWorker f45533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.f f45534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t6.a f45535f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.a f45536a;

        public a(androidx.work.impl.utils.futures.a aVar) {
            this.f45536a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45536a.setFuture(s.this.f45533d.getForegroundInfoAsync());
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.a f45538a;

        public b(androidx.work.impl.utils.futures.a aVar) {
            this.f45538a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.work.e eVar = (androidx.work.e) this.f45538a.get();
                if (eVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", s.this.f45532c.workerClassName));
                }
                androidx.work.j.get().debug(s.f45529g, String.format("Updating notification for %s", s.this.f45532c.workerClassName), new Throwable[0]);
                s.this.f45533d.setRunInForeground(true);
                s sVar = s.this;
                sVar.f45530a.setFuture(sVar.f45534e.setForegroundAsync(sVar.f45531b, sVar.f45533d.getId(), eVar));
            } catch (Throwable th2) {
                s.this.f45530a.setException(th2);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public s(@NonNull Context context, @NonNull r6.r rVar, @NonNull ListenableWorker listenableWorker, @NonNull androidx.work.f fVar, @NonNull t6.a aVar) {
        this.f45531b = context;
        this.f45532c = rVar;
        this.f45533d = listenableWorker;
        this.f45534e = fVar;
        this.f45535f = aVar;
    }

    @NonNull
    public ListenableFuture<Void> getFuture() {
        return this.f45530a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f45532c.expedited || androidx.core.os.a.isAtLeastS()) {
            this.f45530a.set(null);
            return;
        }
        androidx.work.impl.utils.futures.a aVarCreate = androidx.work.impl.utils.futures.a.create();
        this.f45535f.getMainThreadExecutor().execute(new a(aVarCreate));
        aVarCreate.addListener(new b(aVarCreate), this.f45535f.getMainThreadExecutor());
    }
}
