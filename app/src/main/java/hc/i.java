package hc;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface i extends d, t {
    @Override // hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    @Override // hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
