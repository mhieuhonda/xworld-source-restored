package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class k implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29752b;
    public static final k rainbowIIIcircumzenithal;
    public static final k rainbowIIIclassic;
    public static final k rainbowIIIcompressed;
    public static final k rainbowVcircumzenithal;
    public static final k rainbowVclassic;
    public static final k rainbowVcompressed;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29753a;

    static {
        k kVar = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowIIIclassic);
        rainbowIIIclassic = kVar;
        k kVar2 = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowIIIcircumzenithal);
        rainbowIIIcircumzenithal = kVar2;
        k kVar3 = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowIIIcompressed);
        rainbowIIIcompressed = kVar3;
        k kVar4 = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowVclassic);
        rainbowVclassic = kVar4;
        k kVar5 = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowVcircumzenithal);
        rainbowVcircumzenithal = kVar5;
        k kVar6 = new k(org.bouncycastle.pqc.crypto.rainbow.e.rainbowVcompressed);
        rainbowVcompressed = kVar6;
        HashMap map = new HashMap();
        f29752b = map;
        map.put("rainbow-iii-classic", kVar);
        f29752b.put("rainbow-iii-circumzenithal", kVar2);
        f29752b.put("rainbow-iii-compressed", kVar3);
        f29752b.put("rainbow-v-classic", kVar4);
        f29752b.put("rainbow-v-circumzenithal", kVar5);
        f29752b.put("rainbow-v-compressed", kVar6);
    }

    public k(org.bouncycastle.pqc.crypto.rainbow.e eVar) {
        this.f29753a = Strings.toUpperCase(eVar.getName());
    }

    public static k fromName(String str) {
        return (k) f29752b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29753a;
    }
}
