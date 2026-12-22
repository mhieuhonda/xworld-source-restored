package androidx.compose.runtime.saveable;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public interface a {
        void unregister();
    }

    boolean canBeSaved(@NotNull Object obj);

    Object consumeRestored(@NotNull String str);

    @NotNull
    Map<String, List<Object>> performSave();

    @NotNull
    a registerProvider(@NotNull String str, @NotNull Function0<? extends Object> function0);
}
