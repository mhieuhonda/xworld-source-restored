package org.apache.http.protocol;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f34944a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34945b = new HashMap();

    public final void a(Object obj) {
        Object objRemove = this.f34945b.remove(obj.getClass());
        if (objRemove != null) {
            this.f34944a.remove(objRemove);
        }
        this.f34945b.put(obj.getClass(), obj);
    }

    public c addAllFirst(Collection<Object> collection) {
        if (collection != null) {
            Iterator<Object> it = collection.iterator();
            while (it.hasNext()) {
                addFirst(it.next());
            }
        }
        return this;
    }

    public c addAllLast(Collection<Object> collection) {
        if (collection != null) {
            Iterator<Object> it = collection.iterator();
            while (it.hasNext()) {
                addLast(it.next());
            }
        }
        return this;
    }

    public c addFirst(Object obj) {
        if (obj == null) {
            return this;
        }
        a(obj);
        this.f34944a.addFirst(obj);
        return this;
    }

    public c addLast(Object obj) {
        if (obj == null) {
            return this;
        }
        a(obj);
        this.f34944a.addLast(obj);
        return this;
    }

    public LinkedList<Object> build() {
        return new LinkedList<>(this.f34944a);
    }

    public c addAllFirst(Object... objArr) {
        if (objArr != null) {
            for (Object obj : objArr) {
                addFirst(obj);
            }
        }
        return this;
    }

    public c addAllLast(Object... objArr) {
        if (objArr != null) {
            for (Object obj : objArr) {
                addLast(obj);
            }
        }
        return this;
    }
}
