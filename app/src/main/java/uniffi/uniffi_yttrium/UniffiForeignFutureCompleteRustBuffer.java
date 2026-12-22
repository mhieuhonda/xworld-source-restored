package uniffi.uniffi_yttrium;

import com.sun.jna.Callback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uniffi.uniffi_yttrium.UniffiForeignFutureStructRustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Luniffi/uniffi_yttrium/UniffiForeignFutureCompleteRustBuffer;", "Lcom/sun/jna/Callback;", Callback.METHOD_NAME, "", "callbackData", "", "result", "Luniffi/uniffi_yttrium/UniffiForeignFutureStructRustBuffer$UniffiByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface UniffiForeignFutureCompleteRustBuffer extends Callback {
    void callback(long callbackData, @NotNull UniffiForeignFutureStructRustBuffer.UniffiByValue result);
}
