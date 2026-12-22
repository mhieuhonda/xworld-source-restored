package androidx.camera.video.internal.encoder;

import android.view.Surface;
import androidx.camera.core.impl.y2;
import androidx.camera.video.internal.BufferProvider;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    public static final long NO_TIMESTAMP = -1;

    public interface a extends b, BufferProvider {
        /* synthetic */ ListenableFuture acquireBuffer();

        /* synthetic */ void addObserver(Executor executor, y2.a aVar);

        /* synthetic */ ListenableFuture fetchData();

        /* synthetic */ void removeObserver(y2.a aVar);
    }

    public interface b {
    }

    public interface c extends b {

        public interface a {
            void onSurfaceUpdate(Surface surface);
        }

        void setOnSurfaceUpdateListener(Executor executor, a aVar);
    }

    int getConfiguredBitrate();

    f1 getEncoderInfo();

    b getInput();

    ListenableFuture<Void> getReleasedFuture();

    void pause();

    void release();

    void requestKeyFrame();

    void setEncoderCallback(n nVar, Executor executor);

    void start();

    void stop();

    void stop(long j10);
}
