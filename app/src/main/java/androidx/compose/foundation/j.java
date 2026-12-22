package androidx.compose.foundation;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface j {
    void dismiss();

    boolean isPersistent();

    boolean isVisible();

    void onDispose();

    Object show(@NotNull MutatePriority mutatePriority, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
