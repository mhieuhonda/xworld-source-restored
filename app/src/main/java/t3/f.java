package t3;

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
public class f extends kotlin.collections.i implements j.a, Map {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f45877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x3.e f45878b = new x3.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f45879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f45880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45882f;

    public f(@NotNull d dVar) {
        this.f45877a = dVar;
        this.f45879c = this.f45877a.getNode$runtime_release();
        this.f45882f = this.f45877a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        t eMPTY$runtime_release = t.Companion.getEMPTY$runtime_release();
        Intrinsics.checkNotNull(eMPTY$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f45879c = eMPTY$runtime_release;
        setSize(0);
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
        return this.f45879c.containsKey(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f45879c.get(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        return new h(this);
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<Object> getKeys() {
        return new j(this);
    }

    public final int getModCount$runtime_release() {
        return this.f45881e;
    }

    @NotNull
    public final t getNode$runtime_release() {
        return this.f45879c;
    }

    public final Object getOperationResult$runtime_release() {
        return this.f45880d;
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return Map.CC.$default$getOrDefault(this, obj, obj2);
    }

    @NotNull
    public final x3.e getOwnership() {
        return this.f45878b;
    }

    @Override // kotlin.collections.i
    public int getSize() {
        return this.f45882f;
    }

    @Override // kotlin.collections.i
    @NotNull
    public Collection<Object> getValues() {
        return new l(this);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // kotlin.collections.i, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f45880d = null;
        this.f45879c = this.f45879c.mutablePut(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f45880d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(@NotNull java.util.Map<Object, Object> map) {
        d dVarBuild = map instanceof d ? (d) map : null;
        if (dVarBuild == null) {
            f fVar = map instanceof f ? (f) map : null;
            dVarBuild = fVar != null ? fVar.build() : null;
        }
        if (dVarBuild == null) {
            super.putAll(map);
            return;
        }
        x3.b bVar = new x3.b(0, 1, null);
        int size = size();
        t tVar = this.f45879c;
        t node$runtime_release = dVarBuild.getNode$runtime_release();
        Intrinsics.checkNotNull(node$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f45879c = tVar.mutablePutAll(node$runtime_release, 0, bVar, this);
        int size2 = (dVarBuild.size() + size) - bVar.getCount();
        if (size != size2) {
            setSize(size2);
        }
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f45880d = null;
        t tVarMutableRemove = this.f45879c.mutableRemove(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (tVarMutableRemove == null) {
            tVarMutableRemove = t.Companion.getEMPTY$runtime_release();
            Intrinsics.checkNotNull(tVarMutableRemove, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f45879c = tVarMutableRemove;
        return this.f45880d;
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public final void setModCount$runtime_release(int i10) {
        this.f45881e = i10;
    }

    public final void setNode$runtime_release(@NotNull t tVar) {
        this.f45879c = tVar;
    }

    public final void setOperationResult$runtime_release(Object obj) {
        this.f45880d = obj;
    }

    public final void setOwnership(@NotNull x3.e eVar) {
        this.f45878b = eVar;
    }

    public void setSize(int i10) {
        this.f45882f = i10;
        this.f45881e++;
    }

    @Override // s3.j.a, androidx.compose.runtime.x1.a
    @NotNull
    public d build() {
        d dVar;
        if (this.f45879c == this.f45877a.getNode$runtime_release()) {
            dVar = this.f45877a;
        } else {
            this.f45878b = new x3.e();
            dVar = new d(this.f45879c, size());
        }
        this.f45877a = dVar;
        return dVar;
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        t tVarMutableRemove = this.f45879c.mutableRemove(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (tVarMutableRemove == null) {
            tVarMutableRemove = t.Companion.getEMPTY$runtime_release();
            Intrinsics.checkNotNull(tVarMutableRemove, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f45879c = tVarMutableRemove;
        return size != size();
    }
}
