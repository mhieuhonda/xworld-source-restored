package hc;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface j extends x {
    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.x, hc.d0, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    i getClassifier();

    @NotNull
    String getClassifierQualifiedName();

    @NotNull
    String getPresentableText();

    @NotNull
    List<x> getTypeArguments();

    @Override // hc.x, hc.d0, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    boolean isRaw();
}
