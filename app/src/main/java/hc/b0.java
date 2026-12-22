package hc;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b0 extends d {
    @Override // hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    kotlin.reflect.jvm.internal.impl.name.f getName();

    @NotNull
    x getType();

    @Override // hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    boolean isVararg();
}
