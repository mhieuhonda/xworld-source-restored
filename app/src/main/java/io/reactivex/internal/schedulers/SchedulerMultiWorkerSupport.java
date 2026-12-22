package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
@Experimental
public interface SchedulerMultiWorkerSupport {

    public interface WorkerCallback {
        void onWorker(int i10, @NonNull Scheduler.Worker worker);
    }

    void createWorkers(int i10, @NonNull WorkerCallback workerCallback);
}
