package j$.util;

import j$.util.Map;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: renamed from: j$.util.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1222j implements java.util.Map, Serializable, Map {
    private static final long serialVersionUID = 1978198479659022715L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map f29172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1222j f29173b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C1224l f29174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient C1224l f29175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient C1220h f29176e;

    public C1222j(java.util.Map map) {
        this.f29172a = (java.util.Map) Objects.requireNonNull(map);
    }

    @Override // java.util.Map
    public final int size() {
        int size;
        synchronized (this.f29173b) {
            size = this.f29172a.size();
        }
        return size;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f29173b) {
            zIsEmpty = this.f29172a.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        boolean zContainsKey;
        synchronized (this.f29173b) {
            zContainsKey = this.f29172a.containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        boolean zContainsValue;
        synchronized (this.f29173b) {
            zContainsValue = this.f29172a.containsValue(obj);
        }
        return zContainsValue;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        synchronized (this.f29173b) {
            obj2 = this.f29172a.get(obj);
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object objPut;
        synchronized (this.f29173b) {
            objPut = this.f29172a.put(obj, obj2);
        }
        return objPut;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Object objRemove;
        synchronized (this.f29173b) {
            objRemove = this.f29172a.remove(obj);
        }
        return objRemove;
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        synchronized (this.f29173b) {
            this.f29172a.putAll(map);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        synchronized (this.f29173b) {
            this.f29172a.clear();
        }
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
        C1224l c1224l;
        synchronized (this.f29173b) {
            try {
                if (this.f29174c == null) {
                    this.f29174c = new C1224l(this.f29172a.keySet(), this.f29173b);
                }
                c1224l = this.f29174c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1224l;
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
        C1224l c1224l;
        synchronized (this.f29173b) {
            try {
                if (this.f29175d == null) {
                    this.f29175d = new C1224l(this.f29172a.entrySet(), this.f29173b);
                }
                c1224l = this.f29175d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1224l;
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
        C1220h c1220h;
        synchronized (this.f29173b) {
            try {
                if (this.f29176e == null) {
                    this.f29176e = new C1220h(this.f29172a.values(), this.f29173b);
                }
                c1220h = this.f29176e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1220h;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f29173b) {
            zEquals = this.f29172a.equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int iHashCode;
        synchronized (this.f29173b) {
            iHashCode = this.f29172a.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        String string;
        synchronized (this.f29173b) {
            string = this.f29172a.toString();
        }
        return string;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object orDefault;
        synchronized (this.f29173b) {
            orDefault = Map.EL.getOrDefault(this.f29172a, obj, obj2);
        }
        return orDefault;
    }

    @Override // java.util.Map, j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        synchronized (this.f29173b) {
            Map.EL.forEach(this.f29172a, biConsumer);
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        synchronized (this.f29173b) {
            Map.EL.replaceAll(this.f29172a, biFunction);
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object objPutIfAbsent;
        synchronized (this.f29173b) {
            objPutIfAbsent = Map.EL.putIfAbsent(this.f29172a, obj, obj2);
        }
        return objPutIfAbsent;
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        boolean zRemove;
        synchronized (this.f29173b) {
            zRemove = Map.EL.remove(this.f29172a, obj, obj2);
        }
        return zRemove;
    }

    @Override // java.util.Map, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        boolean zReplace;
        synchronized (this.f29173b) {
            zReplace = Map.EL.replace(this.f29172a, obj, obj2, obj3);
        }
        return zReplace;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object objReplace;
        synchronized (this.f29173b) {
            objReplace = Map.EL.replace(this.f29172a, obj, obj2);
        }
        return objReplace;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        Object objComputeIfAbsent;
        synchronized (this.f29173b) {
            objComputeIfAbsent = Map.EL.computeIfAbsent(this.f29172a, obj, function);
        }
        return objComputeIfAbsent;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object objComputeIfPresent;
        synchronized (this.f29173b) {
            objComputeIfPresent = Map.EL.computeIfPresent(this.f29172a, obj, biFunction);
        }
        return objComputeIfPresent;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Object objCompute;
        synchronized (this.f29173b) {
            objCompute = Map.EL.compute(this.f29172a, obj, biFunction);
        }
        return objCompute;
    }

    @Override // java.util.Map, j$.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object objMerge;
        synchronized (this.f29173b) {
            objMerge = Map.EL.merge(this.f29172a, obj, obj2, biFunction);
        }
        return objMerge;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        synchronized (this.f29173b) {
            objectOutputStream.defaultWriteObject();
        }
    }
}
