package hc;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface n extends q {
    @Override // hc.q, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.q, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @Override // hc.q
    @NotNull
    /* synthetic */ g getContainingClass();

    boolean getHasConstantNotNullInitializer();

    @Override // hc.q, hc.t
    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    @NotNull
    x getType();

    @Override // hc.q, hc.s
    @NotNull
    /* synthetic */ f1 getVisibility();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isAbstract();

    @Override // hc.q, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    boolean isEnumEntry();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isFinal();

    @Override // hc.q, hc.s
    /* synthetic */ boolean isStatic();
}
