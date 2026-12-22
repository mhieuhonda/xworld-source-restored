package androidx.compose.ui;

import androidx.compose.ui.m;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComposedModifierKt {
    @NotNull
    public static final m composed(@NotNull m mVar, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        return mVar.then(new f(function1, nVar));
    }

    public static /* synthetic */ m composed$default(m mVar, Function1 function1, ub.n nVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(mVar, function1, nVar);
    }

    @NotNull
    public static final m materializeModifier(@NotNull final androidx.compose.runtime.k kVar, @NotNull m mVar) {
        if (mVar.all(new Function1<m.b, Boolean>() { // from class: androidx.compose.ui.ComposedModifierKt.materialize.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull m.b bVar) {
                return Boolean.valueOf(!(bVar instanceof f));
            }
        })) {
            return mVar;
        }
        kVar.startReplaceableGroup(1219399079);
        m mVar2 = (m) mVar.foldIn(m.Companion, new Function2<m, m.b, m>() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final m invoke(@NotNull m mVar3, @NotNull m.b bVar) {
                boolean z10 = bVar instanceof f;
                m mVarMaterializeModifier = bVar;
                if (z10) {
                    ub.n factory = ((f) bVar).getFactory();
                    Intrinsics.checkNotNull(factory, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    mVarMaterializeModifier = ComposedModifierKt.materializeModifier(kVar, (m) ((ub.n) TypeIntrinsics.beforeCheckcastToFunctionOfArity(factory, 3)).invoke(m.Companion, kVar, 0));
                }
                return mVar3.then(mVarMaterializeModifier);
            }
        });
        kVar.endReplaceableGroup();
        return mVar2;
    }

    @NotNull
    public static final m materializeWithCompositionLocalInjectionInternal(@NotNull androidx.compose.runtime.k kVar, @NotNull m mVar) {
        return mVar == m.Companion ? mVar : materializeModifier(kVar, new CompositionLocalMapInjectionElement(kVar.getCurrentCompositionLocalMap()).then(mVar));
    }

    @NotNull
    public static final m composed(@NotNull m mVar, @NotNull String str, Object obj, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        return mVar.then(new h(str, obj, function1, nVar));
    }

    public static /* synthetic */ m composed$default(m mVar, String str, Object obj, Function1 function1, ub.n nVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            function1 = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(mVar, str, obj, (Function1<? super y1, Unit>) function1, nVar);
    }

    @NotNull
    public static final m composed(@NotNull m mVar, @NotNull String str, Object obj, Object obj2, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        return mVar.then(new i(str, obj, obj2, function1, nVar));
    }

    public static /* synthetic */ m composed$default(m mVar, String str, Object obj, Object obj2, Function1 function1, ub.n nVar, int i10, Object obj3) {
        if ((i10 & 8) != 0) {
            function1 = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(mVar, str, obj, obj2, function1, nVar);
    }

    @NotNull
    public static final m composed(@NotNull m mVar, @NotNull String str, Object obj, Object obj2, Object obj3, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        return mVar.then(new j(str, obj, obj2, obj3, function1, nVar));
    }

    public static /* synthetic */ m composed$default(m mVar, String str, Object obj, Object obj2, Object obj3, Function1 function1, ub.n nVar, int i10, Object obj4) {
        if ((i10 & 16) != 0) {
            function1 = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(mVar, str, obj, obj2, obj3, function1, nVar);
    }

    @NotNull
    public static final m composed(@NotNull m mVar, @NotNull String str, @NotNull Object[] objArr, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        return mVar.then(new k(str, objArr, function1, nVar));
    }

    public static /* synthetic */ m composed$default(m mVar, String str, Object[] objArr, Function1 function1, ub.n nVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(mVar, str, objArr, (Function1<? super y1, Unit>) function1, nVar);
    }
}
