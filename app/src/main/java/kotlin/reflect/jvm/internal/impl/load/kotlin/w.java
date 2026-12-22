package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface w {
    @NotNull
    d0 commonSupertype(@NotNull Collection<d0> collection);

    String getPredefinedFullInternalNameForClass(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    String getPredefinedInternalNameForClass(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    Object getPredefinedTypeForClass(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    d0 preprocessType(@NotNull d0 d0Var);

    void processErrorType(@NotNull d0 d0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);
}
