package ye;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f47947a = new ConcurrentHashMap();

    public f get(String str) {
        jf.a.notNull(str, "Scheme name");
        return (f) this.f47947a.get(str);
    }

    public f getScheme(String str) {
        f fVar = get(str);
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalStateException("Scheme '" + str + "' not registered.");
    }

    public List<String> getSchemeNames() {
        return new ArrayList(this.f47947a.keySet());
    }

    public f register(f fVar) {
        jf.a.notNull(fVar, "Scheme");
        return (f) this.f47947a.put(fVar.getName(), fVar);
    }

    public void setItems(Map<String, f> map) {
        if (map == null) {
            return;
        }
        this.f47947a.clear();
        this.f47947a.putAll(map);
    }

    public f unregister(String str) {
        jf.a.notNull(str, "Scheme name");
        return (f) this.f47947a.remove(str);
    }

    public f getScheme(HttpHost httpHost) {
        jf.a.notNull(httpHost, "Host");
        return getScheme(httpHost.getSchemeName());
    }
}
