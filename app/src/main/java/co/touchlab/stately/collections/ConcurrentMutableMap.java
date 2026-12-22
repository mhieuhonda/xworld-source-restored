package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ConcurrentMutableMap implements Map, KMutableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f16918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16919b;

    public /* synthetic */ ConcurrentMutableMap(Object obj, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, map);
    }

    public final <R> R block(@NotNull final Function1<? super Map<Object, Object>, ? extends R> f10) {
        R r10;
        Intrinsics.checkNotNullParameter(f10, "f");
        Object obj = this.f16919b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.block.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                c cVar = new c(ConcurrentMutableMap.this.f16918a);
                Object objInvoke = f10.invoke(cVar);
                cVar.setMap$stately_concurrent_collections(new LinkedHashMap());
                return objInvoke;
            }
        };
        synchronized (obj) {
            r10 = (R) function0.invoke();
        }
        return r10;
    }

    @Override // java.util.Map
    public void clear() {
        Object obj = this.f16919b;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.clear.1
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
                ConcurrentMutableMap.this.f16918a.clear();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Map
    public boolean containsKey(final Object obj) {
        Boolean boolInvoke;
        Object obj2 = this.f16919b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.containsKey.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.f16918a.containsKey(obj));
            }
        };
        synchronized (obj2) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Map
    public boolean containsValue(final Object obj) {
        Boolean boolInvoke;
        Object obj2 = this.f16919b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.containsValue.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.f16918a.containsValue(obj));
            }
        };
        synchronized (obj2) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public Object get(final Object obj) {
        Object objInvoke;
        Object obj2 = this.f16919b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.get.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.f16918a.get(obj);
            }
        };
        synchronized (obj2) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        ConcurrentMutableSet concurrentMutableSetInvoke;
        Object obj = this.f16919b;
        Function0<ConcurrentMutableSet> function0 = new Function0<ConcurrentMutableSet>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap$entries$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableSet invoke() {
                ConcurrentMutableMap concurrentMutableMap = this.this$0;
                return new ConcurrentMutableSet(concurrentMutableMap, concurrentMutableMap.f16918a.entrySet());
            }
        };
        synchronized (obj) {
            concurrentMutableSetInvoke = function0.invoke();
        }
        return concurrentMutableSetInvoke;
    }

    @NotNull
    public Set<Object> getKeys() {
        ConcurrentMutableSet concurrentMutableSetInvoke;
        Object obj = this.f16919b;
        Function0<ConcurrentMutableSet> function0 = new Function0<ConcurrentMutableSet>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap$keys$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableSet invoke() {
                ConcurrentMutableMap concurrentMutableMap = this.this$0;
                return new ConcurrentMutableSet(concurrentMutableMap, concurrentMutableMap.f16918a.keySet());
            }
        };
        synchronized (obj) {
            concurrentMutableSetInvoke = function0.invoke();
        }
        return concurrentMutableSetInvoke;
    }

    public int getSize() {
        Integer numInvoke;
        Object obj = this.f16919b;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.size.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableMap.this.f16918a.size());
            }
        };
        synchronized (obj) {
            numInvoke = function0.invoke();
        }
        return numInvoke.intValue();
    }

    @NotNull
    public Collection<Object> getValues() {
        ConcurrentMutableCollection concurrentMutableCollectionInvoke;
        Object obj = this.f16919b;
        Function0<ConcurrentMutableCollection> function0 = new Function0<ConcurrentMutableCollection>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.values.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableCollection invoke() {
                ConcurrentMutableMap concurrentMutableMap = ConcurrentMutableMap.this;
                return new ConcurrentMutableCollection(concurrentMutableMap, concurrentMutableMap.f16918a.values());
            }
        };
        synchronized (obj) {
            concurrentMutableCollectionInvoke = function0.invoke();
        }
        return concurrentMutableCollectionInvoke;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        Boolean boolInvoke;
        Object obj = this.f16919b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.isEmpty.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableMap.this.f16918a.isEmpty());
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public Object put(final Object obj, final Object obj2) {
        Object objInvoke;
        Object obj3 = this.f16919b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.put.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.f16918a.put(obj, obj2);
            }
        };
        synchronized (obj3) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Map
    public void putAll(@NotNull final Map<Object, Object> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Object obj = this.f16919b;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.putAll.1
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
                ConcurrentMutableMap.this.f16918a.putAll(from);
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Map
    public Object remove(final Object obj) {
        Object objInvoke;
        Object obj2 = this.f16919b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableMap.this.f16918a.remove(obj);
            }
        };
        synchronized (obj2) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    public final Object safeComputeIfAbsent(final Object obj, @NotNull final Function1<Object, Object> defaultValue) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object obj2 = this.f16919b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableMap$computeIfAbsent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj3 = this.this$0.f16918a.get(obj);
                if (obj3 != null) {
                    return obj3;
                }
                Object objInvoke2 = defaultValue.invoke(obj);
                this.this$0.f16918a.put(obj, objInvoke2);
                return objInvoke2;
            }
        };
        synchronized (obj2) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public ConcurrentMutableMap(Object obj, @NotNull Map<Object, Object> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        this.f16918a = del;
        this.f16919b = obj == null ? this : obj;
    }

    public ConcurrentMutableMap() {
        this(null, new LinkedHashMap());
    }
}
