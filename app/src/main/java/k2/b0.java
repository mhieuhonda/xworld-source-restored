package k2;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b0 {
    void lockFlashMode();

    ListenableFuture<Void> submitStillCaptureRequests(List<androidx.camera.core.impl.g1> list);

    void unlockFlashMode();
}
