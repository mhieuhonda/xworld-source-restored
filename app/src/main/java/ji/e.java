package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class e implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29740b;
    public static final e frodokem1344aes;
    public static final e frodokem1344shake;
    public static final e frodokem640aes;
    public static final e frodokem640shake;
    public static final e frodokem976aes;
    public static final e frodokem976shake;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29741a;

    static {
        e eVar = new e(nh.d.frodokem640aes);
        frodokem640aes = eVar;
        e eVar2 = new e(nh.d.frodokem640shake);
        frodokem640shake = eVar2;
        e eVar3 = new e(nh.d.frodokem976aes);
        frodokem976aes = eVar3;
        e eVar4 = new e(nh.d.frodokem976shake);
        frodokem976shake = eVar4;
        e eVar5 = new e(nh.d.frodokem1344aes);
        frodokem1344aes = eVar5;
        e eVar6 = new e(nh.d.frodokem1344shake);
        frodokem1344shake = eVar6;
        HashMap map = new HashMap();
        f29740b = map;
        map.put("frodokem19888r3", eVar);
        f29740b.put("frodokem19888shaker3", eVar2);
        f29740b.put("frodokem31296r3", eVar3);
        f29740b.put("frodokem31296shaker3", eVar4);
        f29740b.put("frodokem43088r3", eVar5);
        f29740b.put("frodokem43088shaker3", eVar6);
        f29740b.put("frodokem640aes", eVar);
        f29740b.put("frodokem640shake", eVar2);
        f29740b.put("frodokem976aes", eVar3);
        f29740b.put("frodokem976shake", eVar4);
        f29740b.put("frodokem1344aes", eVar5);
        f29740b.put("frodokem1344shake", eVar6);
    }

    public e(nh.d dVar) {
        this.f29741a = dVar.getName();
    }

    public static e fromName(String str) {
        return (e) f29740b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29741a;
    }
}
