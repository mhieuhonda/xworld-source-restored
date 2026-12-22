package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g3 {
    @NotNull
    public static final <T extends R, R> r3 collectAsState(@NotNull Flow<? extends T> flow, R r10, CoroutineContext coroutineContext, k kVar, int i10, int i11) {
        return SnapshotStateKt__SnapshotFlowKt.collectAsState(flow, r10, coroutineContext, kVar, i10, i11);
    }

    @NotNull
    public static final androidx.compose.runtime.collection.b derivedStateObservers() {
        return h3.derivedStateObservers();
    }

    @NotNull
    public static final <T> r3 derivedStateOf(@NotNull f3 f3Var, @NotNull Function0<? extends T> function0) {
        return h3.derivedStateOf(f3Var, function0);
    }

    public static final <T> T getValue(@NotNull r3 r3Var, Object obj, @NotNull kotlin.reflect.m mVar) {
        return (T) j3.getValue(r3Var, obj, mVar);
    }

    @NotNull
    public static final <T> SnapshotStateList mutableStateListOf() {
        return j3.mutableStateListOf();
    }

    @NotNull
    public static final <K, V> androidx.compose.runtime.snapshots.t mutableStateMapOf() {
        return j3.mutableStateMapOf();
    }

    @NotNull
    public static final <T> s1 mutableStateOf(T t10, @NotNull f3 f3Var) {
        return j3.mutableStateOf(t10, f3Var);
    }

    @NotNull
    public static final <T> f3 neverEqualPolicy() {
        return i3.neverEqualPolicy();
    }

    public static final <R> void observeDerivedStateRecalculations(@NotNull g0 g0Var, @NotNull Function0<? extends R> function0) {
        h3.observeDerivedStateRecalculations(g0Var, function0);
    }

    @NotNull
    public static final <T> r3 produceState(T t10, Object obj, Object obj2, Object obj3, @NotNull Function2<? super d2, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        return SnapshotStateKt__ProduceStateKt.produceState(t10, obj, obj2, obj3, function2, kVar, i10);
    }

    @NotNull
    public static final <T> f3 referentialEqualityPolicy() {
        return i3.referentialEqualityPolicy();
    }

    @NotNull
    public static final <T> r3 rememberUpdatedState(T t10, k kVar, int i10) {
        return j3.rememberUpdatedState(t10, kVar, i10);
    }

    public static final <T> void setValue(@NotNull s1 s1Var, Object obj, @NotNull kotlin.reflect.m mVar, T t10) {
        j3.setValue(s1Var, obj, mVar, t10);
    }

    @NotNull
    public static final <T> Flow<T> snapshotFlow(@NotNull Function0<? extends T> function0) {
        return SnapshotStateKt__SnapshotFlowKt.snapshotFlow(function0);
    }

    @NotNull
    public static final <T> f3 structuralEqualityPolicy() {
        return i3.structuralEqualityPolicy();
    }

    @NotNull
    public static final <T> SnapshotStateList toMutableStateList(@NotNull Collection<? extends T> collection) {
        return j3.toMutableStateList(collection);
    }

    @NotNull
    public static final <K, V> androidx.compose.runtime.snapshots.t toMutableStateMap(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        return j3.toMutableStateMap(iterable);
    }

    @NotNull
    public static final <T> r3 collectAsState(@NotNull StateFlow<? extends T> stateFlow, CoroutineContext coroutineContext, k kVar, int i10, int i11) {
        return SnapshotStateKt__SnapshotFlowKt.collectAsState(stateFlow, coroutineContext, kVar, i10, i11);
    }

    @NotNull
    public static final <T> r3 derivedStateOf(@NotNull Function0<? extends T> function0) {
        return h3.derivedStateOf(function0);
    }

    @NotNull
    public static final <T> SnapshotStateList mutableStateListOf(@NotNull T... tArr) {
        return j3.mutableStateListOf(tArr);
    }

    @NotNull
    public static final <K, V> androidx.compose.runtime.snapshots.t mutableStateMapOf(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        return j3.mutableStateMapOf(pairArr);
    }

    @NotNull
    public static final <T> r3 produceState(T t10, Object obj, Object obj2, @NotNull Function2<? super d2, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        return SnapshotStateKt__ProduceStateKt.produceState(t10, obj, obj2, function2, kVar, i10);
    }

    @NotNull
    public static final <T> r3 produceState(T t10, Object obj, @NotNull Function2<? super d2, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        return SnapshotStateKt__ProduceStateKt.produceState(t10, obj, function2, kVar, i10);
    }

    @NotNull
    public static final <T> r3 produceState(T t10, @NotNull Function2<? super d2, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        return SnapshotStateKt__ProduceStateKt.produceState(t10, function2, kVar, i10);
    }

    @NotNull
    public static final <T> r3 produceState(T t10, @NotNull Object[] objArr, @NotNull Function2<? super d2, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, k kVar, int i10) {
        return SnapshotStateKt__ProduceStateKt.produceState((Object) t10, objArr, function2, kVar, i10);
    }
}
