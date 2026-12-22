package hc;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface v extends x {
    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.x, hc.d0, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    PrimitiveType getType();

    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();
}
