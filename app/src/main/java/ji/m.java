package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class m implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29756b;
    public static final m sntrup1013;
    public static final m sntrup1277;
    public static final m sntrup653;
    public static final m sntrup761;
    public static final m sntrup857;
    public static final m sntrup953;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29757a;

    static {
        m mVar = new m(qh.f.sntrup653);
        sntrup653 = mVar;
        m mVar2 = new m(qh.f.sntrup761);
        sntrup761 = mVar2;
        m mVar3 = new m(qh.f.sntrup857);
        sntrup857 = mVar3;
        m mVar4 = new m(qh.f.sntrup953);
        sntrup953 = mVar4;
        m mVar5 = new m(qh.f.sntrup1013);
        sntrup1013 = mVar5;
        m mVar6 = new m(qh.f.sntrup1277);
        sntrup1277 = mVar6;
        HashMap map = new HashMap();
        f29756b = map;
        map.put("sntrup653", mVar);
        f29756b.put("sntrup761", mVar2);
        f29756b.put("sntrup857", mVar3);
        f29756b.put("sntrup953", mVar4);
        f29756b.put("sntrup1013", mVar5);
        f29756b.put("sntrup1277", mVar6);
    }

    public m(qh.f fVar) {
        this.f29757a = fVar.getName();
    }

    public static m fromName(String str) {
        return (m) f29756b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29757a;
    }
}
