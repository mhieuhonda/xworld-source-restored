package androidx.compose.foundation;

import android.view.Surface;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface r0 extends s0, CoroutineScope {
    @Override // androidx.compose.foundation.s0
    /* synthetic */ void onChanged(@NotNull Surface surface, @NotNull ub.n nVar);

    @Override // androidx.compose.foundation.s0
    /* synthetic */ void onDestroyed(@NotNull Surface surface, @NotNull Function1 function1);
}
