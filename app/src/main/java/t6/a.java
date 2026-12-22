package t6;

import java.util.concurrent.Executor;
import s6.n;

/* JADX INFO: loaded from: classes3.dex */
public interface a {
    void executeOnBackgroundThread(Runnable runnable);

    n getBackgroundExecutor();

    Executor getMainThreadExecutor();

    void postToMainThread(Runnable runnable);
}
