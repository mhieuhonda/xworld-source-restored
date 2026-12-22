package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface i0 extends g0 {
    void collectPackageFragments(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull Collection<f0> collection);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g0
    @NotNull
    /* synthetic */ List getPackageFragments(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g0
    @NotNull
    /* synthetic */ Collection getSubPackagesOf(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull Function1 function1);

    boolean isEmpty(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);
}
