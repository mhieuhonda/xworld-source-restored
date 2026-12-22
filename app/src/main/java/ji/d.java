package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29738b;
    public static final d falcon_1024;
    public static final d falcon_512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29739a;

    static {
        d dVar = new d(mh.b.falcon_512);
        falcon_512 = dVar;
        d dVar2 = new d(mh.b.falcon_1024);
        falcon_1024 = dVar2;
        HashMap map = new HashMap();
        f29738b = map;
        map.put("falcon-512", dVar);
        f29738b.put("falcon-1024", dVar2);
    }

    public d(mh.b bVar) {
        this.f29739a = Strings.toUpperCase(bVar.getName());
    }

    public static d fromName(String str) {
        return (d) f29738b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29739a;
    }
}
