package kotlinx.coroutines.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a$\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {o5.a.GPS_DIRECTION_TRUE, "Lkotlin/coroutines/e;", "completion", "probeCoroutineCreated", "(Lkotlin/coroutines/e;)Lkotlin/coroutines/e;", "", "probeCoroutineResumed", "(Lkotlin/coroutines/e;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProbesSupportKt {
    @NotNull
    public static final <T> kotlin.coroutines.e<T> probeCoroutineCreated(@NotNull kotlin.coroutines.e<? super T> eVar) {
        return pb.f.probeCoroutineCreated(eVar);
    }

    public static final <T> void probeCoroutineResumed(@NotNull kotlin.coroutines.e<? super T> eVar) {
        pb.f.probeCoroutineResumed(eVar);
    }
}
