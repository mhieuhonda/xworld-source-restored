package androidx.camera.core.impl;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface h2 {

    public interface a {
        void onImageAvailable(h2 h2Var);
    }

    androidx.camera.core.z1 acquireLatestImage();

    androidx.camera.core.z1 acquireNextImage();

    void clearOnImageAvailableListener();

    void close();

    int getHeight();

    int getImageFormat();

    int getMaxImages();

    Surface getSurface();

    int getWidth();

    void setOnImageAvailableListener(a aVar, Executor executor);
}
