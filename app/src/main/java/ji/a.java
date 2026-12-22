package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class a implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29732b;
    public static final a bike128;
    public static final a bike192;
    public static final a bike256;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29733a;

    static {
        a aVar = new a(jh.c.bike128);
        bike128 = aVar;
        a aVar2 = new a(jh.c.bike192);
        bike192 = aVar2;
        a aVar3 = new a(jh.c.bike256);
        bike256 = aVar3;
        HashMap map = new HashMap();
        f29732b = map;
        map.put("bike128", aVar);
        f29732b.put("bike192", aVar2);
        f29732b.put("bike256", aVar3);
    }

    public a(jh.c cVar) {
        this.f29733a = cVar.getName();
    }

    public static a fromName(String str) {
        return (a) f29732b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29733a;
    }
}
