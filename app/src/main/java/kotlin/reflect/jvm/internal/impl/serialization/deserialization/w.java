package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.suspend");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.a KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.builtins.g.BUILT_INS_PACKAGE_FQ_NAME;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier = kotlin.reflect.jvm.internal.impl.name.f.identifier("suspend");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier, "identifier(\"suspend\")");
        KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID = new kotlin.reflect.jvm.internal.impl.name.a(cVar, fVarIdentifier);
    }
}
