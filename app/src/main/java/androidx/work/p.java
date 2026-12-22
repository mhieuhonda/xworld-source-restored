package androidx.work;

import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    @NonNull
    public static p combine(@NonNull List<p> list) {
        return list.get(0).combineInternal(list);
    }

    @NonNull
    public abstract p combineInternal(@NonNull List<p> list);

    @NonNull
    public abstract l enqueue();

    @NonNull
    public abstract ListenableFuture<List<WorkInfo>> getWorkInfos();

    @NonNull
    public abstract g0 getWorkInfosLiveData();

    @NonNull
    public final p then(@NonNull k kVar) {
        return then(Collections.singletonList(kVar));
    }

    @NonNull
    public abstract p then(@NonNull List<k> list);
}
