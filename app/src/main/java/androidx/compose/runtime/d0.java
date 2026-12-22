package androidx.compose.runtime;

import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d0 extends n {
    void abandonChanges();

    void applyChanges();

    void applyLateChanges();

    void changesApplied();

    void composeContent(@NotNull Function2<? super k, ? super Integer, Unit> function2);

    <R> R delegateInvalidations(d0 d0Var, int i10, @NotNull Function0<? extends R> function0);

    @Override // androidx.compose.runtime.n
    /* synthetic */ void dispose();

    void disposeUnusedMovableContent(@NotNull h1 h1Var);

    @Override // androidx.compose.runtime.n
    /* synthetic */ boolean getHasInvalidations();

    boolean getHasPendingChanges();

    void insertMovableContent(@NotNull List<Pair<i1, i1>> list);

    void invalidateAll();

    boolean isComposing();

    @Override // androidx.compose.runtime.n
    /* synthetic */ boolean isDisposed();

    boolean observesAnyOf(@NotNull Set<? extends Object> set);

    void prepareCompose(@NotNull Function0<Unit> function0);

    boolean recompose();

    void recordModificationsOf(@NotNull Set<? extends Object> set);

    void recordReadOf(@NotNull Object obj);

    void recordWriteOf(@NotNull Object obj);

    @Override // androidx.compose.runtime.n
    /* synthetic */ void setContent(@NotNull Function2 function2);

    void verifyConsistent();
}
