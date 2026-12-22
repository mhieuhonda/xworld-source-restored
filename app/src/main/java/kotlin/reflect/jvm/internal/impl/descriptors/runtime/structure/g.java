package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.AnnotatedElement;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface g extends hc.d {
    @Override // hc.d
    /* synthetic */ hc.a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    d findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @Override // hc.d
    @NotNull
    List<d> getAnnotations();

    AnnotatedElement getElement();

    @Override // hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
