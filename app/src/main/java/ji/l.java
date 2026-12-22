package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class l implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29755a;
    public static final l lightsaberkem128r3 = new l(org.bouncycastle.pqc.crypto.saber.d.lightsaberkem128r3);
    public static final l saberkem128r3 = new l(org.bouncycastle.pqc.crypto.saber.d.saberkem128r3);
    public static final l firesaberkem128r3 = new l(org.bouncycastle.pqc.crypto.saber.d.firesaberkem128r3);
    public static final l lightsaberkem192r3 = new l(org.bouncycastle.pqc.crypto.saber.d.lightsaberkem192r3);
    public static final l saberkem192r3 = new l(org.bouncycastle.pqc.crypto.saber.d.saberkem192r3);
    public static final l firesaberkem192r3 = new l(org.bouncycastle.pqc.crypto.saber.d.firesaberkem192r3);
    public static final l lightsaberkem256r3 = new l(org.bouncycastle.pqc.crypto.saber.d.lightsaberkem256r3);
    public static final l saberkem256r3 = new l(org.bouncycastle.pqc.crypto.saber.d.saberkem256r3);
    public static final l firesaberkem256r3 = new l(org.bouncycastle.pqc.crypto.saber.d.firesaberkem256r3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29754b = new HashMap();

    public l(org.bouncycastle.pqc.crypto.saber.d dVar) {
        this.f29755a = dVar.getName();
    }

    public static l fromName(String str) {
        return (l) f29754b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29755a;
    }
}
