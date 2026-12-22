package hc;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface y extends i {
    @Override // hc.i, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.i, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @Override // hc.i, hc.t
    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    @NotNull
    Collection<j> getUpperBounds();

    @Override // hc.i, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
