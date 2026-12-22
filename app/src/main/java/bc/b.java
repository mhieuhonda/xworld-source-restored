package bc;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    kotlin.reflect.jvm.internal.impl.descriptors.d createClass(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar);

    @NotNull
    Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> getAllContributedClassesIfPossible(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    boolean shouldCreateClass(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull f fVar);
}
