package fa;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface l {

    public interface a {
        @NotNull
        l create(@NotNull Type type);
    }

    Object adapt(@NotNull k kVar);
}
