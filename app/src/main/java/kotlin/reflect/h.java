package kotlin.reflect;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface h extends c, kotlin.f {
    @Override // kotlin.reflect.c
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.c
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.c, kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.c
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.c
    @NotNull
    /* synthetic */ q getReturnType();

    @Override // kotlin.reflect.c
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.c
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isAbstract();

    boolean isExternal();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isFinal();

    boolean isInfix();

    boolean isInline();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isOpen();

    boolean isOperator();

    @Override // kotlin.reflect.c
    boolean isSuspend();
}
