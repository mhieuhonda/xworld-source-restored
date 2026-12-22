package me;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements ve.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f33141a = new ConcurrentHashMap();

    public class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33142a;

        public a(String str) {
            this.f33142a = str;
        }

        @Override // me.d
        public b create(org.apache.http.protocol.f fVar) {
            return e.this.getAuthScheme(this.f33142a, ((o) fVar.getAttribute(org.apache.http.protocol.g.HTTP_REQUEST)).getParams());
        }
    }

    public b getAuthScheme(String str, ff.d dVar) throws IllegalStateException {
        jf.a.notNull(str, "Name");
        c cVar = (c) this.f33141a.get(str.toLowerCase(Locale.ENGLISH));
        if (cVar != null) {
            return cVar.newInstance(dVar);
        }
        throw new IllegalStateException("Unsupported authentication scheme: " + str);
    }

    public List<String> getSchemeNames() {
        return new ArrayList(this.f33141a.keySet());
    }

    public void register(String str, c cVar) {
        jf.a.notNull(str, "Name");
        jf.a.notNull(cVar, "Authentication scheme factory");
        this.f33141a.put(str.toLowerCase(Locale.ENGLISH), cVar);
    }

    public void setItems(Map<String, c> map) {
        if (map == null) {
            return;
        }
        this.f33141a.clear();
        this.f33141a.putAll(map);
    }

    public void unregister(String str) {
        jf.a.notNull(str, "Name");
        this.f33141a.remove(str.toLowerCase(Locale.ENGLISH));
    }

    @Override // ve.b
    public d lookup(String str) {
        return new a(str);
    }
}
