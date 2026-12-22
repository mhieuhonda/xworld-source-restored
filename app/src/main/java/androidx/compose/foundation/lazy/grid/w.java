package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface w {
    void item(Object obj, Function1<? super p, b> function1, Object obj2, @NotNull ub.n nVar);

    void items(int i10, Function1<? super Integer, ? extends Object> function1, Function2<? super p, ? super Integer, b> function2, @NotNull Function1<? super Integer, ? extends Object> function12, @NotNull ub.o oVar);
}
