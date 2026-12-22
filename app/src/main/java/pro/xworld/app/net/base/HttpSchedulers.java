package pro.xworld.app.net.base;

import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class HttpSchedulers {
    private static ExecutorService mExecutorService;

    private static ExecutorService executorService() {
        ExecutorService executorService = mExecutorService;
        if (executorService == null || executorService.isShutdown()) {
            synchronized (HttpSchedulers.class) {
                try {
                    ExecutorService executorService2 = mExecutorService;
                    if (executorService2 == null || executorService2.isShutdown()) {
                        mExecutorService = new ThreadPoolExecutor(5, 5, 60L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mExecutorService;
    }

    public static Scheduler http() {
        return Schedulers.from(executorService());
    }
}
