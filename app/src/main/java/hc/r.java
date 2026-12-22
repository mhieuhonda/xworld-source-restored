package hc;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface r extends q, z {
    @Override // hc.q, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    b getAnnotationParameterDefaultValue();

    @Override // hc.q, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @Override // hc.q
    @NotNull
    /* synthetic */ g getContainingClass();

    boolean getHasAnnotationParameterDefaultValue();

    @Override // hc.q, hc.t
    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    @NotNull
    x getReturnType();

    @Override // hc.z
    @NotNull
    /* synthetic */ List getTypeParameters();

    @NotNull
    List<b0> getValueParameters();

    @Override // hc.q, hc.s
    @NotNull
    /* synthetic */ f1 getVisibility();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isAbstract();

    @Override // hc.q, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isFinal();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isStatic();
}
