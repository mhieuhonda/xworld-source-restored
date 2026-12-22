package kotlin.reflect;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends b {
    Object call(@NotNull Object... objArr);

    Object callBy(@NotNull Map<KParameter, ? extends Object> map);

    @Override // kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    @NotNull
    String getName();

    @NotNull
    List<KParameter> getParameters();

    @NotNull
    q getReturnType();

    @NotNull
    List<r> getTypeParameters();

    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
