package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {
    public abstract Object yield(Object obj, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    public final Object yieldAll(@NotNull Iterable<Object> iterable, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objYieldAll;
        return (!((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) && (objYieldAll = yieldAll(iterable.iterator(), eVar)) == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) ? objYieldAll : Unit.INSTANCE;
    }

    public abstract Object yieldAll(@NotNull Iterator<Object> it, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    public final Object yieldAll(@NotNull Sequence<Object> sequence, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objYieldAll = yieldAll(sequence.iterator(), eVar);
        return objYieldAll == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objYieldAll : Unit.INSTANCE;
    }
}
