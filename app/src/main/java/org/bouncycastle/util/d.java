package org.bouncycastle.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class d implements q, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f36315a;

    public d(Collection<Object> collection) {
        this.f36315a = new ArrayList(collection);
    }

    @Override // org.bouncycastle.util.q
    public Collection<Object> getMatches(p pVar) {
        if (pVar == null) {
            return new ArrayList(this.f36315a);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f36315a) {
            if (pVar.match(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // org.bouncycastle.util.j, java.lang.Iterable
    public Iterator<Object> iterator() {
        return getMatches(null).iterator();
    }
}
