package ji;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class n implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f29758b;
    public static final n haraka_128f;
    public static final n haraka_128f_simple;
    public static final n haraka_128s;
    public static final n haraka_128s_simple;
    public static final n haraka_192f;
    public static final n haraka_192f_simple;
    public static final n haraka_192s;
    public static final n haraka_192s_simple;
    public static final n haraka_256f;
    public static final n haraka_256f_simple;
    public static final n haraka_256s;
    public static final n haraka_256s_simple;
    public static final n sha2_128f;
    public static final n sha2_128f_robust;
    public static final n sha2_128s;
    public static final n sha2_128s_robust;
    public static final n sha2_192f;
    public static final n sha2_192f_robust;
    public static final n sha2_192s;
    public static final n sha2_192s_robust;
    public static final n sha2_256f;
    public static final n sha2_256f_robust;
    public static final n sha2_256s;
    public static final n sha2_256s_robust;
    public static final n shake_128f;
    public static final n shake_128f_robust;
    public static final n shake_128s;
    public static final n shake_128s_robust;
    public static final n shake_192f;
    public static final n shake_192f_robust;
    public static final n shake_192s;
    public static final n shake_192s_robust;
    public static final n shake_256f;
    public static final n shake_256f_robust;
    public static final n shake_256s;
    public static final n shake_256s_robust;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29759a;

    static {
        n nVar = new n("sha2-128f-robust");
        sha2_128f_robust = nVar;
        n nVar2 = new n("sha2-128s-robust");
        sha2_128s_robust = nVar2;
        n nVar3 = new n("sha2-192f-robust");
        sha2_192f_robust = nVar3;
        n nVar4 = new n("sha2-192s-robust");
        sha2_192s_robust = nVar4;
        n nVar5 = new n("sha2-256f-robust");
        sha2_256f_robust = nVar5;
        n nVar6 = new n("sha2-256s-robust");
        sha2_256s_robust = nVar6;
        n nVar7 = new n("sha2-128s");
        sha2_128f = nVar7;
        n nVar8 = new n("sha2-128f");
        sha2_128s = nVar8;
        n nVar9 = new n("sha2-192f");
        sha2_192f = nVar9;
        n nVar10 = new n("sha2-192s");
        sha2_192s = nVar10;
        n nVar11 = new n("sha2-256f");
        sha2_256f = nVar11;
        n nVar12 = new n("sha2-256s");
        sha2_256s = nVar12;
        n nVar13 = new n("shake-128f-robust");
        shake_128f_robust = nVar13;
        n nVar14 = new n("shake-128s-robust");
        shake_128s_robust = nVar14;
        n nVar15 = new n("shake-192f-robust");
        shake_192f_robust = nVar15;
        n nVar16 = new n("shake-192s-robust");
        shake_192s_robust = nVar16;
        n nVar17 = new n("shake-256f-robust");
        shake_256f_robust = nVar17;
        n nVar18 = new n("shake-256s-robust");
        shake_256s_robust = nVar18;
        n nVar19 = new n("shake-128f");
        shake_128f = nVar19;
        n nVar20 = new n("shake-128s");
        shake_128s = nVar20;
        n nVar21 = new n("shake-192f");
        shake_192f = nVar21;
        n nVar22 = new n("shake-192s");
        shake_192s = nVar22;
        n nVar23 = new n("shake-256f");
        shake_256f = nVar23;
        n nVar24 = new n("shake-256s");
        shake_256s = nVar24;
        n nVar25 = new n("haraka-128f-robust");
        haraka_128f = nVar25;
        n nVar26 = new n("haraka-128s-robust");
        haraka_128s = nVar26;
        n nVar27 = new n("haraka-256f-robust");
        haraka_256f = nVar27;
        n nVar28 = new n("haraka-256s-robust");
        haraka_256s = nVar28;
        n nVar29 = new n("haraka-192f-robust");
        haraka_192f = nVar29;
        n nVar30 = new n("haraka-192s-robust");
        haraka_192s = nVar30;
        n nVar31 = new n("haraka-128f-simple");
        haraka_128f_simple = nVar31;
        n nVar32 = new n("haraka-128s-simple");
        haraka_128s_simple = nVar32;
        n nVar33 = new n("haraka-192f-simple");
        haraka_192f_simple = nVar33;
        n nVar34 = new n("haraka-192s-simple");
        haraka_192s_simple = nVar34;
        n nVar35 = new n("haraka-256f-simple");
        haraka_256f_simple = nVar35;
        n nVar36 = new n("haraka-256s-simple");
        haraka_256s_simple = nVar36;
        HashMap map = new HashMap();
        f29758b = map;
        map.put(nVar.getName(), nVar);
        f29758b.put(nVar2.getName(), nVar2);
        f29758b.put(nVar3.getName(), nVar3);
        f29758b.put(nVar4.getName(), nVar4);
        f29758b.put(nVar5.getName(), nVar5);
        f29758b.put(nVar6.getName(), nVar6);
        f29758b.put(nVar7.getName(), nVar7);
        f29758b.put(nVar8.getName(), nVar8);
        f29758b.put(nVar9.getName(), nVar9);
        f29758b.put(nVar10.getName(), nVar10);
        f29758b.put(nVar11.getName(), nVar11);
        f29758b.put(nVar12.getName(), nVar12);
        f29758b.put("sha2-128f", nVar7);
        f29758b.put("sha2-128s", nVar8);
        f29758b.put("sha2-192f", nVar9);
        f29758b.put("sha2-192s", nVar10);
        f29758b.put("sha2-256f", nVar11);
        f29758b.put("sha2-256s", nVar12);
        f29758b.put(nVar13.getName(), nVar13);
        f29758b.put(nVar14.getName(), nVar14);
        f29758b.put(nVar15.getName(), nVar15);
        f29758b.put(nVar16.getName(), nVar16);
        f29758b.put(nVar17.getName(), nVar17);
        f29758b.put(nVar18.getName(), nVar18);
        f29758b.put(nVar19.getName(), nVar19);
        f29758b.put(nVar20.getName(), nVar20);
        f29758b.put(nVar21.getName(), nVar21);
        f29758b.put(nVar22.getName(), nVar22);
        f29758b.put(nVar23.getName(), nVar23);
        f29758b.put(nVar24.getName(), nVar24);
        f29758b.put("shake-128f", nVar19);
        f29758b.put("shake-128s", nVar20);
        f29758b.put("shake-192f", nVar21);
        f29758b.put("shake-192s", nVar22);
        f29758b.put("shake-256f", nVar23);
        f29758b.put("shake-256s", nVar24);
        f29758b.put(nVar25.getName(), nVar25);
        f29758b.put(nVar26.getName(), nVar26);
        f29758b.put(nVar29.getName(), nVar29);
        f29758b.put(nVar30.getName(), nVar30);
        f29758b.put(nVar27.getName(), nVar27);
        f29758b.put(nVar28.getName(), nVar28);
        f29758b.put(nVar31.getName(), nVar31);
        f29758b.put(nVar32.getName(), nVar32);
        f29758b.put(nVar33.getName(), nVar33);
        f29758b.put(nVar34.getName(), nVar34);
        f29758b.put(nVar35.getName(), nVar35);
        f29758b.put(nVar36.getName(), nVar36);
    }

    public n(String str) {
        this.f29759a = str;
    }

    public static n fromName(String str) {
        return (n) f29758b.get(Strings.toLowerCase(str));
    }

    public String getName() {
        return this.f29759a;
    }
}
