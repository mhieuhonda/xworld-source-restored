package kotlin.reflect.jvm.internal.impl.protobuf;

import j$.util.DesugarCollections;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.reflect.jvm.internal.impl.protobuf.g;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f31833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f31834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile e f31836e;

    public static class a extends s {
        public a(int i10) {
            super(i10, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.s
        public void makeImmutable() {
            if (!isImmutable()) {
                for (int i10 = 0; i10 < getNumArrayEntries(); i10++) {
                    Map.Entry<Comparable<Object>, Object> arrayEntryAt = getArrayEntryAt(i10);
                    if (((g.b) arrayEntryAt.getKey()).isRepeated()) {
                        arrayEntryAt.setValue(DesugarCollections.unmodifiableList((List) arrayEntryAt.getValue()));
                    }
                }
                for (Map.Entry<Comparable<Object>, Object> entry : getOverflowEntries()) {
                    if (((g.b) entry.getKey()).isRepeated()) {
                        entry.setValue(DesugarCollections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.makeImmutable();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.s, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable<Object>) obj, obj2);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Iterator f31837a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Iterable f31838b = new C0450b();

        public static class a implements Iterator {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$b$b, reason: collision with other inner class name */
        public static class C0450b implements Iterable {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f31837a;
            }
        }

        public static Iterable b() {
            return f31838b;
        }
    }

    public class c implements Comparable, Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparable f31839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f31840b;

        public c(s sVar, Map.Entry entry) {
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
            return a(this.f31839a, entry.getKey()) && a(this.f31840b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f31840b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f31839a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f31840b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            s.this.f();
            Object obj2 = this.f31840b;
            this.f31840b = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f31839a);
            String strValueOf2 = String.valueOf(this.f31840b);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        public c(Comparable comparable, Object obj) {
            this.f31839a = comparable;
            this.f31840b = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(kotlin.reflect.jvm.internal.impl.protobuf.s.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        public Comparable<Object> getKey() {
            return this.f31839a;
        }
    }

    public class d implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator f31844c;

        public d() {
            this.f31842a = -1;
        }

        public final Iterator a() {
            if (this.f31844c == null) {
                this.f31844c = s.this.f31834c.entrySet().iterator();
            }
            return this.f31844c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31842a + 1 < s.this.f31833b.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f31843b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f31843b = false;
            s.this.f();
            if (this.f31842a >= s.this.f31833b.size()) {
                a().remove();
                return;
            }
            s sVar = s.this;
            int i10 = this.f31842a;
            this.f31842a = i10 - 1;
            sVar.j(i10);
        }

        @Override // java.util.Iterator
        public Map.Entry<Comparable<Object>, Object> next() {
            this.f31843b = true;
            int i10 = this.f31842a + 1;
            this.f31842a = i10;
            return i10 < s.this.f31833b.size() ? (Map.Entry) s.this.f31833b.get(this.f31842a) : (Map.Entry) a().next();
        }

        public /* synthetic */ d(s sVar, a aVar) {
            this();
        }
    }

    public class e extends AbstractSet {
        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = s.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
            return new d(s.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            s.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s.this.size();
        }

        public /* synthetic */ e(s sVar, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Map.Entry<Comparable<Object>, Object> entry) {
            if (contains(entry)) {
                return false;
            }
            s.this.put(entry.getKey(), entry.getValue());
            return true;
        }
    }

    public /* synthetic */ s(int i10, a aVar) {
        this(i10);
    }

    public static s i(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (!this.f31833b.isEmpty()) {
            this.f31833b.clear();
        }
        if (this.f31834c.isEmpty()) {
            return;
        }
        this.f31834c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f31834c.containsKey(comparable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f31833b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f31833b
            java.lang.Object r2 = r2.get(r1)
            kotlin.reflect.jvm.internal.impl.protobuf.s$c r2 = (kotlin.reflect.jvm.internal.impl.protobuf.s.c) r2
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
            java.util.List r3 = r4.f31833b
            java.lang.Object r3 = r3.get(r2)
            kotlin.reflect.jvm.internal.impl.protobuf.s$c r3 = (kotlin.reflect.jvm.internal.impl.protobuf.s.c) r3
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.s.e(java.lang.Comparable):int");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Comparable<Object>, Object>> entrySet() {
        if (this.f31836e == null) {
            this.f31836e = new e(this, null);
        }
        return this.f31836e;
    }

    public final void f() {
        if (this.f31835d) {
            throw new UnsupportedOperationException();
        }
    }

    public final void g() {
        f();
        if (!this.f31833b.isEmpty() || (this.f31833b instanceof ArrayList)) {
            return;
        }
        this.f31833b = new ArrayList(this.f31832a);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((c) this.f31833b.get(iE)).getValue() : this.f31834c.get(comparable);
    }

    public Map.Entry<Comparable<Object>, Object> getArrayEntryAt(int i10) {
        return (Map.Entry) this.f31833b.get(i10);
    }

    public int getNumArrayEntries() {
        return this.f31833b.size();
    }

    public Iterable<Map.Entry<Comparable<Object>, Object>> getOverflowEntries() {
        return this.f31834c.isEmpty() ? b.b() : this.f31834c.entrySet();
    }

    public final SortedMap h() {
        f();
        if (this.f31834c.isEmpty() && !(this.f31834c instanceof TreeMap)) {
            this.f31834c = new TreeMap();
        }
        return (SortedMap) this.f31834c;
    }

    public boolean isImmutable() {
        return this.f31835d;
    }

    public final Object j(int i10) {
        f();
        Object value = ((c) this.f31833b.remove(i10)).getValue();
        if (!this.f31834c.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            this.f31833b.add(new c(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    public void makeImmutable() {
        if (this.f31835d) {
            return;
        }
        this.f31834c = this.f31834c.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f31834c);
        this.f31835d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return j(iE);
        }
        if (this.f31834c.isEmpty()) {
            return null;
        }
        return this.f31834c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f31833b.size() + this.f31834c.size();
    }

    public s(int i10) {
        this.f31832a = i10;
        this.f31833b = Collections.EMPTY_LIST;
        this.f31834c = Collections.EMPTY_MAP;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Comparable<Object> comparable, Object obj) {
        f();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((c) this.f31833b.get(iE)).setValue(obj);
        }
        g();
        int i10 = -(iE + 1);
        if (i10 >= this.f31832a) {
            return h().put(comparable, obj);
        }
        int size = this.f31833b.size();
        int i11 = this.f31832a;
        if (size == i11) {
            c cVar = (c) this.f31833b.remove(i11 - 1);
            h().put(cVar.getKey(), cVar.getValue());
        }
        this.f31833b.add(i10, new c(comparable, obj));
        return null;
    }
}
