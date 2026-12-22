package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface q2 extends n {
    void deactivate();

    @Override // androidx.compose.runtime.n
    /* synthetic */ void dispose();

    @Override // androidx.compose.runtime.n
    /* synthetic */ boolean getHasInvalidations();

    @Override // androidx.compose.runtime.n
    /* synthetic */ boolean isDisposed();

    @Override // androidx.compose.runtime.n
    /* synthetic */ void setContent(@NotNull Function2 function2);

    void setContentWithReuse(@NotNull Function2<? super k, ? super Integer, Unit> function2);
}
