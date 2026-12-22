package hc;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends l {
    @NotNull
    Collection<b> getArguments();

    kotlin.reflect.jvm.internal.impl.name.b getClassId();

    boolean isFreshlySupportedTypeUseAnnotation();

    boolean isIdeExternalAnnotation();

    g resolve();
}
