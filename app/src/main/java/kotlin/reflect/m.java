package kotlin.reflect;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface m extends c {

    public interface a {
        @NotNull
        m getProperty();
    }

    public interface b extends a, h {
        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object call(@NotNull Object... objArr);

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object callBy(@NotNull Map map);

        @Override // kotlin.reflect.h, kotlin.reflect.c, kotlin.reflect.b
        @NotNull
        /* synthetic */ List getAnnotations();

        @Override // kotlin.reflect.h
        @NotNull
        /* synthetic */ String getName();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getParameters();

        @Override // kotlin.reflect.m.a
        @NotNull
        /* synthetic */ m getProperty();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ q getReturnType();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getTypeParameters();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ KVisibility getVisibility();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isAbstract();

        @Override // kotlin.reflect.h
        /* synthetic */ boolean isExternal();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isFinal();

        @Override // kotlin.reflect.h
        /* synthetic */ boolean isInfix();

        @Override // kotlin.reflect.h
        /* synthetic */ boolean isInline();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isOpen();

        @Override // kotlin.reflect.h
        /* synthetic */ boolean isOperator();

        @Override // kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isSuspend();
    }

    @Override // kotlin.reflect.c
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.c
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.c, kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    @NotNull
    b getGetter();

    @Override // kotlin.reflect.c, kotlin.reflect.h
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

    boolean isConst();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isFinal();

    boolean isLateinit();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.c
    /* synthetic */ boolean isSuspend();
}
