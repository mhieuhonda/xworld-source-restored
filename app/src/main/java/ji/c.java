package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class c implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29736b;
    public static final c dilithium2;
    public static final c dilithium3;
    public static final c dilithium5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29737a;

    static {
        c cVar = new c(kh.c.dilithium2);
        dilithium2 = cVar;
        c cVar2 = new c(kh.c.dilithium3);
        dilithium3 = cVar2;
        c cVar3 = new c(kh.c.dilithium5);
        dilithium5 = cVar3;
        HashMap map = new HashMap();
        f29736b = map;
        map.put("dilithium2", cVar);
        f29736b.put("dilithium3", cVar2);
        f29736b.put("dilithium5", cVar3);
    }

    public c(kh.c cVar) {
        this.f29737a = Strings.toUpperCase(cVar.getName());
    }

    public static c fromName(String str) {
        return (c) f29736b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29737a;
    }
}
