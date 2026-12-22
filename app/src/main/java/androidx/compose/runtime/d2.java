package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d2 extends s1, CoroutineScope {
    Object awaitDispose(@NotNull Function0<Unit> function0, @NotNull kotlin.coroutines.e<?> eVar);

    @Override // androidx.compose.runtime.s1
    /* synthetic */ Object component1();

    @Override // androidx.compose.runtime.s1
    @NotNull
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.s1, androidx.compose.runtime.r3
    /* synthetic */ Object getValue();

    @Override // androidx.compose.runtime.s1, androidx.compose.runtime.snapshots.r
    /* synthetic */ void setValue(Object obj);
}
