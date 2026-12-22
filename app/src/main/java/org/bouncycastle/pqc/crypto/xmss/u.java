package org.bouncycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f36245i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f36246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f36249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f36253h;

    static {
        HashMap map = new HashMap();
        Integer numValueOf = org.bouncycastle.util.i.valueOf(1);
        org.bouncycastle.asn1.u uVar = of.b.id_sha256;
        map.put(numValueOf, new u(10, uVar));
        map.put(org.bouncycastle.util.i.valueOf(2), new u(16, uVar));
        map.put(org.bouncycastle.util.i.valueOf(3), new u(20, uVar));
        Integer numValueOf2 = org.bouncycastle.util.i.valueOf(4);
        org.bouncycastle.asn1.u uVar2 = of.b.id_sha512;
        map.put(numValueOf2, new u(10, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(5), new u(16, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(6), new u(20, uVar2));
        Integer numValueOf3 = org.bouncycastle.util.i.valueOf(7);
        org.bouncycastle.asn1.u uVar3 = of.b.id_shake128;
        map.put(numValueOf3, new u(10, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(8), new u(16, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(9), new u(20, uVar3));
        Integer numValueOf4 = org.bouncycastle.util.i.valueOf(10);
        org.bouncycastle.asn1.u uVar4 = of.b.id_shake256;
        map.put(numValueOf4, new u(10, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(11), new u(16, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(12), new u(20, uVar4));
        f36245i = DesugarCollections.unmodifiableMap(map);
    }

    public u(int i10, org.bouncycastle.asn1.u uVar) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (uVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f36247b = i10;
        this.f36248c = a();
        String strB = c.b(uVar);
        this.f36251f = strB;
        this.f36249d = uVar;
        j jVar = new j(uVar);
        this.f36253h = jVar;
        int treeDigestSize = jVar.getTreeDigestSize();
        this.f36252g = treeDigestSize;
        int winternitzParameter = jVar.getWinternitzParameter();
        this.f36250e = winternitzParameter;
        this.f36246a = b.lookup(strB, treeDigestSize, winternitzParameter, jVar.getLen(), i10);
    }

    public static u lookupByOID(int i10) {
        return (u) f36245i.get(org.bouncycastle.util.i.valueOf(i10));
    }

    public final int a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f36247b;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                return i10;
            }
            i10++;
        }
    }

    public int b() {
        return this.f36248c;
    }

    public int c() {
        return this.f36253h.getLen();
    }

    public t d() {
        return this.f36246a;
    }

    public String e() {
        return this.f36251f;
    }

    public h f() {
        return new h(this.f36253h);
    }

    public int g() {
        return this.f36250e;
    }

    public int getHeight() {
        return this.f36247b;
    }

    public org.bouncycastle.asn1.u getTreeDigestOID() {
        return this.f36249d;
    }

    public int getTreeDigestSize() {
        return this.f36252g;
    }

    public u(int i10, org.bouncycastle.crypto.o oVar) {
        this(i10, c.c(oVar.getAlgorithmName()));
    }
}
