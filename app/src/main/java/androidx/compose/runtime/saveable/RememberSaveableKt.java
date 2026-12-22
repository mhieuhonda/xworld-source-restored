package androidx.compose.runtime.saveable;

import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.f3;
import androidx.compose.runtime.g3;
import androidx.compose.runtime.h;
import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.snapshots.r;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class RememberSaveableKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f8177a = 36;

    public static final d a(final d dVar) {
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return SaverKt.Saver(new Function2<e, s1, s1>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final s1 invoke(@NotNull e eVar, @NotNull s1 s1Var) {
                if (!(s1Var instanceof r)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                Object objSave = dVar.save(eVar, s1Var.getValue());
                if (objSave == null) {
                    return null;
                }
                f3 policy = ((r) s1Var).getPolicy();
                Intrinsics.checkNotNull(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return g3.mutableStateOf(objSave, policy);
            }
        }, new Function1<s1, s1>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final s1 invoke(@NotNull s1 s1Var) {
                Object objRestore;
                if (!(s1Var instanceof r)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (s1Var.getValue() != null) {
                    d dVar2 = dVar;
                    Object value = s1Var.getValue();
                    Intrinsics.checkNotNull(value);
                    objRestore = dVar2.restore(value);
                } else {
                    objRestore = null;
                }
                f3 policy = ((r) s1Var).getPolicy();
                Intrinsics.checkNotNull(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3?>");
                s1 s1VarMutableStateOf = g3.mutableStateOf(objRestore, policy);
                Intrinsics.checkNotNull(s1VarMutableStateOf, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3>");
                return s1VarMutableStateOf;
            }
        });
    }

    public static final void b(b bVar, Object obj) {
        String strGenerateCannotBeSavedErrorMessage;
        if (obj == null || bVar.canBeSaved(obj)) {
            return;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (rVar.getPolicy() == g3.neverEqualPolicy() || rVar.getPolicy() == g3.structuralEqualityPolicy() || rVar.getPolicy() == g3.referentialEqualityPolicy()) {
                strGenerateCannotBeSavedErrorMessage = "MutableState containing " + rVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strGenerateCannotBeSavedErrorMessage = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strGenerateCannotBeSavedErrorMessage = generateCannotBeSavedErrorMessage(obj);
        }
        throw new IllegalArgumentException(strGenerateCannotBeSavedErrorMessage);
    }

    @NotNull
    public static final String generateCannotBeSavedErrorMessage(@NotNull Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    @NotNull
    /* JADX INFO: renamed from: rememberSaveable, reason: collision with other method in class */
    public static final <T> T m2176rememberSaveable(@NotNull Object[] objArr, d dVar, String str, @NotNull Function0<? extends T> function0, k kVar, int i10, int i11) {
        Object[] objArr2;
        final T t10;
        Object objConsumeRestored;
        if ((i11 & 2) != 0) {
            dVar = SaverKt.autoSaver();
        }
        final d dVar2 = dVar;
        int i12 = i11 & 4;
        Object objInvoke = null;
        if (i12 != 0) {
            str = null;
        }
        if (m.isTraceInProgress()) {
            m.traceEventStart(441892779, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:70)");
        }
        int currentCompositeKeyHash = h.getCurrentCompositeKeyHash(kVar, 0);
        if (str == null || str.length() == 0) {
            str = Integer.toString(currentCompositeKeyHash, CharsKt.checkRadix(f8177a));
            Intrinsics.checkNotNullExpressionValue(str, "toString(this, checkRadix(radix))");
        }
        final String str2 = str;
        Intrinsics.checkNotNull(dVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final b bVar = (b) kVar.consume(SaveableStateRegistryKt.getLocalSaveableStateRegistry());
        Object objRememberedValue = kVar.rememberedValue();
        k.a aVar = k.Companion;
        if (objRememberedValue == aVar.getEmpty()) {
            if (bVar != null && (objConsumeRestored = bVar.consumeRestored(str2)) != null) {
                objInvoke = dVar2.restore(objConsumeRestored);
            }
            if (objInvoke == null) {
                objInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object saveableHolder = new SaveableHolder(dVar2, bVar, str2, objInvoke, objArr2);
            kVar.updateRememberedValue(saveableHolder);
            objRememberedValue = saveableHolder;
        } else {
            objArr2 = objArr;
        }
        final SaveableHolder saveableHolder2 = (SaveableHolder) objRememberedValue;
        Object valueIfInputsDidntChange = saveableHolder2.getValueIfInputsDidntChange(objArr2);
        if (valueIfInputsDidntChange == null) {
            valueIfInputsDidntChange = function0.invoke();
        }
        boolean zChangedInstance = kVar.changedInstance(saveableHolder2) | ((((i10 & 112) ^ 48) > 32 && kVar.changedInstance(dVar2)) || (i10 & 48) == 32) | kVar.changedInstance(bVar) | kVar.changed(str2) | kVar.changedInstance(valueIfInputsDidntChange) | kVar.changedInstance(objArr2);
        Object objRememberedValue2 = kVar.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            final Object[] objArr3 = objArr2;
            t10 = (T) valueIfInputsDidntChange;
            Object obj = new Function0<Unit>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    saveableHolder2.update(dVar2, bVar, str2, t10, objArr3);
                }
            };
            kVar.updateRememberedValue(obj);
            objRememberedValue2 = obj;
        } else {
            t10 = (T) valueIfInputsDidntChange;
        }
        EffectsKt.SideEffect((Function0) objRememberedValue2, kVar, 0);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return t10;
    }

    @NotNull
    public static final <T> s1 rememberSaveable(@NotNull Object[] objArr, @NotNull d dVar, String str, @NotNull Function0<? extends s1> function0, k kVar, int i10, int i11) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if (m.isTraceInProgress()) {
            m.traceEventStart(-202053668, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:127)");
        }
        s1 s1Var = (s1) m2176rememberSaveable(Arrays.copyOf(objArr, objArr.length), a(dVar), str2, (Function0) function0, kVar, i10 & 8064, 0);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return s1Var;
    }
}
