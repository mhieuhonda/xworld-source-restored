package j$.util.stream;

import j$.util.C1229q;
import j$.util.Map;
import j$.util.Spliterator;
import java.util.EnumMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: j$.util.stream.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1262f3 {
    public static final EnumC1262f3 DISTINCT;
    public static final EnumC1262f3 ORDERED;
    public static final EnumC1262f3 SHORT_CIRCUIT;
    public static final EnumC1262f3 SIZED;
    public static final EnumC1262f3 SORTED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f29468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f29470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f29471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f29472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f29473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f29474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f29475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f29476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f29477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f29478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f29479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f29480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f29481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f29482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f29483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ EnumC1262f3[] f29484v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f29485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29489e;

    public static EnumC1262f3 valueOf(String str) {
        return (EnumC1262f3) Enum.valueOf(EnumC1262f3.class, str);
    }

    public static EnumC1262f3[] values() {
        return (EnumC1262f3[]) f29484v.clone();
    }

    static {
        EnumC1257e3 enumC1257e3 = EnumC1257e3.SPLITERATOR;
        C1229q c1229qT = t(enumC1257e3);
        EnumC1257e3 enumC1257e32 = EnumC1257e3.STREAM;
        c1229qT.a(enumC1257e32);
        EnumC1257e3 enumC1257e33 = EnumC1257e3.OP;
        ((EnumMap) ((Map) c1229qT.f29198b)).put(enumC1257e33, 3);
        EnumC1262f3 enumC1262f3 = new EnumC1262f3("DISTINCT", 0, 0, c1229qT);
        DISTINCT = enumC1262f3;
        C1229q c1229qT2 = t(enumC1257e3);
        c1229qT2.a(enumC1257e32);
        ((EnumMap) ((Map) c1229qT2.f29198b)).put(enumC1257e33, 3);
        EnumC1262f3 enumC1262f32 = new EnumC1262f3("SORTED", 1, 1, c1229qT2);
        SORTED = enumC1262f32;
        C1229q c1229qT3 = t(enumC1257e3);
        c1229qT3.a(enumC1257e32);
        ((EnumMap) ((Map) c1229qT3.f29198b)).put(enumC1257e33, 3);
        EnumC1257e3 enumC1257e34 = EnumC1257e3.TERMINAL_OP;
        ((EnumMap) ((Map) c1229qT3.f29198b)).put(enumC1257e34, 2);
        EnumC1257e3 enumC1257e35 = EnumC1257e3.UPSTREAM_TERMINAL_OP;
        ((EnumMap) ((Map) c1229qT3.f29198b)).put(enumC1257e35, 2);
        EnumC1262f3 enumC1262f33 = new EnumC1262f3("ORDERED", 2, 2, c1229qT3);
        ORDERED = enumC1262f33;
        C1229q c1229qT4 = t(enumC1257e3);
        c1229qT4.a(enumC1257e32);
        ((EnumMap) ((Map) c1229qT4.f29198b)).put(enumC1257e33, 2);
        EnumC1262f3 enumC1262f34 = new EnumC1262f3("SIZED", 3, 3, c1229qT4);
        SIZED = enumC1262f34;
        C1229q c1229qT5 = t(enumC1257e33);
        c1229qT5.a(enumC1257e34);
        int i10 = 0;
        EnumC1262f3 enumC1262f35 = new EnumC1262f3("SHORT_CIRCUIT", 4, 12, c1229qT5);
        SHORT_CIRCUIT = enumC1262f35;
        f29484v = new EnumC1262f3[]{enumC1262f3, enumC1262f32, enumC1262f33, enumC1262f34, enumC1262f35};
        f29468f = f(enumC1257e3);
        f29469g = f(enumC1257e32);
        f29470h = f(enumC1257e33);
        f(enumC1257e34);
        f(enumC1257e35);
        for (EnumC1262f3 enumC1262f36 : values()) {
            i10 |= enumC1262f36.f29489e;
        }
        f29471i = i10;
        int i11 = f29469g;
        f29472j = i11;
        int i12 = i11 << 1;
        f29473k = i12;
        f29474l = i11 | i12;
        EnumC1262f3 enumC1262f37 = DISTINCT;
        f29475m = enumC1262f37.f29487c;
        f29476n = enumC1262f37.f29488d;
        EnumC1262f3 enumC1262f38 = SORTED;
        f29477o = enumC1262f38.f29487c;
        f29478p = enumC1262f38.f29488d;
        EnumC1262f3 enumC1262f39 = ORDERED;
        f29479q = enumC1262f39.f29487c;
        f29480r = enumC1262f39.f29488d;
        EnumC1262f3 enumC1262f310 = SIZED;
        f29481s = enumC1262f310.f29487c;
        f29482t = enumC1262f310.f29488d;
        f29483u = SHORT_CIRCUIT.f29487c;
    }

    public static C1229q t(EnumC1257e3 enumC1257e3) {
        C1229q c1229q = new C1229q(12, new EnumMap(EnumC1257e3.class));
        c1229q.a(enumC1257e3);
        return c1229q;
    }

    public EnumC1262f3(String str, int i10, int i11, C1229q c1229q) {
        for (EnumC1257e3 enumC1257e3 : EnumC1257e3.values()) {
            Map.EL.putIfAbsent((java.util.Map) c1229q.f29198b, enumC1257e3, 0);
        }
        this.f29485a = (java.util.Map) c1229q.f29198b;
        int i12 = i11 * 2;
        this.f29486b = i12;
        this.f29487c = 1 << i12;
        this.f29488d = 2 << i12;
        this.f29489e = 3 << i12;
    }

    public final boolean j(int i10) {
        return (i10 & this.f29489e) == this.f29487c;
    }

    public static int f(EnumC1257e3 enumC1257e3) {
        int iIntValue = 0;
        for (EnumC1262f3 enumC1262f3 : values()) {
            iIntValue |= ((Integer) enumC1262f3.f29485a.get(enumC1257e3)).intValue() << enumC1262f3.f29486b;
        }
        return iIntValue;
    }

    public static int e(int i10, int i11) {
        int i12;
        if (i10 == 0) {
            i12 = f29471i;
        } else {
            i12 = ~(((f29472j & i10) << 1) | i10 | ((f29473k & i10) >> 1));
        }
        return i10 | (i11 & i12);
    }

    public static int g(Spliterator spliterator) {
        int iCharacteristics = spliterator.characteristics();
        int i10 = iCharacteristics & 4;
        int i11 = f29468f;
        return (i10 == 0 || spliterator.getComparator() == null) ? iCharacteristics & i11 : iCharacteristics & i11 & (-5);
    }
}
