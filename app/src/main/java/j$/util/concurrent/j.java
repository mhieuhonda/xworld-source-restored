package j$.util.concurrent;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f29090c;

    public j(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f29088a = obj;
        this.f29089b = obj2;
        this.f29090c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f29088a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f29089b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f29088a.hashCode() ^ this.f29089b.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.P(this.f29088a, this.f29089b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f29088a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f29089b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f29089b;
        this.f29089b = obj;
        this.f29090c.put(this.f29088a, obj);
        return obj2;
    }
}
