package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class w implements bf.h, bf.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.g f34823a;

    public w(String[] strArr) {
        this.f34823a = new v(strArr);
    }

    @Override // bf.i
    public bf.g create(org.apache.http.protocol.f fVar) {
        return this.f34823a;
    }

    @Override // bf.h
    public bf.g newInstance(ff.d dVar) {
        if (dVar == null) {
            return new v();
        }
        Collection collection = (Collection) dVar.getParameter("http.protocol.cookie-datepatterns");
        return new v(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null);
    }

    public w() {
        this(null);
    }
}
