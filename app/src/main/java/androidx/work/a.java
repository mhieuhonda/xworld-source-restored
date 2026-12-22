package androidx.work;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @SuppressLint({"MinMaxConstant"})
    public static final int MIN_SCHEDULER_LIMIT = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f15740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f15741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f15742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f15743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f15744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f15748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f15749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15750k;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0236a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f15751a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f15752b;

        public ThreadFactoryC0236a(boolean z10) {
            this.f15752b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f15752b ? "WM.task-" : "androidx.work-") + this.f15751a.incrementAndGet());
        }
    }

    public a(b bVar) {
        Executor executor = bVar.f15754a;
        if (executor == null) {
            this.f15740a = a(false);
        } else {
            this.f15740a = executor;
        }
        Executor executor2 = bVar.f15757d;
        if (executor2 == null) {
            this.f15750k = true;
            this.f15741b = a(true);
        } else {
            this.f15750k = false;
            this.f15741b = executor2;
        }
        t tVar = bVar.f15755b;
        if (tVar == null) {
            this.f15742c = t.getDefaultWorkerFactory();
        } else {
            this.f15742c = tVar;
        }
        i iVar = bVar.f15756c;
        if (iVar == null) {
            this.f15743d = i.getDefaultInputMergerFactory();
        } else {
            this.f15743d = iVar;
        }
        o oVar = bVar.f15758e;
        if (oVar == null) {
            this.f15744e = new k6.a();
        } else {
            this.f15744e = oVar;
        }
        this.f15746g = bVar.f15760g;
        this.f15747h = bVar.f15761h;
        this.f15748i = bVar.f15762i;
        this.f15749j = bVar.f15763j;
        this.f15745f = bVar.f15759f;
    }

    public final Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    public final ThreadFactory b(boolean z10) {
        return new ThreadFactoryC0236a(z10);
    }

    public String getDefaultProcessName() {
        return this.f15745f;
    }

    public g getExceptionHandler() {
        return null;
    }

    @NonNull
    public Executor getExecutor() {
        return this.f15740a;
    }

    @NonNull
    public i getInputMergerFactory() {
        return this.f15743d;
    }

    public int getMaxJobSchedulerId() {
        return this.f15748i;
    }

    public int getMaxSchedulerLimit() {
        return Build.VERSION.SDK_INT == 23 ? this.f15749j / 2 : this.f15749j;
    }

    public int getMinJobSchedulerId() {
        return this.f15747h;
    }

    public int getMinimumLoggingLevel() {
        return this.f15746g;
    }

    @NonNull
    public o getRunnableScheduler() {
        return this.f15744e;
    }

    @NonNull
    public Executor getTaskExecutor() {
        return this.f15741b;
    }

    @NonNull
    public t getWorkerFactory() {
        return this.f15742c;
    }

    public boolean isUsingDefaultTaskExecutor() {
        return this.f15750k;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Executor f15754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public t f15755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i f15756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Executor f15757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o f15758e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f15759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15760g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f15761h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15762i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15763j;

        public b() {
            this.f15760g = 4;
            this.f15761h = 0;
            this.f15762i = Integer.MAX_VALUE;
            this.f15763j = 20;
        }

        @NonNull
        public a build() {
            return new a(this);
        }

        @NonNull
        public b setDefaultProcessName(@NonNull String str) {
            this.f15759f = str;
            return this;
        }

        @NonNull
        public b setExecutor(@NonNull Executor executor) {
            this.f15754a = executor;
            return this;
        }

        @NonNull
        public b setInitializationExceptionHandler(@NonNull g gVar) {
            return this;
        }

        @NonNull
        public b setInputMergerFactory(@NonNull i iVar) {
            this.f15756c = iVar;
            return this;
        }

        @NonNull
        public b setJobSchedulerJobIdRange(int i10, int i11) {
            if (i11 - i10 < 1000) {
                throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
            }
            this.f15761h = i10;
            this.f15762i = i11;
            return this;
        }

        @NonNull
        public b setMaxSchedulerLimit(int i10) {
            if (i10 < 20) {
                throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
            }
            this.f15763j = Math.min(i10, 50);
            return this;
        }

        @NonNull
        public b setMinimumLoggingLevel(int i10) {
            this.f15760g = i10;
            return this;
        }

        @NonNull
        public b setRunnableScheduler(@NonNull o oVar) {
            this.f15758e = oVar;
            return this;
        }

        @NonNull
        public b setTaskExecutor(@NonNull Executor executor) {
            this.f15757d = executor;
            return this;
        }

        @NonNull
        public b setWorkerFactory(@NonNull t tVar) {
            this.f15755b = tVar;
            return this;
        }

        public b(@NonNull a aVar) {
            this.f15754a = aVar.f15740a;
            this.f15755b = aVar.f15742c;
            this.f15756c = aVar.f15743d;
            this.f15757d = aVar.f15741b;
            this.f15760g = aVar.f15746g;
            this.f15761h = aVar.f15747h;
            this.f15762i = aVar.f15748i;
            this.f15763j = aVar.f15749j;
            this.f15758e = aVar.f15744e;
            this.f15759f = aVar.f15745f;
        }
    }
}
