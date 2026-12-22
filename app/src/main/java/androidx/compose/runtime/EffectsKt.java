package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class EffectsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f7869a = new j0();

    public static final void DisposableEffect(@NotNull Function1<? super j0, ? extends i0> function1, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-904483903, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:119)");
        }
        throw new IllegalStateException("DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.");
    }

    public static final void LaunchedEffect(@NotNull final Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, final int i10) {
        k kVarStartRestartGroup = kVar.startRestartGroup(-805415771);
        if ((i10 & 1) != 0 || !kVarStartRestartGroup.getSkipping()) {
            if (m.isTraceInProgress()) {
                m.traceEventStart(-805415771, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:318)");
            }
            throw new IllegalStateException("LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
        }
        kVarStartRestartGroup.skipToGroupEnd();
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<k, Integer, Unit>() { // from class: androidx.compose.runtime.EffectsKt.LaunchedEffect.1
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
                    EffectsKt.LaunchedEffect(function2, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }

    public static final void SideEffect(@NotNull Function0<Unit> function0, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1288466761, i10, -1, "androidx.compose.runtime.SideEffect (Effects.kt:48)");
        }
        kVar.recordSideEffect(function0);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    @NotNull
    public static final CoroutineScope createCompositionCoroutineScope(@NotNull CoroutineContext coroutineContext, @NotNull k kVar) {
        Job.Companion companion = Job.INSTANCE;
        if (coroutineContext.get(companion) == null) {
            CoroutineContext applyCoroutineContext = kVar.getApplyCoroutineContext();
            return CoroutineScopeKt.CoroutineScope(applyCoroutineContext.plus(JobKt.Job((Job) applyCoroutineContext.get(companion))).plus(coroutineContext));
        }
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        completableJobJob$default.completeExceptionally(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return CoroutineScopeKt.CoroutineScope(completableJobJob$default);
    }

    @NotNull
    public static final CoroutineScope rememberCoroutineScope(Function0<? extends CoroutineContext> function0, k kVar, int i10, int i11) {
        if ((i11 & 1) != 0) {
            function0 = new Function0<EmptyCoroutineContext>() { // from class: androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final EmptyCoroutineContext invoke() {
                    return EmptyCoroutineContext.INSTANCE;
                }
            };
        }
        Object objRememberedValue = kVar.rememberedValue();
        if (objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new y(createCompositionCoroutineScope(function0.invoke(), kVar));
            kVar.updateRememberedValue(objRememberedValue);
        }
        return ((y) objRememberedValue).getCoroutineScope();
    }

    public static final void DisposableEffect(Object obj, @NotNull Function1<? super j0, ? extends i0> function1, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1371986847, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:155)");
        }
        boolean zChanged = kVar.changed(obj);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new h0(function1);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void LaunchedEffect(Object obj, @NotNull Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1179185413, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:337)");
        }
        CoroutineContext applyCoroutineContext = kVar.getApplyCoroutineContext();
        boolean zChanged = kVar.changed(obj);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new a1(applyCoroutineContext, function2);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void DisposableEffect(Object obj, Object obj2, @NotNull Function1<? super j0, ? extends i0> function1, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1429097729, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:195)");
        }
        boolean zChanged = kVar.changed(obj) | kVar.changed(obj2);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new h0(function1);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void LaunchedEffect(Object obj, Object obj2, @NotNull Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(590241125, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        CoroutineContext applyCoroutineContext = kVar.getApplyCoroutineContext();
        boolean zChanged = kVar.changed(obj) | kVar.changed(obj2);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new a1(applyCoroutineContext, function2);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void DisposableEffect(Object obj, Object obj2, Object obj3, @NotNull Function1<? super j0, ? extends i0> function1, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1239538271, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:236)");
        }
        boolean zChanged = kVar.changed(obj) | kVar.changed(obj2) | kVar.changed(obj3);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new h0(function1);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void LaunchedEffect(Object obj, Object obj2, Object obj3, @NotNull Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-54093371, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)");
        }
        CoroutineContext applyCoroutineContext = kVar.getApplyCoroutineContext();
        boolean zChanged = kVar.changed(obj) | kVar.changed(obj2) | kVar.changed(obj3);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new a1(applyCoroutineContext, function2);
            kVar.updateRememberedValue(objRememberedValue);
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void DisposableEffect(@NotNull Object[] objArr, @NotNull Function1<? super j0, ? extends i0> function1, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1307627122, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:276)");
        }
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= kVar.changed(obj);
        }
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            kVar.updateRememberedValue(new h0(function1));
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }

    public static final void LaunchedEffect(@NotNull Object[] objArr, @NotNull Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-139560008, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:417)");
        }
        CoroutineContext applyCoroutineContext = kVar.getApplyCoroutineContext();
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= kVar.changed(obj);
        }
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == k.Companion.getEmpty()) {
            kVar.updateRememberedValue(new a1(applyCoroutineContext, function2));
        }
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }
}
