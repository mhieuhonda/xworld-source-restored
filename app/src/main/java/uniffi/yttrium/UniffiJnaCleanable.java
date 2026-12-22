package uniffi.yttrium;

import com.sun.jna.internal.Cleaner;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.UniffiCleaner;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/UniffiJnaCleanable;", "Luniffi/yttrium/UniffiCleaner$Cleanable;", "cleanable", "Lcom/sun/jna/internal/Cleaner$Cleanable;", "(Lcom/sun/jna/internal/Cleaner$Cleanable;)V", "clean", "", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class UniffiJnaCleanable implements UniffiCleaner.Cleanable {

    @NotNull
    private final Cleaner.Cleanable cleanable;

    public UniffiJnaCleanable(@NotNull Cleaner.Cleanable cleanable) {
        Intrinsics.checkNotNullParameter(cleanable, "cleanable");
        this.cleanable = cleanable;
    }

    @Override // uniffi.yttrium.UniffiCleaner.Cleanable
    public void clean() {
        this.cleanable.clean();
    }
}
