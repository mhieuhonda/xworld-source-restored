package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface v {
    void item(Object obj, Object obj2, @NotNull ub.n nVar);

    /* synthetic */ void item(Object obj, ub.n nVar);

    void items(int i10, Function1<? super Integer, ? extends Object> function1, @NotNull Function1<? super Integer, ? extends Object> function12, @NotNull ub.o oVar);

    /* synthetic */ void items(int i10, Function1 function1, ub.o oVar);

    void stickyHeader(Object obj, Object obj2, @NotNull ub.n nVar);
}
