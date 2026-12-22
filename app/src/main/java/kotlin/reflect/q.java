package kotlin.reflect;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface q extends b {
    @Override // kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    @NotNull
    List<KTypeProjection> getArguments();

    f getClassifier();

    boolean isMarkedNullable();
}
