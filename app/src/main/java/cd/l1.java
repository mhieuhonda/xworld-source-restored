package cd;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 {

    @NotNull
    public volatile SoftReference<Object> reference = new SoftReference<>(null);

    public final synchronized Object getOrSetWithLock(@NotNull Function0<Object> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Object obj = this.reference.get();
        if (obj != null) {
            return obj;
        }
        Object objInvoke = factory.invoke();
        this.reference = new SoftReference<>(objInvoke);
        return objInvoke;
    }
}
