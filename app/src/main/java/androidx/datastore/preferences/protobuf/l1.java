package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t;
import j$.util.DesugarCollections;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l1 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f13444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f13445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile f f13447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f13448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile c f13449f;

    public class a extends l1 {
        public a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.l1
        public void makeImmutable() {
            if (!isImmutable()) {
                for (int i10 = 0; i10 < getNumArrayEntries(); i10++) {
                    Map.Entry<Comparable<Object>, Object> arrayEntryAt = getArrayEntryAt(i10);
                    if (((t.c) arrayEntryAt.getKey()).isRepeated()) {
                        arrayEntryAt.setValue(DesugarCollections.unmodifiableList((List) arrayEntryAt.getValue()));
                    }
                }
                for (Map.Entry<Comparable<Object>, Object> entry : getOverflowEntries()) {
                    if (((t.c) entry.getKey()).isRepeated()) {
                        entry.setValue(DesugarCollections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.makeImmutable();
        }

        @Override // androidx.datastore.preferences.protobuf.l1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable<Object>) obj, obj2);
        }
    }

    public class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator f13451b;

        public b() {
            this.f13450a = l1.this.f13444a.size();
        }

        public final Iterator a() {
            if (this.f13451b == null) {
                this.f13451b = l1.this.f13448e.entrySet().iterator();
            }
            return this.f13451b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f13450a;
            return (i10 > 0 && i10 <= l1.this.f13444a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Map.Entry<Comparable<Object>, Object> next() {
            if (a().hasNext()) {
                return (Map.Entry) a().next();
            }
            List list = l1.this.f13444a;
            int i10 = this.f13450a - 1;
            this.f13450a = i10;
            return (Map.Entry) list.get(i10);
        }

        public /* synthetic */ b(l1 l1Var, a aVar) {
            this();
        }
    }

    public class c extends f {
        public c() {
            super(l1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.l1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
            return new b(l1.this, null);
        }

        public /* synthetic */ c(l1 l1Var, a aVar) {
            this();
        }
    }

    public class d implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparable f13454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f13455b;

        public d(l1 l1Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        public final boolean a(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a(this.f13454a, entry.getKey()) && a(this.f13455b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13455b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f13454a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f13455b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            l1.this.g();
            Object obj2 = this.f13455b;
            this.f13455b = obj;
            return obj2;
        }

        public String toString() {
            return this.f13454a + "=" + this.f13455b;
        }

        public d(Comparable comparable, Object obj) {
            this.f13454a = comparable;
            this.f13455b = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(androidx.datastore.preferences.protobuf.l1.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public Comparable<Object> getKey() {
            return this.f13454a;
        }
    }

    public class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator f13459c;

        public e() {
            this.f13457a = -1;
        }

        public final Iterator a() {
            if (this.f13459c == null) {
                this.f13459c = l1.this.f13445b.entrySet().iterator();
            }
            return this.f13459c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13457a + 1 < l1.this.f13444a.size() || (!l1.this.f13445b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f13458b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f13458b = false;
            l1.this.g();
            if (this.f13457a >= l1.this.f13444a.size()) {
                a().remove();
                return;
            }
            l1 l1Var = l1.this;
            int i10 = this.f13457a;
            this.f13457a = i10 - 1;
            l1Var.l(i10);
        }

        @Override // java.util.Iterator
        public Map.Entry<Comparable<Object>, Object> next() {
            this.f13458b = true;
            int i10 = this.f13457a + 1;
            this.f13457a = i10;
            return i10 < l1.this.f13444a.size() ? (Map.Entry) l1.this.f13444a.get(this.f13457a) : (Map.Entry) a().next();
        }

        public /* synthetic */ e(l1 l1Var, a aVar) {
            this();
        }
    }

    public class f extends AbstractSet {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            l1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = l1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
            return new e(l1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            l1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return l1.this.size();
        }

        public /* synthetic */ f(l1 l1Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Map.Entry<Comparable<Object>, Object> entry) {
            if (contains(entry)) {
                return false;
            }
            l1.this.put(entry.getKey(), entry.getValue());
            return true;
        }
    }

    public /* synthetic */ l1(a aVar) {
        this();
    }

    public static l1 k() {
        return new a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f13444a.isEmpty()) {
            this.f13444a.clear();
        }
        if (this.f13445b.isEmpty()) {
            return;
        }
        this.f13445b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f13445b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Comparable<Object>, Object>> entrySet() {
        if (this.f13447d == null) {
            this.f13447d = new f(this, null);
        }
        return this.f13447d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return super.equals(obj);
        }
        l1 l1Var = (l1) obj;
        int size = size();
        if (size != l1Var.size()) {
            return false;
        }
        int numArrayEntries = getNumArrayEntries();
        if (numArrayEntries != l1Var.getNumArrayEntries()) {
            return entrySet().equals(l1Var.entrySet());
        }
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            if (!getArrayEntryAt(i10).equals(l1Var.getArrayEntryAt(i10))) {
                return false;
            }
        }
        if (numArrayEntries != size) {
            return this.f13445b.equals(l1Var.f13445b);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f13444a
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f13444a
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.l1$d r2 = (androidx.datastore.preferences.protobuf.l1.d) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f13444a
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.l1$d r3 = (androidx.datastore.preferences.protobuf.l1.d) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l1.f(java.lang.Comparable):int");
    }

    public final void g() {
        if (this.f13446c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((d) this.f13444a.get(iF)).getValue() : this.f13445b.get(comparable);
    }

    public Map.Entry<Comparable<Object>, Object> getArrayEntryAt(int i10) {
        return (Map.Entry) this.f13444a.get(i10);
    }

    public int getNumArrayEntries() {
        return this.f13444a.size();
    }

    public int getNumOverflowEntries() {
        return this.f13445b.size();
    }

    public Iterable<Map.Entry<Comparable<Object>, Object>> getOverflowEntries() {
        return this.f13445b.isEmpty() ? Collections.EMPTY_SET : this.f13445b.entrySet();
    }

    public Set h() {
        if (this.f13449f == null) {
            this.f13449f = new c(this, null);
        }
        return this.f13449f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int numArrayEntries = getNumArrayEntries();
        int iHashCode = 0;
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            iHashCode += ((d) this.f13444a.get(i10)).hashCode();
        }
        return getNumOverflowEntries() > 0 ? iHashCode + this.f13445b.hashCode() : iHashCode;
    }

    public final void i() {
        g();
        if (!this.f13444a.isEmpty() || (this.f13444a instanceof ArrayList)) {
            return;
        }
        this.f13444a = new ArrayList(16);
    }

    public boolean isImmutable() {
        return this.f13446c;
    }

    public final SortedMap j() {
        g();
        if (this.f13445b.isEmpty() && !(this.f13445b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f13445b = treeMap;
            this.f13448e = treeMap.descendingMap();
        }
        return (SortedMap) this.f13445b;
    }

    public final Object l(int i10) {
        g();
        Object value = ((d) this.f13444a.remove(i10)).getValue();
        if (!this.f13445b.isEmpty()) {
            Iterator it = j().entrySet().iterator();
            this.f13444a.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    public void makeImmutable() {
        if (this.f13446c) {
            return;
        }
        this.f13445b = this.f13445b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f13445b);
        this.f13448e = this.f13448e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f13448e);
        this.f13446c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return l(iF);
        }
        if (this.f13445b.isEmpty()) {
            return null;
        }
        return this.f13445b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f13444a.size() + this.f13445b.size();
    }

    public l1() {
        this.f13444a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f13445b = map;
        this.f13448e = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Comparable<Object> comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((d) this.f13444a.get(iF)).setValue(obj);
        }
        i();
        int i10 = -(iF + 1);
        if (i10 >= 16) {
            return j().put(comparable, obj);
        }
        if (this.f13444a.size() == 16) {
            d dVar = (d) this.f13444a.remove(15);
            j().put(dVar.getKey(), dVar.getValue());
        }
        this.f13444a.add(i10, new d(comparable, obj));
        return null;
    }
}
