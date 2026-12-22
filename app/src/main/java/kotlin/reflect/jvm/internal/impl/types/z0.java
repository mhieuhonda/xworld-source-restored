package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface z0 extends uc.l {
    @NotNull
    kotlin.reflect.jvm.internal.impl.builtins.f getBuiltIns();

    /* JADX INFO: renamed from: getDeclarationDescriptor */
    kotlin.reflect.jvm.internal.impl.descriptors.f mo5012getDeclarationDescriptor();

    @NotNull
    List<kotlin.reflect.jvm.internal.impl.descriptors.x0> getParameters();

    @NotNull
    Collection<d0> getSupertypes();

    boolean isDenotable();

    @NotNull
    z0 refine(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar);
}
