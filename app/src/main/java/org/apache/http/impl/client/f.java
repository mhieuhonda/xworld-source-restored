package org.apache.http.impl.client;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class f implements ne.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f34582a = new ConcurrentHashMap();

    public static me.i a(Map map, me.f fVar) {
        me.i iVar = (me.i) map.get(fVar);
        if (iVar == null) {
            int i10 = -1;
            me.f fVar2 = null;
            for (me.f fVar3 : map.keySet()) {
                int iMatch = fVar.match(fVar3);
                if (iMatch > i10) {
                    fVar2 = fVar3;
                    i10 = iMatch;
                }
            }
            if (fVar2 != null) {
                return (me.i) map.get(fVar2);
            }
        }
        return iVar;
    }

    @Override // ne.g
    public void clear() {
        this.f34582a.clear();
    }

    @Override // ne.g
    public me.i getCredentials(me.f fVar) {
        jf.a.notNull(fVar, "Authentication scope");
        return a(this.f34582a, fVar);
    }

    @Override // ne.g
    public void setCredentials(me.f fVar, me.i iVar) {
        jf.a.notNull(fVar, "Authentication scope");
        this.f34582a.put(fVar, iVar);
    }

    public String toString() {
        return this.f34582a.toString();
    }
}
