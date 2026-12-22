package k2;

import com.google.common.util.concurrent.ListenableFuture;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    @NotNull
    ListenableFuture<Void> invokePostCapture();

    @NotNull
    ListenableFuture<Void> invokePreCapture();
}
