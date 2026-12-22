package n4;

import android.os.Build;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    @NotNull
    public static final j createPlatformLocaleDelegate() {
        return Build.VERSION.SDK_INT >= 24 ? new e() : new b();
    }
}
