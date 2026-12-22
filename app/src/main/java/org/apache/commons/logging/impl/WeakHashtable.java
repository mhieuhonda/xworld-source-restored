package org.apache.commons.logging.impl;

import j$.util.DesugarCollections;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class WeakHashtable extends Hashtable {
    private static final int MAX_CHANGES_BEFORE_PURGE = 100;
    private static final int PARTIAL_PURGE_COUNT = 10;
    private static final long serialVersionUID = -1546036869799732453L;
    private final ReferenceQueue queue = new ReferenceQueue();
    private int changeCount = 0;

    public static final class a implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f34456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f34457b;

        public /* synthetic */ a(Object obj, Object obj2, org.apache.commons.logging.impl.b bVar) {
            this(obj, obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof Map.Entry)) {
                Map.Entry entry = (Map.Entry) obj;
                if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
                    if (getValue() == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (getValue().equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f34456a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f34457b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Entry.setValue is not supported.");
        }

        public a(Object obj, Object obj2) {
            this.f34456a = obj;
            this.f34457b = obj2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f34458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34459b;

        public /* synthetic */ b(Object obj, ReferenceQueue referenceQueue, org.apache.commons.logging.impl.b bVar) {
            this(obj, referenceQueue);
        }

        public final Object b() {
            return this.f34458a.get();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            Object objB = b();
            Object objB2 = bVar.b();
            return objB == null ? objB2 == null && hashCode() == bVar.hashCode() : objB.equals(objB2);
        }

        public int hashCode() {
            return this.f34459b;
        }

        public /* synthetic */ b(Object obj, org.apache.commons.logging.impl.b bVar) {
            this(obj);
        }

        public b(Object obj) {
            this.f34458a = new WeakReference(obj);
            this.f34459b = obj.hashCode();
        }

        public b(Object obj, ReferenceQueue referenceQueue) {
            this.f34458a = new c(obj, referenceQueue, this, null);
            this.f34459b = obj.hashCode();
        }
    }

    public static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f34460a;

        public /* synthetic */ c(Object obj, ReferenceQueue referenceQueue, b bVar, org.apache.commons.logging.impl.b bVar2) {
            this(obj, referenceQueue, bVar);
        }

        public final b b() {
            return this.f34460a;
        }

        public c(Object obj, ReferenceQueue referenceQueue, b bVar) {
            super(obj, referenceQueue);
            this.f34460a = bVar;
        }
    }

    private void purge() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.queue) {
            while (true) {
                try {
                    c cVar = (c) this.queue.poll();
                    if (cVar == null) {
                        break;
                    } else {
                        arrayList.add(cVar.b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            super.remove(arrayList.get(i10));
        }
    }

    private void purgeOne() {
        synchronized (this.queue) {
            try {
                c cVar = (c) this.queue.poll();
                if (cVar != null) {
                    super.remove(cVar.b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.Hashtable, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(new b(obj, (org.apache.commons.logging.impl.b) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration elements() {
        purge();
        return super.elements();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set entrySet() {
        purge();
        Set<Map.Entry> setBridge_synchronizedSet = DesugarCollections.bridge_synchronizedSet(super.entrySet(), this);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : setBridge_synchronizedSet) {
            Object objB = ((b) entry.getKey()).b();
            Object value = entry.getValue();
            if (objB != null) {
                hashSet.add(new a(objB, value, null));
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public Object get(Object obj) {
        return super.get(new b(obj, (org.apache.commons.logging.impl.b) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public boolean isEmpty() {
        purge();
        return super.isEmpty();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set keySet() {
        purge();
        Set setBridge_synchronizedSet = DesugarCollections.bridge_synchronizedSet(super.keySet(), this);
        HashSet hashSet = new HashSet();
        Iterator it = setBridge_synchronizedSet.iterator();
        while (it.hasNext()) {
            Object objB = ((b) it.next()).b();
            if (objB != null) {
                hashSet.add(objB);
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration keys() {
        purge();
        return new org.apache.commons.logging.impl.b(this, super.keys());
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        try {
            if (obj == null) {
                throw new NullPointerException("Null keys are not allowed");
            }
            if (obj2 == null) {
                throw new NullPointerException("Null values are not allowed");
            }
            int i10 = this.changeCount;
            int i11 = i10 + 1;
            this.changeCount = i11;
            if (i10 > 100) {
                purge();
                this.changeCount = 0;
            } else if (i11 % 10 == 0) {
                purgeOne();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return super.put(new b(obj, this.queue, null), obj2);
    }

    @Override // java.util.Hashtable, java.util.Map
    public void putAll(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // java.util.Hashtable
    public void rehash() {
        purge();
        super.rehash();
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object remove(Object obj) {
        try {
            int i10 = this.changeCount;
            int i11 = i10 + 1;
            this.changeCount = i11;
            if (i10 > 100) {
                purge();
                this.changeCount = 0;
            } else if (i11 % 10 == 0) {
                purgeOne();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return super.remove(new b(obj, (org.apache.commons.logging.impl.b) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public int size() {
        purge();
        return super.size();
    }

    @Override // java.util.Hashtable
    public String toString() {
        purge();
        return super.toString();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Collection values() {
        purge();
        return DesugarCollections.bridge_synchronizedCollection(super.values(), this);
    }
}
