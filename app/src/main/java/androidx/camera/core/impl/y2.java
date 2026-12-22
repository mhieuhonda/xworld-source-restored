package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface y2 {

    public interface a {
        void onError(Throwable th2);

        void onNewData(Object obj);
    }

    void addObserver(Executor executor, a aVar);

    ListenableFuture<Object> fetchData();

    void removeObserver(a aVar);
}
