package androidx.window.layout;

import android.app.Activity;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface v {
    void registerLayoutChangeCallback(@NotNull Activity activity, @NotNull Executor executor, @NotNull androidx.core.util.b bVar);

    void unregisterLayoutChangeCallback(@NotNull androidx.core.util.b bVar);
}
