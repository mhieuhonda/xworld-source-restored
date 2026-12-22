package hc;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface u extends d, l {
    @Override // hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @NotNull
    Collection<g> getClasses(@NotNull Function1<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> function1);

    @NotNull
    kotlin.reflect.jvm.internal.impl.name.c getFqName();

    @NotNull
    Collection<u> getSubPackages();

    @Override // hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
