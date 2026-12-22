package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.d entrySet;
    final g header;
    private LinkedHashTreeMap<K, V>.e keySet;
    int modCount;
    int size;
    g[] table;
    int threshold;

    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f17426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17429d;

        public void a(g gVar) {
            gVar.f17441c = null;
            gVar.f17439a = null;
            gVar.f17440b = null;
            gVar.f17447i = 1;
            int i10 = this.f17427b;
            if (i10 > 0) {
                int i11 = this.f17429d;
                if ((i11 & 1) == 0) {
                    this.f17429d = i11 + 1;
                    this.f17427b = i10 - 1;
                    this.f17428c++;
                }
            }
            gVar.f17439a = this.f17426a;
            this.f17426a = gVar;
            int i12 = this.f17429d;
            int i13 = i12 + 1;
            this.f17429d = i13;
            int i14 = this.f17427b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.f17429d = i12 + 2;
                this.f17427b = i14 - 1;
                this.f17428c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.f17429d & i16) != i16) {
                    return;
                }
                int i17 = this.f17428c;
                if (i17 == 0) {
                    g gVar2 = this.f17426a;
                    g gVar3 = gVar2.f17439a;
                    g gVar4 = gVar3.f17439a;
                    gVar3.f17439a = gVar4.f17439a;
                    this.f17426a = gVar3;
                    gVar3.f17440b = gVar4;
                    gVar3.f17441c = gVar2;
                    gVar3.f17447i = gVar2.f17447i + 1;
                    gVar4.f17439a = gVar3;
                    gVar2.f17439a = gVar3;
                } else if (i17 == 1) {
                    g gVar5 = this.f17426a;
                    g gVar6 = gVar5.f17439a;
                    this.f17426a = gVar6;
                    gVar6.f17441c = gVar5;
                    gVar6.f17447i = gVar5.f17447i + 1;
                    gVar5.f17439a = gVar6;
                    this.f17428c = 0;
                } else if (i17 == 2) {
                    this.f17428c = 0;
                }
                i15 *= 2;
            }
        }

        public void b(int i10) {
            this.f17427b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
            this.f17429d = 0;
            this.f17428c = 0;
            this.f17426a = null;
        }

        public g c() {
            g gVar = this.f17426a;
            if (gVar.f17439a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f17430a;

        public void a(g gVar) {
            g gVar2 = null;
            while (gVar != null) {
                gVar.f17439a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f17440b;
            }
            this.f17430a = gVar2;
        }

        public g next() {
            g gVar = this.f17430a;
            if (gVar == null) {
                return null;
            }
            g gVar2 = gVar.f17439a;
            gVar.f17439a = null;
            g gVar3 = gVar.f17441c;
            while (true) {
                g gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f17430a = gVar4;
                    return gVar;
                }
                gVar2.f17439a = gVar4;
                gVar3 = gVar2.f17440b;
            }
        }
    }

    public final class d extends AbstractSet {

        public class a extends f {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g gVarFindByEntry;
            if (!(obj instanceof Map.Entry) || (gVarFindByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(gVarFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public final class e extends AbstractSet {

        public class a extends f {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return (K) a().f17444f;
            }
        }

        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public abstract class f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f17435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f17436b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17437c;

        public f() {
            this.f17435a = LinkedHashTreeMap.this.header.f17442d;
            this.f17437c = LinkedHashTreeMap.this.modCount;
        }

        public final g a() {
            g gVar = this.f17435a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (gVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f17437c) {
                throw new ConcurrentModificationException();
            }
            this.f17435a = gVar.f17442d;
            this.f17436b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f17435a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g gVar = this.f17436b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.removeInternal(gVar, true);
            this.f17436b = null;
            this.f17437c = LinkedHashTreeMap.this.modCount;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        g[] gVarArrDoubleCapacity = doubleCapacity(this.table);
        this.table = gVarArrDoubleCapacity;
        this.threshold = (gVarArrDoubleCapacity.length / 2) + (gVarArrDoubleCapacity.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(g gVar, boolean z10) {
        while (gVar != null) {
            g gVar2 = gVar.f17440b;
            g gVar3 = gVar.f17441c;
            int i10 = gVar2 != null ? gVar2.f17447i : 0;
            int i11 = gVar3 != null ? gVar3.f17447i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                g gVar4 = gVar3.f17440b;
                g gVar5 = gVar3.f17441c;
                int i13 = (gVar4 != null ? gVar4.f17447i : 0) - (gVar5 != null ? gVar5.f17447i : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    rotateLeft(gVar);
                } else {
                    rotateRight(gVar3);
                    rotateLeft(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                g gVar6 = gVar2.f17440b;
                g gVar7 = gVar2.f17441c;
                int i14 = (gVar6 != null ? gVar6.f17447i : 0) - (gVar7 != null ? gVar7.f17447i : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    rotateRight(gVar);
                } else {
                    rotateLeft(gVar2);
                    rotateRight(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                gVar.f17447i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f17447i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f17439a;
        }
    }

    private void replaceInParent(g gVar, g gVar2) {
        g gVar3 = gVar.f17439a;
        gVar.f17439a = null;
        if (gVar2 != null) {
            gVar2.f17439a = gVar3;
        }
        if (gVar3 == null) {
            int i10 = gVar.f17445g;
            this.table[i10 & (r0.length - 1)] = gVar2;
        } else if (gVar3.f17440b == gVar) {
            gVar3.f17440b = gVar2;
        } else {
            gVar3.f17441c = gVar2;
        }
    }

    private void rotateLeft(g gVar) {
        g gVar2 = gVar.f17440b;
        g gVar3 = gVar.f17441c;
        g gVar4 = gVar3.f17440b;
        g gVar5 = gVar3.f17441c;
        gVar.f17441c = gVar4;
        if (gVar4 != null) {
            gVar4.f17439a = gVar;
        }
        replaceInParent(gVar, gVar3);
        gVar3.f17440b = gVar;
        gVar.f17439a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f17447i : 0, gVar4 != null ? gVar4.f17447i : 0) + 1;
        gVar.f17447i = iMax;
        gVar3.f17447i = Math.max(iMax, gVar5 != null ? gVar5.f17447i : 0) + 1;
    }

    private void rotateRight(g gVar) {
        g gVar2 = gVar.f17440b;
        g gVar3 = gVar.f17441c;
        g gVar4 = gVar2.f17440b;
        g gVar5 = gVar2.f17441c;
        gVar.f17440b = gVar5;
        if (gVar5 != null) {
            gVar5.f17439a = gVar;
        }
        replaceInParent(gVar, gVar2);
        gVar2.f17441c = gVar;
        gVar.f17439a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f17447i : 0, gVar5 != null ? gVar5.f17447i : 0) + 1;
        gVar.f17447i = iMax;
        gVar2.f17447i = Math.max(iMax, gVar4 != null ? gVar4.f17447i : 0) + 1;
    }

    private static int secondaryHash(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g gVar = this.header;
        g gVar2 = gVar.f17442d;
        while (gVar2 != gVar) {
            g gVar3 = gVar2.f17442d;
            gVar2.f17443e = null;
            gVar2.f17442d = null;
            gVar2 = gVar3;
        }
        gVar.f17443e = gVar;
        gVar.f17442d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.d dVar = this.entrySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.d dVar2 = new d();
        this.entrySet = dVar2;
        return dVar2;
    }

    public g find(K k10, boolean z10) {
        int iCompareTo;
        g gVar;
        Comparator<? super K> comparator = this.comparator;
        g[] gVarArr = this.table;
        int iSecondaryHash = secondaryHash(k10.hashCode());
        int length = (gVarArr.length - 1) & iSecondaryHash;
        g gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f17444f) : comparator.compare(k10, (Object) gVar2.f17444f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g gVar3 = iCompareTo < 0 ? gVar2.f17440b : gVar2.f17441c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i10 = iCompareTo;
        if (!z10) {
            return null;
        }
        g gVar4 = this.header;
        if (gVar2 != null) {
            g gVar5 = gVar2;
            gVar = new g(gVar5, k10, iSecondaryHash, gVar4, gVar4.f17443e);
            if (i10 < 0) {
                gVar5.f17440b = gVar;
            } else {
                gVar5.f17441c = gVar;
            }
            rebalance(gVar5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            gVar = new g(gVar2, k10, iSecondaryHash, gVar4, gVar4.f17443e);
            gVarArr[length] = gVar;
        }
        int i11 = this.size;
        this.size = i11 + 1;
        if (i11 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return gVar;
    }

    public g findByEntry(Map.Entry<?, ?> entry) {
        g gVarFindByObject = findByObject(entry.getKey());
        if (gVarFindByObject == null || !equal(gVarFindByObject.f17446h, entry.getValue())) {
            return null;
        }
        return gVarFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            return (V) gVarFindByObject.f17446h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.e eVar = this.keySet;
        if (eVar != null) {
            return eVar;
        }
        LinkedHashTreeMap<K, V>.e eVar2 = new e();
        this.keySet = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        g gVarFind = find(k10, true);
        V v11 = (V) gVarFind.f17446h;
        gVarFind.f17446h = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g gVarRemoveInternalByKey = removeInternalByKey(obj);
        if (gVarRemoveInternalByKey != null) {
            return (V) gVarRemoveInternalByKey.f17446h;
        }
        return null;
    }

    public void removeInternal(g gVar, boolean z10) {
        int i10;
        if (z10) {
            g gVar2 = gVar.f17443e;
            gVar2.f17442d = gVar.f17442d;
            gVar.f17442d.f17443e = gVar2;
            gVar.f17443e = null;
            gVar.f17442d = null;
        }
        g gVar3 = gVar.f17440b;
        g gVar4 = gVar.f17441c;
        g gVar5 = gVar.f17439a;
        int i11 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                replaceInParent(gVar, gVar3);
                gVar.f17440b = null;
            } else if (gVar4 != null) {
                replaceInParent(gVar, gVar4);
                gVar.f17441c = null;
            } else {
                replaceInParent(gVar, null);
            }
            rebalance(gVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        g gVarLast = gVar3.f17447i > gVar4.f17447i ? gVar3.last() : gVar4.first();
        removeInternal(gVarLast, false);
        g gVar6 = gVar.f17440b;
        if (gVar6 != null) {
            i10 = gVar6.f17447i;
            gVarLast.f17440b = gVar6;
            gVar6.f17439a = gVarLast;
            gVar.f17440b = null;
        } else {
            i10 = 0;
        }
        g gVar7 = gVar.f17441c;
        if (gVar7 != null) {
            i11 = gVar7.f17447i;
            gVarLast.f17441c = gVar7;
            gVar7.f17439a = gVarLast;
            gVar.f17441c = null;
        }
        gVarLast.f17447i = Math.max(i10, i11) + 1;
        replaceInParent(gVar, gVarLast);
    }

    public g removeInternalByKey(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            removeInternal(gVarFindByObject, true);
        }
        return gVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new g();
        g[] gVarArr = new g[16];
        this.table = gVarArr;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    public static <K, V> g[] doubleCapacity(g[] gVarArr) {
        int length = gVarArr.length;
        g[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i10 = 0; i10 < length; i10++) {
            g gVar = gVarArr[i10];
            if (gVar != null) {
                cVar.a(gVar);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    g next = cVar.next();
                    if (next == null) {
                        break;
                    }
                    if ((next.f17445g & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                bVar.b(i11);
                bVar2.b(i12);
                cVar.a(gVar);
                while (true) {
                    g next2 = cVar.next();
                    if (next2 == null) {
                        break;
                    }
                    if ((next2.f17445g & length) == 0) {
                        bVar.a(next2);
                    } else {
                        bVar2.a(next2);
                    }
                }
                gVarArr2[i10] = i11 > 0 ? bVar.c() : null;
                gVarArr2[i10 + length] = i12 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    public static final class g implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f17439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f17440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g f17441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g f17442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f17443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Object f17444f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f17445g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f17446h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17447i;

        public g() {
            this.f17444f = null;
            this.f17445g = -1;
            this.f17443e = this;
            this.f17442d = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f17444f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f17446h;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public g first() {
            g gVar = this;
            for (g gVar2 = this.f17440b; gVar2 != null; gVar2 = gVar2.f17440b) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f17444f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f17446h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f17444f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f17446h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        public g last() {
            g gVar = this;
            for (g gVar2 = this.f17441c; gVar2 != null; gVar2 = gVar2.f17441c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f17446h;
            this.f17446h = obj;
            return obj2;
        }

        public String toString() {
            return this.f17444f + "=" + this.f17446h;
        }

        public g(g gVar, Object obj, int i10, g gVar2, g gVar3) {
            this.f17439a = gVar;
            this.f17444f = obj;
            this.f17445g = i10;
            this.f17447i = 1;
            this.f17442d = gVar2;
            this.f17443e = gVar3;
            gVar3.f17442d = this;
            gVar2.f17443e = this;
        }
    }
}
