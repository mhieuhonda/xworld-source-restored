package kotlinx.coroutines.debug.internal;

import androidx.constraintlayout.core.motion.utils.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/coroutines/e;", x.a.S_FRAME, "", "probeCoroutineResumed", "(Lkotlin/coroutines/e;)V", "probeCoroutineSuspended", o5.a.GPS_DIRECTION_TRUE, "completion", "probeCoroutineCreated", "(Lkotlin/coroutines/e;)Lkotlin/coroutines/e;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DebugProbesKt {
    @NotNull
    public static final <T> kotlin.coroutines.e<T> probeCoroutineCreated(@NotNull kotlin.coroutines.e<? super T> eVar) {
        return DebugProbesImpl.INSTANCE.probeCoroutineCreated$kotlinx_coroutines_core(eVar);
    }

    public static final void probeCoroutineResumed(@NotNull kotlin.coroutines.e<?> eVar) {
        DebugProbesImpl.INSTANCE.probeCoroutineResumed$kotlinx_coroutines_core(eVar);
    }

    public static final void probeCoroutineSuspended(@NotNull kotlin.coroutines.e<?> eVar) {
        DebugProbesImpl.INSTANCE.probeCoroutineSuspended$kotlinx_coroutines_core(eVar);
    }
}
