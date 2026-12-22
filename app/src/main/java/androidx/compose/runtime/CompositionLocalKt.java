package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class CompositionLocalKt {
    public static final void CompositionLocalProvider(@NotNull final f2[] f2VarArr, @NotNull final Function2<? super k, ? super Integer, Unit> function2, k kVar, final int i10) {
        k kVarStartRestartGroup = kVar.startRestartGroup(-1390796515);
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1390796515, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:377)");
        }
        kVarStartRestartGroup.startProviders(f2VarArr);
        function2.invoke(kVarStartRestartGroup, Integer.valueOf((i10 >> 3) & 14));
        kVarStartRestartGroup.endProviders();
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<k, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(k kVar2, Integer num) {
                    invoke(kVar2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(k kVar2, int i11) {
                    f2[] f2VarArr2 = f2VarArr;
                    CompositionLocalKt.CompositionLocalProvider((f2[]) Arrays.copyOf(f2VarArr2, f2VarArr2.length), function2, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }

    @NotNull
    public static final <T> e2 compositionLocalOf(@NotNull f3 f3Var, @NotNull Function0<? extends T> function0) {
        return new m0(f3Var, function0);
    }

    public static /* synthetic */ e2 compositionLocalOf$default(f3 f3Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f3Var = g3.structuralEqualityPolicy();
        }
        return compositionLocalOf(f3Var, function0);
    }

    @NotNull
    public static final <T> e2 compositionLocalWithComputedDefaultOf(@NotNull Function1<? super t, ? extends T> function1) {
        return new ComputedProvidableCompositionLocal(function1);
    }

    @NotNull
    public static final <T> e2 staticCompositionLocalOf(@NotNull Function0<? extends T> function0) {
        return new s3(function0);
    }

    public static final void CompositionLocalProvider(@NotNull final f2 f2Var, @NotNull final Function2<? super k, ? super Integer, Unit> function2, k kVar, final int i10) {
        k kVarStartRestartGroup = kVar.startRestartGroup(-1350970552);
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1350970552, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:398)");
        }
        kVarStartRestartGroup.startProvider(f2Var);
        function2.invoke(kVarStartRestartGroup, Integer.valueOf((i10 >> 3) & 14));
        kVarStartRestartGroup.endProvider();
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<k, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(k kVar2, Integer num) {
                    invoke(kVar2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(k kVar2, int i11) {
                    CompositionLocalKt.CompositionLocalProvider(f2Var, function2, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }

    public static final void CompositionLocalProvider(@NotNull final u uVar, @NotNull final Function2<? super k, ? super Integer, Unit> function2, k kVar, final int i10) {
        k kVarStartRestartGroup = kVar.startRestartGroup(1853897736);
        int i11 = (i10 & 6) == 0 ? (kVarStartRestartGroup.changed(uVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= kVarStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && kVarStartRestartGroup.getSkipping()) {
            kVarStartRestartGroup.skipToGroupEnd();
        } else {
            if (m.isTraceInProgress()) {
                m.traceEventStart(1853897736, i11, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:417)");
            }
            x1 compositionLocals$runtime_release = uVar.getCompositionLocals$runtime_release();
            ArrayList arrayList = new ArrayList(compositionLocals$runtime_release.size());
            for (Map.Entry entry : compositionLocals$runtime_release.entrySet()) {
                arrayList.add(((w3) entry.getValue()).toProvided((s) entry.getKey()));
            }
            f2[] f2VarArr = (f2[]) arrayList.toArray(new f2[0]);
            CompositionLocalProvider((f2[]) Arrays.copyOf(f2VarArr, f2VarArr.length), function2, kVarStartRestartGroup, i11 & 112);
            if (m.isTraceInProgress()) {
                m.traceEventEnd();
            }
        }
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<k, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(k kVar2, Integer num) {
                    invoke(kVar2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(k kVar2, int i12) {
                    CompositionLocalKt.CompositionLocalProvider(uVar, function2, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }
}
