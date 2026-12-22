package ve;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f47120a = new HashMap();

    public static <I> e create() {
        return new e();
    }

    public d build() {
        return new d(this.f47120a);
    }

    public e register(String str, Object obj) {
        jf.a.notEmpty(str, "ID");
        jf.a.notNull(obj, "Item");
        this.f47120a.put(str.toLowerCase(Locale.ROOT), obj);
        return this;
    }

    public String toString() {
        return this.f47120a.toString();
    }
}
