package androidx.compose.foundation.relocation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    Object bringChildIntoView(@NotNull Function0<z3.h> function0, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    @NotNull
    z3.h calculateRectForParent(@NotNull z3.h hVar);
}
