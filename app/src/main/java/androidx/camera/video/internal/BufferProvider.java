package androidx.camera.video.internal;

import androidx.camera.core.impl.y2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface BufferProvider extends y2 {

    public enum State {
        ACTIVE,
        INACTIVE
    }

    ListenableFuture<Object> acquireBuffer();

    @Override // androidx.camera.core.impl.y2
    /* synthetic */ void addObserver(Executor executor, y2.a aVar);

    @Override // androidx.camera.core.impl.y2
    /* synthetic */ ListenableFuture fetchData();

    @Override // androidx.camera.core.impl.y2
    /* synthetic */ void removeObserver(y2.a aVar);
}
