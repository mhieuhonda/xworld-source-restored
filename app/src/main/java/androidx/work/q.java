package androidx.work;

import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    @NonNull
    @Deprecated
    public static q getInstance() {
        k6.j jVar = k6.j.getInstance();
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    public static void initialize(@NonNull Context context, @NonNull a aVar) {
        k6.j.initialize(context, aVar);
    }

    @NonNull
    public final p beginUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull k kVar) {
        return beginUniqueWork(str, existingWorkPolicy, Collections.singletonList(kVar));
    }

    @NonNull
    public abstract p beginUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<k> list);

    @NonNull
    public final p beginWith(@NonNull k kVar) {
        return beginWith(Collections.singletonList(kVar));
    }

    @NonNull
    public abstract p beginWith(@NonNull List<k> list);

    @NonNull
    public abstract l cancelAllWork();

    @NonNull
    public abstract l cancelAllWorkByTag(@NonNull String str);

    @NonNull
    public abstract l cancelUniqueWork(@NonNull String str);

    @NonNull
    public abstract l cancelWorkById(@NonNull UUID uuid);

    @NonNull
    public abstract PendingIntent createCancelPendingIntent(@NonNull UUID uuid);

    @NonNull
    public final l enqueue(@NonNull s sVar) {
        return enqueue(Collections.singletonList(sVar));
    }

    @NonNull
    public abstract l enqueue(@NonNull List<? extends s> list);

    @NonNull
    public abstract l enqueueUniquePeriodicWork(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar);

    @NonNull
    public l enqueueUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull k kVar) {
        return enqueueUniqueWork(str, existingWorkPolicy, Collections.singletonList(kVar));
    }

    @NonNull
    public abstract l enqueueUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<k> list);

    @NonNull
    public abstract ListenableFuture<Long> getLastCancelAllTimeMillis();

    @NonNull
    public abstract g0 getLastCancelAllTimeMillisLiveData();

    @NonNull
    public abstract ListenableFuture<WorkInfo> getWorkInfoById(@NonNull UUID uuid);

    @NonNull
    public abstract g0 getWorkInfoByIdLiveData(@NonNull UUID uuid);

    @NonNull
    public abstract ListenableFuture<List<WorkInfo>> getWorkInfos(@NonNull r rVar);

    @NonNull
    public abstract ListenableFuture<List<WorkInfo>> getWorkInfosByTag(@NonNull String str);

    @NonNull
    public abstract g0 getWorkInfosByTagLiveData(@NonNull String str);

    @NonNull
    public abstract ListenableFuture<List<WorkInfo>> getWorkInfosForUniqueWork(@NonNull String str);

    @NonNull
    public abstract g0 getWorkInfosForUniqueWorkLiveData(@NonNull String str);

    @NonNull
    public abstract g0 getWorkInfosLiveData(@NonNull r rVar);

    @NonNull
    public abstract l pruneWork();

    @NonNull
    public static q getInstance(@NonNull Context context) {
        return k6.j.getInstance(context);
    }
}
