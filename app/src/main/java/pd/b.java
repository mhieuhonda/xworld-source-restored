package pd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37507a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f37508b = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f37509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f37510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f37511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f37512d;

        public a() {
            this(null);
        }

        public void add(Object obj) {
            if (this.f37510b == null) {
                this.f37510b = new ArrayList();
            }
            this.f37510b.add(obj);
        }

        public boolean contains(Object obj) {
            List list = this.f37510b;
            return list != null && list.contains(obj);
        }

        public Object removeLast() {
            int size = size();
            if (size > 0) {
                return this.f37510b.remove(size - 1);
            }
            return null;
        }

        public int size() {
            List list = this.f37510b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public a(Object obj) {
            this.f37512d = this;
            this.f37511c = this;
            this.f37509a = obj;
        }
    }

    public static void c(a aVar) {
        a aVar2 = aVar.f37512d;
        aVar2.f37511c = aVar.f37511c;
        aVar.f37511c.f37512d = aVar2;
    }

    public static void d(a aVar) {
        aVar.f37511c.f37512d = aVar;
        aVar.f37512d.f37511c = aVar;
    }

    public final void a(a aVar) {
        c(aVar);
        a aVar2 = this.f37507a;
        aVar.f37512d = aVar2;
        aVar.f37511c = aVar2.f37511c;
        d(aVar);
    }

    public final void b(a aVar) {
        c(aVar);
        a aVar2 = this.f37507a;
        aVar.f37512d = aVar2.f37512d;
        aVar.f37511c = aVar2;
        d(aVar);
    }

    public Object get(d dVar) {
        a aVar = (a) this.f37508b.get(dVar);
        if (aVar == null) {
            aVar = new a(dVar);
            this.f37508b.put(dVar, aVar);
        } else {
            dVar.offer();
        }
        a(aVar);
        return aVar.removeLast();
    }

    public void put(d dVar, Object obj) {
        a aVar = (a) this.f37508b.get(dVar);
        if (aVar == null) {
            aVar = new a(dVar);
            b(aVar);
            this.f37508b.put(dVar, aVar);
        } else {
            dVar.offer();
        }
        if (aVar.contains(obj)) {
            return;
        }
        aVar.add(obj);
    }

    public Object removeLast() {
        for (a aVar = this.f37507a.f37512d; !aVar.equals(this.f37507a); aVar = aVar.f37512d) {
            Object objRemoveLast = aVar.removeLast();
            if (objRemoveLast != null) {
                return objRemoveLast;
            }
            c(aVar);
            this.f37508b.remove(aVar.f37509a);
            ((d) aVar.f37509a).offer();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f37507a.f37511c;
        boolean z10 = false;
        while (!aVar.equals(this.f37507a)) {
            sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
            sb2.append(aVar.f37509a);
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append(aVar.size());
            sb2.append("}, ");
            aVar = aVar.f37511c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
