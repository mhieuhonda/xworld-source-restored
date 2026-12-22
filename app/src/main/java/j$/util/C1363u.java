package j$.util;

import j$.util.Map;
import java.io.Serializable;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: renamed from: j$.util.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1363u implements java.util.Map, Serializable, Map {
    private static final long serialVersionUID = -1034234728574286014L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map f29637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient java.util.Set f29638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C1362t f29639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient java.util.Collection f29640d;

    public C1363u(java.util.Map map) {
        map.getClass();
        this.f29637a = map;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f29637a.size();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f29637a.isEmpty();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f29637a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f29637a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f29637a.get(obj);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
        if (this.f29638b == null) {
            this.f29638b = DesugarCollections.unmodifiableSet(this.f29637a.keySet());
        }
        return this.f29638b;
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
        if (this.f29639c == null) {
            this.f29639c = new C1362t(this.f29637a.entrySet());
        }
        return this.f29639c;
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
        if (this.f29640d == null) {
            this.f29640d = DesugarCollections.unmodifiableCollection(this.f29637a.values());
        }
        return this.f29640d;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || this.f29637a.equals(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f29637a.hashCode();
    }

    public final String toString() {
        return this.f29637a.toString();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        return Map.EL.getOrDefault(this.f29637a, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        Map.EL.forEach(this.f29637a, biConsumer);
    }

    @Override // java.util.Map, j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }
}
