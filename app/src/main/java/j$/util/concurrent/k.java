package j$.util.concurrent;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f29093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile k f29094d;

    public k(int i10, Object obj, Object obj2) {
        this.f29091a = i10;
        this.f29092b = obj;
        this.f29093c = obj2;
    }

    public k(int i10, Object obj, Object obj2, k kVar) {
        this(i10, obj, obj2);
        this.f29094d = kVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f29092b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f29093c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f29092b.hashCode() ^ this.f29093c.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.P(this.f29092b, this.f29093c);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f29092b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f29093c;
        return value == obj3 || value.equals(obj3);
    }

    public k a(int i10, Object obj) {
        Object obj2;
        k kVar = this;
        do {
            if (kVar.f29091a == i10 && ((obj2 = kVar.f29092b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return kVar;
            }
            kVar = kVar.f29094d;
        } while (kVar != null);
        return null;
    }
}
