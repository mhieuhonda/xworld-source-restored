package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.i1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i {
    public static final boolean canBeUsedForConstVal(@NotNull kotlin.reflect.jvm.internal.impl.types.d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        return ((kotlin.reflect.jvm.internal.impl.builtins.f.isPrimitiveType(d0Var) || kotlin.reflect.jvm.internal.impl.builtins.i.isUnsignedType(d0Var)) && !i1.isNullableType(d0Var)) || kotlin.reflect.jvm.internal.impl.builtins.f.isString(d0Var);
    }
}
