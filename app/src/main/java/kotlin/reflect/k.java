package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.i;
import kotlin.reflect.m;
import kotlin.reflect.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends o, i {

    public interface a extends i.a, Function2 {
        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object call(@NotNull Object... objArr);

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ Object callBy(@NotNull Map map);

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c, kotlin.reflect.b
        @NotNull
        /* synthetic */ List getAnnotations();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h
        @NotNull
        /* synthetic */ String getName();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getParameters();

        @Override // kotlin.reflect.i.a, kotlin.reflect.m.a
        @NotNull
        /* synthetic */ m getProperty();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ q getReturnType();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        @NotNull
        /* synthetic */ List getTypeParameters();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ KVisibility getVisibility();

        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isAbstract();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h
        /* synthetic */ boolean isExternal();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isFinal();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h
        /* synthetic */ boolean isInfix();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h
        /* synthetic */ boolean isInline();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isOpen();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h
        /* synthetic */ boolean isOperator();

        @Override // kotlin.reflect.i.a, kotlin.reflect.h, kotlin.reflect.c
        /* synthetic */ boolean isSuspend();
    }

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.o
    /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c, kotlin.reflect.b
    @NotNull
    /* synthetic */ List getAnnotations();

    @Override // kotlin.reflect.o
    /* synthetic */ Object getDelegate(Object obj);

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.i
    @NotNull
    /* synthetic */ m.b getGetter();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.i
    @NotNull
    /* synthetic */ o.a getGetter();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c, kotlin.reflect.h
    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ q getReturnType();

    @Override // kotlin.reflect.i
    @NotNull
    /* synthetic */ i.a getSetter();

    @Override // kotlin.reflect.i
    @NotNull
    a getSetter();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.reflect.o, kotlin.jvm.functions.Function1
    /* synthetic */ Object invoke(Object obj);

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isAbstract();

    @Override // kotlin.reflect.o, kotlin.reflect.m
    /* synthetic */ boolean isConst();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isFinal();

    @Override // kotlin.reflect.o, kotlin.reflect.m
    /* synthetic */ boolean isLateinit();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.o, kotlin.reflect.m, kotlin.reflect.c
    /* synthetic */ boolean isSuspend();

    void set(Object obj, Object obj2);
}
