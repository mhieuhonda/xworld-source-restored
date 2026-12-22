package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface l {
    @NotNull
    Object boxType(@NotNull Object obj);

    @NotNull
    Object createFromString(@NotNull String str);

    @NotNull
    Object createObjectType(@NotNull String str);

    @NotNull
    Object createPrimitiveType(@NotNull PrimitiveType primitiveType);

    @NotNull
    Object getJavaLangClassType();

    @NotNull
    String toString(@NotNull Object obj);
}
