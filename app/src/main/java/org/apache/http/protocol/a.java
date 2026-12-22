package org.apache.http.protocol;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34943b;

    public a() {
        this(null);
    }

    public void clear() {
        this.f34943b.clear();
    }

    @Override // org.apache.http.protocol.f
    public Object getAttribute(String str) {
        f fVar;
        jf.a.notNull(str, "Id");
        Object obj = this.f34943b.get(str);
        return (obj != null || (fVar = this.f34942a) == null) ? obj : fVar.getAttribute(str);
    }

    @Override // org.apache.http.protocol.f
    public Object removeAttribute(String str) {
        jf.a.notNull(str, "Id");
        return this.f34943b.remove(str);
    }

    @Override // org.apache.http.protocol.f
    public void setAttribute(String str, Object obj) {
        jf.a.notNull(str, "Id");
        if (obj != null) {
            this.f34943b.put(str, obj);
        } else {
            this.f34943b.remove(str);
        }
    }

    public String toString() {
        return this.f34943b.toString();
    }

    public a(f fVar) {
        this.f34943b = new ConcurrentHashMap();
        this.f34942a = fVar;
    }
}
