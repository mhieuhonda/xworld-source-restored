package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class g implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29744b;
    public static final g kyber1024;
    public static final g kyber512;
    public static final g kyber768;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29745a;

    static {
        g gVar = new g(lh.e.kyber512);
        kyber512 = gVar;
        g gVar2 = new g(lh.e.kyber768);
        kyber768 = gVar2;
        g gVar3 = new g(lh.e.kyber1024);
        kyber1024 = gVar3;
        HashMap map = new HashMap();
        f29744b = map;
        map.put("kyber512", gVar);
        f29744b.put("kyber768", gVar2);
        f29744b.put("kyber1024", gVar3);
    }

    public g(lh.e eVar) {
        this.f29745a = Strings.toUpperCase(eVar.getName());
    }

    public static g fromName(String str) {
        return (g) f29744b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29745a;
    }
}
