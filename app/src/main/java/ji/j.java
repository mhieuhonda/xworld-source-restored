package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class j implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29750b;
    public static final j picnic3l1;
    public static final j picnic3l3;
    public static final j picnic3l5;
    public static final j picnicl1fs;
    public static final j picnicl1full;
    public static final j picnicl1ur;
    public static final j picnicl3fs;
    public static final j picnicl3full;
    public static final j picnicl3ur;
    public static final j picnicl5fs;
    public static final j picnicl5full;
    public static final j picnicl5ur;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29751a;

    static {
        j jVar = new j(rh.b.picnicl1fs);
        picnicl1fs = jVar;
        j jVar2 = new j(rh.b.picnicl1ur);
        picnicl1ur = jVar2;
        j jVar3 = new j(rh.b.picnicl3fs);
        picnicl3fs = jVar3;
        j jVar4 = new j(rh.b.picnicl3ur);
        picnicl3ur = jVar4;
        j jVar5 = new j(rh.b.picnicl5fs);
        picnicl5fs = jVar5;
        j jVar6 = new j(rh.b.picnicl5ur);
        picnicl5ur = jVar6;
        j jVar7 = new j(rh.b.picnic3l1);
        picnic3l1 = jVar7;
        j jVar8 = new j(rh.b.picnic3l3);
        picnic3l3 = jVar8;
        j jVar9 = new j(rh.b.picnic3l5);
        picnic3l5 = jVar9;
        j jVar10 = new j(rh.b.picnicl1full);
        picnicl1full = jVar10;
        j jVar11 = new j(rh.b.picnicl3full);
        picnicl3full = jVar11;
        j jVar12 = new j(rh.b.picnicl5full);
        picnicl5full = jVar12;
        HashMap map = new HashMap();
        f29750b = map;
        map.put("picnicl1fs", jVar);
        f29750b.put("picnicl1ur", jVar2);
        f29750b.put("picnicl3fs", jVar3);
        f29750b.put("picnicl3ur", jVar4);
        f29750b.put("picnicl5fs", jVar5);
        f29750b.put("picnicl5ur", jVar6);
        f29750b.put("picnic3l1", jVar7);
        f29750b.put("picnic3l3", jVar8);
        f29750b.put("picnic3l5", jVar9);
        f29750b.put("picnicl1full", jVar10);
        f29750b.put("picnicl3full", jVar11);
        f29750b.put("picnicl5full", jVar12);
    }

    public j(rh.b bVar) {
        this.f29751a = bVar.getName();
    }

    public static j fromName(String str) {
        return (j) f29750b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29751a;
    }
}
