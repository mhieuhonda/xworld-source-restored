package androidx.compose.runtime;

import androidx.compose.runtime.internal.e;
import androidx.compose.runtime.x1;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final <T> boolean contains(@NotNull x1 x1Var, @NotNull s sVar) {
        Intrinsics.checkNotNull(sVar, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return x1Var.containsKey(sVar);
    }

    @NotNull
    public static final x1 mutate(@NotNull x1 x1Var, @NotNull Function1<? super Map<s, w3>, Unit> function1) {
        x1.a aVarBuilder = x1Var.builder();
        function1.invoke(aVarBuilder);
        return aVarBuilder.build();
    }

    public static final <T> T read(@NotNull x1 x1Var, @NotNull s sVar) {
        Intrinsics.checkNotNull(sVar, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object defaultValueHolder$runtime_release = x1Var.get((Object) sVar);
        if (defaultValueHolder$runtime_release == null) {
            defaultValueHolder$runtime_release = sVar.getDefaultValueHolder$runtime_release();
        }
        return (T) ((w3) defaultValueHolder$runtime_release).readValue(x1Var);
    }

    @NotNull
    public static final x1 updateCompositionMap(@NotNull f2[] f2VarArr, @NotNull x1 x1Var, @NotNull x1 x1Var2) {
        e.a aVarBuilder = androidx.compose.runtime.internal.f.persistentCompositionLocalHashMapOf().builder();
        for (f2 f2Var : f2VarArr) {
            s compositionLocal = f2Var.getCompositionLocal();
            Intrinsics.checkNotNull(compositionLocal, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            e2 e2Var = (e2) compositionLocal;
            if (f2Var.getCanOverride() || !contains(x1Var, e2Var)) {
                w3 w3Var = (w3) x1Var2.get((Object) e2Var);
                Intrinsics.checkNotNull(f2Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarBuilder.put(e2Var, e2Var.updatedStateOf$runtime_release(f2Var, w3Var));
            }
        }
        return aVarBuilder.build();
    }

    public static /* synthetic */ x1 updateCompositionMap$default(f2[] f2VarArr, x1 x1Var, x1 x1Var2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            x1Var2 = androidx.compose.runtime.internal.f.persistentCompositionLocalHashMapOf();
        }
        return updateCompositionMap(f2VarArr, x1Var, x1Var2);
    }
}
