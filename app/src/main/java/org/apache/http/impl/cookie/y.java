package org.apache.http.impl.cookie;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class y implements bf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.b f34826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final af.e f34827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f34828c;

    public y(bf.b bVar, af.e eVar) {
        this.f34826a = (bf.b) jf.a.notNull(bVar, "Cookie handler");
        this.f34827b = (af.e) jf.a.notNull(eVar, "Public suffix matcher");
        this.f34828c = a();
    }

    public static Map a() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put(".localhost.", bool);
        concurrentHashMap.put(".test.", bool);
        concurrentHashMap.put(".local.", bool);
        concurrentHashMap.put(".local", bool);
        concurrentHashMap.put(".localdomain", bool);
        return concurrentHashMap;
    }

    public static bf.b decorate(bf.b bVar, af.e eVar) {
        jf.a.notNull(bVar, "Cookie attribute handler");
        return eVar != null ? new y(bVar, eVar) : bVar;
    }

    @Override // bf.b
    public String getAttributeName() {
        return this.f34826a.getAttributeName();
    }

    @Override // bf.b, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        String domain = cVar.getDomain();
        if (domain == null) {
            return false;
        }
        int iIndexOf = domain.indexOf(46);
        if (iIndexOf >= 0) {
            if (!this.f34828c.containsKey(domain.substring(iIndexOf)) && this.f34827b.matches(domain)) {
                return false;
            }
        } else if (!domain.equalsIgnoreCase(eVar.getHost()) && this.f34827b.matches(domain)) {
            return false;
        }
        return this.f34826a.match(cVar, eVar);
    }

    @Override // bf.b, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        this.f34826a.parse(lVar, str);
    }

    @Override // bf.b, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        this.f34826a.validate(cVar, eVar);
    }

    public y(bf.b bVar, af.c cVar) {
        jf.a.notNull(bVar, "Cookie handler");
        jf.a.notNull(cVar, "Public suffix list");
        this.f34826a = bVar;
        this.f34827b = new af.e(cVar.getRules(), cVar.getExceptions());
        this.f34828c = a();
    }
}
