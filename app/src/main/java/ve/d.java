package ve;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f47119a;

    public d(Map map) {
        this.f47119a = new ConcurrentHashMap(map);
    }

    @Override // ve.b
    public Object lookup(String str) {
        if (str == null) {
            return null;
        }
        return this.f47119a.get(str.toLowerCase(Locale.ROOT));
    }

    public String toString() {
        return this.f47119a.toString();
    }
}
