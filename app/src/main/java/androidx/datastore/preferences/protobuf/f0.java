package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class f0 extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f13362d;

    public static class b implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry f13363a;

        public f0 getField() {
            return (f0) this.f13363a.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f13363a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            f0 f0Var = (f0) this.f13363a.getValue();
            if (f0Var == null) {
                return null;
            }
            return f0Var.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof t0) {
                return ((f0) this.f13363a.getValue()).setValue((t0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry entry) {
            this.f13363a = entry;
        }
    }

    public static class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator f13364a;

        public c(Iterator<Map.Entry<Object, Object>> it) {
            this.f13364a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13364a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f13364a.remove();
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            Map.Entry<Object, Object> entry = (Map.Entry) this.f13364a.next();
            return entry.getValue() instanceof f0 ? new b(entry) : entry;
        }
    }

    public f0(t0 t0Var, o oVar, ByteString byteString) {
        super(oVar, byteString);
        this.f13362d = t0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.value == this.f13362d;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public t0 getValue() {
        return getValue(this.f13362d);
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
