package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class b0 implements bf.h, bf.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.g f34796a;

    public b0(String[] strArr, boolean z10) {
        this.f34796a = new a0(strArr, z10);
    }

    @Override // bf.i
    public bf.g create(org.apache.http.protocol.f fVar) {
        return this.f34796a;
    }

    @Override // bf.h
    public bf.g newInstance(ff.d dVar) {
        if (dVar == null) {
            return new a0();
        }
        Collection collection = (Collection) dVar.getParameter("http.protocol.cookie-datepatterns");
        return new a0(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null, dVar.getBooleanParameter("http.protocol.single-cookie-header", false));
    }

    public b0() {
        this(null, false);
    }
}
