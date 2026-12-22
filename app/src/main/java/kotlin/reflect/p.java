package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface p extends m, Function2 {

    public interface a extends m.b, Function2 {
        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object call(@NotNull Object... objArr);

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object callBy(@NotNull Map map);

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c, kotlin.reflect.b
        @NotNull
        /* synthetic */ List getAnnotations();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h
        @NotNull
        /* synthetic */ String getName();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getParameters();

        @Override // kotlin.reflect.m.b, kotlin.reflect.m.a
        @NotNull
        /* synthetic */ m getProperty();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ q getReturnType();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getTypeParameters();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ KVisibility getVisibility();

        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isAbstract();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h
        /* synthetic */ boolean isExternal();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isFinal();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h
        /* synthetic */ boolean isInfix();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h
        /* synthetic */ boolean isInline();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isOpen();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h
        /* synthetic */ boolean isOperator();

        @Override // kotlin.reflect.m.b, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isSuspend();
    }

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ Object callBy(@NotNull Map map);

    Object get(Object obj, Object obj2);

    @Override // kotlin.reflect.m, kotlin.reflect.c, kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    Object getDelegate(Object obj, Object obj2);

    @Override // kotlin.reflect.m, kotlin.reflect.i
    @NotNull
    /* synthetic */ m.b getGetter();

    @Override // kotlin.reflect.m, kotlin.reflect.i
    @NotNull
    a getGetter();

    @Override // kotlin.reflect.m, kotlin.reflect.c, kotlin.reflect.h
    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ q getReturnType();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.jvm.functions.Function2
    /* synthetic */ Object invoke(Object obj, Object obj2);

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isAbstract();

    @Override // kotlin.reflect.m
    /* synthetic */ boolean isConst();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isFinal();

    @Override // kotlin.reflect.m
    /* synthetic */ boolean isLateinit();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isSuspend();
}
