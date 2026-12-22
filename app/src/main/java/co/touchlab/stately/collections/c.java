package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Map, KMutableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f16923a;

    public c(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f16923a = map;
    }

    @Override // java.util.Map
    public void clear() {
        this.f16923a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f16923a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f16923a.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f16923a.get(obj);
    }

    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        return this.f16923a.entrySet();
    }

    @NotNull
    public Set<Object> getKeys() {
        return this.f16923a.keySet();
    }

    @NotNull
    public final Map<Object, Object> getMap$stately_concurrent_collections() {
        return this.f16923a;
    }

    public int getSize() {
        return this.f16923a.size();
    }

    @NotNull
    public Collection<Object> getValues() {
        return this.f16923a.values();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f16923a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return this.f16923a.put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<Object, Object> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.f16923a.putAll(from);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.f16923a.remove(obj);
    }

    public final void setMap$stately_concurrent_collections(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f16923a = map;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }
}
