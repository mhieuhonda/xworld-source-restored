package hc;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface f extends x {
    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.x, hc.d0, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @NotNull
    x getComponentType();

    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
