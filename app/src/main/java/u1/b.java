package u1;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import u1.b.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f46629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f46630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f46631c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46632d = 0;

    public static class a extends e {
        public a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u1.b.e
        public c a(c cVar) {
            return cVar.f46636d;
        }

        @Override // u1.b.e
        public c b(c cVar) {
            return cVar.f46635c;
        }
    }

    /* JADX INFO: renamed from: u1.b$b, reason: collision with other inner class name */
    public static class C0685b extends e {
        public C0685b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u1.b.e
        public c a(c cVar) {
            return cVar.f46635c;
        }

        @Override // u1.b.e
        public c b(c cVar) {
            return cVar.f46636d;
        }
    }

    public static class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f46633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f46634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f46635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f46636d;

        public c(Object obj, Object obj2) {
            this.f46633a = obj;
            this.f46634b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f46633a.equals(cVar.f46633a) && this.f46634b.equals(cVar.f46634b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public Object getKey() {
            return this.f46633a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public Object getValue() {
            return this.f46634b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f46633a.hashCode() ^ this.f46634b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f46633a + "=" + this.f46634b;
        }
    }

    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f46637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f46638b = true;

        public d() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f46638b) {
                return b.this.f46629a != null;
            }
            c cVar = this.f46637a;
            return (cVar == null || cVar.f46635c == null) ? false : true;
        }

        @Override // u1.b.f
        public void supportRemove(c cVar) {
            c cVar2 = this.f46637a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f46636d;
                this.f46637a = cVar3;
                this.f46638b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            if (this.f46638b) {
                this.f46638b = false;
                this.f46637a = b.this.f46629a;
            } else {
                c cVar = this.f46637a;
                this.f46637a = cVar != null ? cVar.f46635c : null;
            }
            return this.f46637a;
        }
    }

    public static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f46640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f46641b;

        public e(c cVar, c cVar2) {
            this.f46640a = cVar2;
            this.f46641b = cVar;
        }

        public abstract c a(c cVar);

        public abstract c b(c cVar);

        public final c c() {
            c cVar = this.f46641b;
            c cVar2 = this.f46640a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return b(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f46641b != null;
        }

        @Override // u1.b.f
        public void supportRemove(@NonNull c cVar) {
            if (this.f46640a == cVar && cVar == this.f46641b) {
                this.f46641b = null;
                this.f46640a = null;
            }
            c cVar2 = this.f46640a;
            if (cVar2 == cVar) {
                this.f46640a = a(cVar2);
            }
            if (this.f46641b == cVar) {
                this.f46641b = c();
            }
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            c cVar = this.f46641b;
            this.f46641b = c();
            return cVar;
        }
    }

    public static abstract class f {
        public abstract void supportRemove(c cVar);
    }

    public c b(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f46632d++;
        c cVar2 = this.f46630b;
        if (cVar2 == null) {
            this.f46629a = cVar;
            this.f46630b = cVar;
            return cVar;
        }
        cVar2.f46635c = cVar;
        cVar.f46636d = cVar2;
        this.f46630b = cVar;
        return cVar;
    }

    @NonNull
    public Iterator<Map.Entry<Object, Object>> descendingIterator() {
        C0685b c0685b = new C0685b(this.f46630b, this.f46629a);
        this.f46631c.put(c0685b, Boolean.FALSE);
        return c0685b;
    }

    public Map.Entry<Object, Object> eldest() {
        return this.f46629a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<Object, Object>> it = iterator();
        Iterator<Map.Entry<Object, Object>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<Object, Object> next = it.next();
            Map.Entry<Object, Object> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public c get(Object obj) {
        c cVar = this.f46629a;
        while (cVar != null && !cVar.f46633a.equals(obj)) {
            cVar = cVar.f46635c;
        }
        return cVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<Object, Object>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<Object, Object>> iterator() {
        a aVar = new a(this.f46629a, this.f46630b);
        this.f46631c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    @NonNull
    public d iteratorWithAdditions() {
        d dVar = new d();
        this.f46631c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<Object, Object> newest() {
        return this.f46630b;
    }

    public Object putIfAbsent(@NonNull Object obj, @NonNull Object obj2) {
        c cVar = get(obj);
        if (cVar != null) {
            return cVar.f46634b;
        }
        b(obj, obj2);
        return null;
    }

    public Object remove(@NonNull Object obj) {
        c cVar = get(obj);
        if (cVar == null) {
            return null;
        }
        this.f46632d--;
        if (!this.f46631c.isEmpty()) {
            Iterator it = this.f46631c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).supportRemove(cVar);
            }
        }
        c cVar2 = cVar.f46636d;
        if (cVar2 != null) {
            cVar2.f46635c = cVar.f46635c;
        } else {
            this.f46629a = cVar.f46635c;
        }
        c cVar3 = cVar.f46635c;
        if (cVar3 != null) {
            cVar3.f46636d = cVar2;
        } else {
            this.f46630b = cVar2;
        }
        cVar.f46635c = null;
        cVar.f46636d = null;
        return cVar.f46634b;
    }

    public int size() {
        return this.f46632d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator<Map.Entry<Object, Object>> it = iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
