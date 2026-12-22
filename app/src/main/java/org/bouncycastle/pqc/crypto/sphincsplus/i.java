package org.bouncycastle.pqc.crypto.sphincsplus;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.pqc.crypto.sphincsplus.f;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36132d;

    @Deprecated
    public static final i haraka_128f;
    public static final i haraka_128f_simple;

    @Deprecated
    public static final i haraka_128s;
    public static final i haraka_128s_simple;

    @Deprecated
    public static final i haraka_192f;
    public static final i haraka_192f_simple;

    @Deprecated
    public static final i haraka_192s;
    public static final i haraka_192s_simple;

    @Deprecated
    public static final i haraka_256f;
    public static final i haraka_256f_simple;

    @Deprecated
    public static final i haraka_256s;
    public static final i haraka_256s_simple;
    public static final i sha2_128f;
    public static final i sha2_128f_robust;
    public static final i sha2_128s;
    public static final i sha2_128s_robust;
    public static final i sha2_192f;
    public static final i sha2_192f_robust;
    public static final i sha2_192s;
    public static final i sha2_192s_robust;
    public static final i sha2_256f;
    public static final i sha2_256f_robust;
    public static final i sha2_256s;
    public static final i sha2_256s_robust;
    public static final i shake_128f;
    public static final i shake_128f_robust;
    public static final i shake_128s;
    public static final i shake_128s_robust;
    public static final i shake_192f;
    public static final i shake_192f_robust;
    public static final i shake_192s;
    public static final i shake_192s_robust;
    public static final i shake_256f;
    public static final i shake_256f_robust;
    public static final i shake_256s;
    public static final i shake_256s_robust;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f36133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f36135c;

    public static class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f36136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36140e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f36141f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36142g;

        public a(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f36136a = z10;
            this.f36137b = i10;
            this.f36138c = i11;
            this.f36139d = i12;
            this.f36140e = i13;
            this.f36141f = i14;
            this.f36142g = i15;
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public f get() {
            return new f.a(this.f36136a, this.f36137b, this.f36138c, this.f36139d, this.f36140e, this.f36141f, this.f36142g);
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public int getN() {
            return this.f36137b;
        }
    }

    public static class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f36143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f36148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36149g;

        public b(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f36143a = z10;
            this.f36144b = i10;
            this.f36145c = i11;
            this.f36146d = i12;
            this.f36147e = i13;
            this.f36148f = i14;
            this.f36149g = i15;
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public f get() {
            return new f.b(this.f36143a, this.f36144b, this.f36145c, this.f36146d, this.f36147e, this.f36148f, this.f36149g);
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public int getN() {
            return this.f36144b;
        }
    }

    public static class c implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f36150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36154e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f36155f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36156g;

        public c(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f36150a = z10;
            this.f36151b = i10;
            this.f36152c = i11;
            this.f36153d = i12;
            this.f36154e = i13;
            this.f36155f = i14;
            this.f36156g = i15;
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public f get() {
            return new f.c(this.f36150a, this.f36151b, this.f36152c, this.f36153d, this.f36154e, this.f36155f, this.f36156g);
        }

        @Override // org.bouncycastle.pqc.crypto.sphincsplus.g
        public int getN() {
            return this.f36151b;
        }
    }

    static {
        i iVar = new i(org.bouncycastle.util.i.valueOf(65793), "sha2-128f-robust", new b(true, 16, 16, 22, 6, 33, 66));
        sha2_128f_robust = iVar;
        i iVar2 = new i(org.bouncycastle.util.i.valueOf(65794), "sha2-128s-robust", new b(true, 16, 16, 7, 12, 14, 63));
        sha2_128s_robust = iVar2;
        i iVar3 = new i(org.bouncycastle.util.i.valueOf(65795), "sha2-192f-robust", new b(true, 24, 16, 22, 8, 33, 66));
        sha2_192f_robust = iVar3;
        i iVar4 = new i(org.bouncycastle.util.i.valueOf(65796), "sha2-192s-robust", new b(true, 24, 16, 7, 14, 17, 63));
        sha2_192s_robust = iVar4;
        i iVar5 = new i(org.bouncycastle.util.i.valueOf(65797), "sha2-256f-robust", new b(true, 32, 16, 17, 9, 35, 68));
        sha2_256f_robust = iVar5;
        i iVar6 = new i(org.bouncycastle.util.i.valueOf(65798), "sha2-256s-robust", new b(true, 32, 16, 8, 14, 22, 64));
        sha2_256s_robust = iVar6;
        i iVar7 = new i(org.bouncycastle.util.i.valueOf(66049), "sha2-128f", new b(false, 16, 16, 22, 6, 33, 66));
        sha2_128f = iVar7;
        i iVar8 = new i(org.bouncycastle.util.i.valueOf(66050), "sha2-128s", new b(false, 16, 16, 7, 12, 14, 63));
        sha2_128s = iVar8;
        i iVar9 = new i(org.bouncycastle.util.i.valueOf(66051), "sha2-192f", new b(false, 24, 16, 22, 8, 33, 66));
        sha2_192f = iVar9;
        i iVar10 = new i(org.bouncycastle.util.i.valueOf(66052), "sha2-192s", new b(false, 24, 16, 7, 14, 17, 63));
        sha2_192s = iVar10;
        i iVar11 = new i(org.bouncycastle.util.i.valueOf(66053), "sha2-256f", new b(false, 32, 16, 17, 9, 35, 68));
        sha2_256f = iVar11;
        i iVar12 = new i(org.bouncycastle.util.i.valueOf(66054), "sha2-256s", new b(false, 32, 16, 8, 14, 22, 64));
        sha2_256s = iVar12;
        i iVar13 = new i(org.bouncycastle.util.i.valueOf(131329), "shake-128f-robust", new c(true, 16, 16, 22, 6, 33, 66));
        shake_128f_robust = iVar13;
        i iVar14 = new i(org.bouncycastle.util.i.valueOf(131330), "shake-128s-robust", new c(true, 16, 16, 7, 12, 14, 63));
        shake_128s_robust = iVar14;
        i iVar15 = new i(org.bouncycastle.util.i.valueOf(131331), "shake-192f-robust", new c(true, 24, 16, 22, 8, 33, 66));
        shake_192f_robust = iVar15;
        i iVar16 = new i(org.bouncycastle.util.i.valueOf(131332), "shake-192s-robust", new c(true, 24, 16, 7, 14, 17, 63));
        shake_192s_robust = iVar16;
        i iVar17 = new i(org.bouncycastle.util.i.valueOf(131333), "shake-256f-robust", new c(true, 32, 16, 17, 9, 35, 68));
        shake_256f_robust = iVar17;
        i iVar18 = new i(org.bouncycastle.util.i.valueOf(131334), "shake-256s-robust", new c(true, 32, 16, 8, 14, 22, 64));
        shake_256s_robust = iVar18;
        i iVar19 = new i(org.bouncycastle.util.i.valueOf(131585), "shake-128f", new c(false, 16, 16, 22, 6, 33, 66));
        shake_128f = iVar19;
        i iVar20 = new i(org.bouncycastle.util.i.valueOf(131586), "shake-128s", new c(false, 16, 16, 7, 12, 14, 63));
        shake_128s = iVar20;
        i iVar21 = new i(org.bouncycastle.util.i.valueOf(131587), "shake-192f", new c(false, 24, 16, 22, 8, 33, 66));
        shake_192f = iVar21;
        i iVar22 = new i(org.bouncycastle.util.i.valueOf(131588), "shake-192s", new c(false, 24, 16, 7, 14, 17, 63));
        shake_192s = iVar22;
        i iVar23 = new i(org.bouncycastle.util.i.valueOf(131589), "shake-256f", new c(false, 32, 16, 17, 9, 35, 68));
        shake_256f = iVar23;
        i iVar24 = new i(org.bouncycastle.util.i.valueOf(131590), "shake-256s", new c(false, 32, 16, 8, 14, 22, 64));
        shake_256s = iVar24;
        i iVar25 = new i(org.bouncycastle.util.i.valueOf(196865), "haraka-128f-robust", new a(true, 16, 16, 22, 6, 33, 66));
        haraka_128f = iVar25;
        i iVar26 = new i(org.bouncycastle.util.i.valueOf(196866), "haraka-128s-robust", new a(true, 16, 16, 7, 12, 14, 63));
        haraka_128s = iVar26;
        i iVar27 = new i(org.bouncycastle.util.i.valueOf(196867), "haraka-192f-robust", new a(true, 24, 16, 22, 8, 33, 66));
        haraka_192f = iVar27;
        i iVar28 = new i(org.bouncycastle.util.i.valueOf(196868), "haraka-192s-robust", new a(true, 24, 16, 7, 14, 17, 63));
        haraka_192s = iVar28;
        i iVar29 = new i(org.bouncycastle.util.i.valueOf(196869), "haraka-256f-robust", new a(true, 32, 16, 17, 9, 35, 68));
        haraka_256f = iVar29;
        i iVar30 = new i(org.bouncycastle.util.i.valueOf(196870), "haraka-256s-robust", new a(true, 32, 16, 8, 14, 22, 64));
        haraka_256s = iVar30;
        i iVar31 = new i(org.bouncycastle.util.i.valueOf(197121), "haraka-128f-simple", new a(false, 16, 16, 22, 6, 33, 66));
        haraka_128f_simple = iVar31;
        i iVar32 = new i(org.bouncycastle.util.i.valueOf(197122), "haraka-128s-simple", new a(false, 16, 16, 7, 12, 14, 63));
        haraka_128s_simple = iVar32;
        i iVar33 = new i(org.bouncycastle.util.i.valueOf(197123), "haraka-192f-simple", new a(false, 24, 16, 22, 8, 33, 66));
        haraka_192f_simple = iVar33;
        i iVar34 = new i(org.bouncycastle.util.i.valueOf(197124), "haraka-192s-simple", new a(false, 24, 16, 7, 14, 17, 63));
        haraka_192s_simple = iVar34;
        i iVar35 = new i(org.bouncycastle.util.i.valueOf(197125), "haraka-256f-simple", new a(false, 32, 16, 17, 9, 35, 68));
        haraka_256f_simple = iVar35;
        i iVar36 = new i(org.bouncycastle.util.i.valueOf(197126), "haraka-256s-simple", new a(false, 32, 16, 8, 14, 22, 64));
        haraka_256s_simple = iVar36;
        f36132d = new HashMap();
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, iVar12, iVar13, iVar14, iVar15, iVar16, iVar17, iVar18, iVar19, iVar20, iVar21, iVar22, iVar23, iVar24, iVar25, iVar26, iVar27, iVar28, iVar29, iVar30, iVar31, iVar32, iVar33, iVar34, iVar35, iVar36};
        for (int i10 = 0; i10 < 36; i10++) {
            i iVar37 = iVarArr[i10];
            f36132d.put(iVar37.getID(), iVar37);
        }
    }

    public i(Integer num, String str, g gVar) {
        this.f36133a = num;
        this.f36134b = str;
        this.f36135c = gVar;
    }

    public static i getParams(Integer num) {
        return (i) f36132d.get(num);
    }

    public int a() {
        return this.f36135c.getN();
    }

    public byte[] getEncoded() {
        return n.intToBigEndian(getID().intValue());
    }

    public Integer getID() {
        return this.f36133a;
    }

    public String getName() {
        return this.f36134b;
    }

    public static Integer getID(i iVar) {
        return iVar.getID();
    }
}
