package um;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f46815a = Executors.newCachedThreadPool();

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() { // from class: um.d
            @Override // java.lang.Runnable
            public final void run() {
                f.e(f.f46815a);
            }
        }));
    }

    public static /* synthetic */ void a(CompletableFuture completableFuture, Callable callable) {
        try {
            completableFuture.complete(callable.call());
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
    }

    public static int d() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static ScheduledExecutorService defaultExecutorService() {
        final ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(d());
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() { // from class: um.e
            @Override // java.lang.Runnable
            public final void run() {
                f.e(scheduledExecutorServiceNewScheduledThreadPool);
            }
        }));
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static void e(ExecutorService executorService) {
        executorService.shutdown();
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (executorService.awaitTermination(60L, timeUnit)) {
                return;
            }
            executorService.shutdownNow();
            if (executorService.awaitTermination(60L, timeUnit)) {
                return;
            }
            System.err.println("Thread pool did not terminate");
        } catch (InterruptedException unused) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public static <T> CompletableFuture<T> run(final Callable<T> callable) {
        final CompletableFuture<T> completableFutureA = kotlinx.coroutines.future.k.a();
        CompletableFuture.runAsync(new Runnable() { // from class: um.c
            @Override // java.lang.Runnable
            public final void run() {
                f.a(completableFutureA, callable);
            }
        }, f46815a);
        return completableFutureA;
    }
}
