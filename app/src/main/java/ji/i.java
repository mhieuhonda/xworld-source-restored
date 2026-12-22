package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class i implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29748b;
    public static final i ntruhps2048509;
    public static final i ntruhps2048677;
    public static final i ntruhps40961229;
    public static final i ntruhps4096821;
    public static final i ntruhrss1373;
    public static final i ntruhrss701;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29749a;

    static {
        i iVar = new i(ph.b.ntruhps2048509);
        ntruhps2048509 = iVar;
        i iVar2 = new i(ph.b.ntruhps2048677);
        ntruhps2048677 = iVar2;
        i iVar3 = new i(ph.b.ntruhps4096821);
        ntruhps4096821 = iVar3;
        i iVar4 = new i(ph.b.ntruhps40961229);
        ntruhps40961229 = iVar4;
        i iVar5 = new i(ph.b.ntruhrss701);
        ntruhrss701 = iVar5;
        i iVar6 = new i(ph.b.ntruhrss1373);
        ntruhrss1373 = iVar6;
        HashMap map = new HashMap();
        f29748b = map;
        map.put("ntruhps2048509", iVar);
        f29748b.put("ntruhps2048677", iVar2);
        f29748b.put("ntruhps4096821", iVar3);
        f29748b.put("ntruhps40961229", iVar4);
        f29748b.put("ntruhrss701", iVar5);
        f29748b.put("ntruhrss1373", iVar6);
    }

    public i(ph.b bVar) {
        this.f29749a = bVar.getName();
    }

    public static i fromName(String str) {
        return (i) f29748b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29749a;
    }
}
