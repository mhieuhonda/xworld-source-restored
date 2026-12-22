package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    /* JADX INFO: renamed from: dispatchRawDelta-k-4lQ0M */
    void mo401dispatchRawDeltak4lQ0M(long j10);

    Object drag(@NotNull MutatePriority mutatePriority, @NotNull Function2<? super h, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
