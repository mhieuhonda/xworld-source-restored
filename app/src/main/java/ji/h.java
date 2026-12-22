package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class h implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29746b;
    public static final h ntrulpr1013;
    public static final h ntrulpr1277;
    public static final h ntrulpr653;
    public static final h ntrulpr761;
    public static final h ntrulpr857;
    public static final h ntrulpr953;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29747a;

    static {
        h hVar = new h(qh.b.ntrulpr653);
        ntrulpr653 = hVar;
        h hVar2 = new h(qh.b.ntrulpr761);
        ntrulpr761 = hVar2;
        h hVar3 = new h(qh.b.ntrulpr857);
        ntrulpr857 = hVar3;
        h hVar4 = new h(qh.b.ntrulpr953);
        ntrulpr953 = hVar4;
        h hVar5 = new h(qh.b.ntrulpr1013);
        ntrulpr1013 = hVar5;
        h hVar6 = new h(qh.b.ntrulpr1277);
        ntrulpr1277 = hVar6;
        HashMap map = new HashMap();
        f29746b = map;
        map.put("ntrulpr653", hVar);
        f29746b.put("ntrulpr761", hVar2);
        f29746b.put("ntrulpr857", hVar3);
        f29746b.put("ntrulpr953", hVar4);
        f29746b.put("ntrulpr1013", hVar5);
        f29746b.put("ntrulpr1277", hVar6);
    }

    public h(qh.b bVar) {
        this.f29747a = bVar.getName();
    }

    public static h fromName(String str) {
        return (h) f29746b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29747a;
    }
}
