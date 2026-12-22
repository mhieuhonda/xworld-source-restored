package androidx.compose.foundation;

import android.view.Surface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s0 {
    void onChanged(@NotNull Surface surface, @NotNull ub.n nVar);

    void onDestroyed(@NotNull Surface surface, @NotNull Function1<? super Surface, Unit> function1);
}
