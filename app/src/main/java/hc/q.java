package hc;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface q extends d, s, t {
    @Override // hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @NotNull
    g getContainingClass();

    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    @NotNull
    /* synthetic */ f1 getVisibility();

    /* synthetic */ boolean isAbstract();

    @Override // hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    /* synthetic */ boolean isFinal();

    /* synthetic */ boolean isStatic();
}
