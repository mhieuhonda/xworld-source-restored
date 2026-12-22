package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface m {
    <T> T compute(@NotNull Function0<? extends T> function0);

    @NotNull
    <K, V> a createCacheWithNotNullValues();

    @NotNull
    <K, V> b createCacheWithNullableValues();

    @NotNull
    <T> h createLazyValue(@NotNull Function0<? extends T> function0);

    @NotNull
    <T> h createLazyValueWithPostCompute(@NotNull Function0<? extends T> function0, Function1<? super Boolean, ? extends T> function1, @NotNull Function1<? super T, Unit> function12);

    @NotNull
    <K, V> f createMemoizedFunction(@NotNull Function1<? super K, ? extends V> function1);

    @NotNull
    <K, V> g createMemoizedFunctionWithNullableValues(@NotNull Function1<? super K, ? extends V> function1);

    @NotNull
    <T> i createNullableLazyValue(@NotNull Function0<? extends T> function0);

    @NotNull
    <T> h createRecursionTolerantLazyValue(@NotNull Function0<? extends T> function0, @NotNull T t10);
}
