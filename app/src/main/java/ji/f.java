package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class f implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29742b;
    public static final f hqc128;
    public static final f hqc192;
    public static final f hqc256;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29743a;

    static {
        f fVar = new f(org.bouncycastle.pqc.crypto.hqc.f.hqc128);
        hqc128 = fVar;
        f fVar2 = new f(org.bouncycastle.pqc.crypto.hqc.f.hqc192);
        hqc192 = fVar2;
        f fVar3 = new f(org.bouncycastle.pqc.crypto.hqc.f.hqc256);
        hqc256 = fVar3;
        HashMap map = new HashMap();
        f29742b = map;
        map.put("hqc128", fVar);
        f29742b.put("hqc192", fVar2);
        f29742b.put("hqc256", fVar3);
    }

    public f(org.bouncycastle.pqc.crypto.hqc.f fVar) {
        this.f29743a = fVar.getName();
    }

    public static f fromName(String str) {
        return (f) f29742b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29743a;
    }
}
