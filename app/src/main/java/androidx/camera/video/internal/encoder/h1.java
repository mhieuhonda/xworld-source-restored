package androidx.camera.video.internal.encoder;

import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface h1 {
    boolean cancel();

    ByteBuffer getByteBuffer();

    ListenableFuture<Void> getTerminationFuture();

    void setEndOfStream(boolean z10);

    void setPresentationTimeUs(long j10);

    boolean submit();
}
