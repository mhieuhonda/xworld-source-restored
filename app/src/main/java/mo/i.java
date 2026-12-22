package mo;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {
    public static q a(j jVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            jVar.add((String) entry.getKey(), entry.getValue());
        }
        return (q) jVar;
    }

    public static q b(j jVar, String str, List list) {
        if (list == null) {
            return jVar.addEncodedQuery(str, null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jVar.addEncodedQuery(str, it.next());
        }
        return (q) jVar;
    }

    public static q c(j jVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            jVar.addEncodedQuery((String) entry.getKey(), entry.getValue());
        }
        return (q) jVar;
    }

    public static q d(j jVar, String str, List list) {
        if (list == null) {
            return jVar.addQuery(str, null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jVar.addQuery(str, it.next());
        }
        return (q) jVar;
    }

    public static q e(j jVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            jVar.addQuery((String) entry.getKey(), entry.getValue());
        }
        return (q) jVar;
    }

    public static q f(j jVar, String str, Object obj) {
        jVar.removeAllQuery(str);
        return jVar.addEncodedQuery(str, obj);
    }

    public static q g(j jVar, String str, Object obj) {
        jVar.removeAllQuery(str);
        return jVar.addQuery(str, obj);
    }

    public static q h(j jVar, Object obj) {
        return jVar.tag(Object.class, obj);
    }
}
