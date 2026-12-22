package v3;

import j$.util.Map;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s3.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.collections.i implements j.a, Map {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f47010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f47011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f47012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t3.f f47013d;

    public d(@NotNull c cVar) {
        this.f47010a = cVar;
        this.f47011b = cVar.getFirstKey$runtime_release();
        this.f47012c = this.f47010a.getLastKey$runtime_release();
        this.f47013d = this.f47010a.getHashMap$runtime_release().builder();
    }

    @Override // s3.j.a, androidx.compose.runtime.x1.a
    @NotNull
    public s3.j build() {
        c cVar;
        t3.d dVarBuild = this.f47013d.build();
        if (dVarBuild == this.f47010a.getHashMap$runtime_release()) {
            x3.a.m6811assert(this.f47011b == this.f47010a.getFirstKey$runtime_release());
            x3.a.m6811assert(this.f47012c == this.f47010a.getLastKey$runtime_release());
            cVar = this.f47010a;
        } else {
            cVar = new c(this.f47011b, this.f47012c, dVarBuild);
        }
        this.f47010a = cVar;
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f47013d.clear();
        x3.c cVar = x3.c.INSTANCE;
        this.f47011b = cVar;
        this.f47012c = cVar;
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f47013d.containsKey(obj);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        a aVar = (a) this.f47013d.get(obj);
        if (aVar != null) {
            return aVar.getValue();
        }
        return null;
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        return new e(this);
    }

    public final Object getFirstKey$runtime_release() {
        return this.f47011b;
    }

    @NotNull
    public final t3.f getHashMapBuilder$runtime_release() {
        return this.f47013d;
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<Object> getKeys() {
        return new g(this);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return Map.CC.$default$getOrDefault(this, obj, obj2);
    }

    @Override // kotlin.collections.i
    public int getSize() {
        return this.f47013d.size();
    }

    @Override // kotlin.collections.i
    @NotNull
    public Collection<Object> getValues() {
        return new j(this);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // kotlin.collections.i, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        a aVar = (a) this.f47013d.get(obj);
        if (aVar != null) {
            if (aVar.getValue() == obj2) {
                return obj2;
            }
            this.f47013d.put(obj, aVar.withValue(obj2));
            return aVar.getValue();
        }
        if (isEmpty()) {
            this.f47011b = obj;
            this.f47012c = obj;
            this.f47013d.put(obj, new a(obj2));
            return null;
        }
        Object obj3 = this.f47012c;
        Object obj4 = this.f47013d.get(obj3);
        Intrinsics.checkNotNull(obj4);
        x3.a.m6811assert(!r2.getHasNext());
        this.f47013d.put(obj3, ((a) obj4).withNext(obj));
        this.f47013d.put(obj, new a(obj2, obj3));
        this.f47012c = obj;
        return null;
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        a aVar = (a) this.f47013d.remove(obj);
        if (aVar == null) {
            return null;
        }
        if (aVar.getHasPrevious()) {
            V v10 = this.f47013d.get(aVar.getPrevious());
            Intrinsics.checkNotNull(v10);
            this.f47013d.put(aVar.getPrevious(), ((a) v10).withNext(aVar.getNext()));
        } else {
            this.f47011b = aVar.getNext();
        }
        if (aVar.getHasNext()) {
            V v11 = this.f47013d.get(aVar.getNext());
            Intrinsics.checkNotNull(v11);
            this.f47013d.put(aVar.getNext(), ((a) v11).withPrevious(aVar.getPrevious()));
        } else {
            this.f47012c = aVar.getPrevious();
        }
        return aVar.getValue();
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        a aVar = (a) this.f47013d.get(obj);
        if (aVar == null || !Intrinsics.areEqual(aVar.getValue(), obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
