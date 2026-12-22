package org.apache.http.impl.cookie;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements bf.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f34795a;

    public b() {
        this.f34795a = new ConcurrentHashMap(10);
    }

    public bf.d findAttribHandler(String str) {
        return (bf.d) this.f34795a.get(str);
    }

    @Override // bf.g
    public abstract /* synthetic */ List formatCookies(List list);

    public bf.d getAttribHandler(String str) {
        bf.d dVarFindAttribHandler = findAttribHandler(str);
        jf.b.check(dVarFindAttribHandler != null, "Handler not registered for " + str + " attribute");
        return dVarFindAttribHandler;
    }

    public Collection<bf.d> getAttribHandlers() {
        return this.f34795a.values();
    }

    @Override // bf.g
    public abstract /* synthetic */ int getVersion();

    @Override // bf.g
    public abstract /* synthetic */ org.apache.http.d getVersionHeader();

    @Override // bf.g
    public abstract /* synthetic */ boolean match(bf.c cVar, bf.e eVar);

    @Override // bf.g
    public abstract /* synthetic */ List parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException;

    @Deprecated
    public void registerAttribHandler(String str, bf.d dVar) {
        jf.a.notNull(str, "Attribute name");
        jf.a.notNull(dVar, "Attribute handler");
        this.f34795a.put(str, dVar);
    }

    @Override // bf.g
    public abstract /* synthetic */ void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException;

    public b(HashMap<String, bf.d> map) {
        jf.b.notNull(map, "Attribute handler map");
        this.f34795a = new ConcurrentHashMap(map);
    }

    public b(bf.b... bVarArr) {
        this.f34795a = new ConcurrentHashMap(bVarArr.length);
        for (bf.b bVar : bVarArr) {
            this.f34795a.put(bVar.getAttributeName(), bVar);
        }
    }
}
