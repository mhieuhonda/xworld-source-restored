package bf;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements ve.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f16191a = new ConcurrentHashMap();

    public class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16192a;

        public a(String str) {
            this.f16192a = str;
        }

        @Override // bf.i
        public g create(org.apache.http.protocol.f fVar) {
            return j.this.getCookieSpec(this.f16192a, ((o) fVar.getAttribute(org.apache.http.protocol.g.HTTP_REQUEST)).getParams());
        }
    }

    public g getCookieSpec(String str, ff.d dVar) throws IllegalStateException {
        jf.a.notNull(str, "Name");
        h hVar = (h) this.f16191a.get(str.toLowerCase(Locale.ENGLISH));
        if (hVar != null) {
            return hVar.newInstance(dVar);
        }
        throw new IllegalStateException("Unsupported cookie spec: " + str);
    }

    public List<String> getSpecNames() {
        return new ArrayList(this.f16191a.keySet());
    }

    public void register(String str, h hVar) {
        jf.a.notNull(str, "Name");
        jf.a.notNull(hVar, "Cookie spec factory");
        this.f16191a.put(str.toLowerCase(Locale.ENGLISH), hVar);
    }

    public void setItems(Map<String, h> map) {
        if (map == null) {
            return;
        }
        this.f16191a.clear();
        this.f16191a.putAll(map);
    }

    public void unregister(String str) {
        jf.a.notNull(str, "Id");
        this.f16191a.remove(str.toLowerCase(Locale.ENGLISH));
    }

    @Override // ve.b
    public i lookup(String str) {
        return new a(str);
    }

    public g getCookieSpec(String str) throws IllegalStateException {
        return getCookieSpec(str, null);
    }
}
