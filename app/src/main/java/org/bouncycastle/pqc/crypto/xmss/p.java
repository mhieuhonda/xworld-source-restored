package org.bouncycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f36214e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f36215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f36216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36218d;

    static {
        HashMap map = new HashMap();
        Integer numValueOf = org.bouncycastle.util.i.valueOf(1);
        org.bouncycastle.asn1.u uVar = of.b.id_sha256;
        map.put(numValueOf, new p(20, 2, uVar));
        map.put(org.bouncycastle.util.i.valueOf(2), new p(20, 4, uVar));
        map.put(org.bouncycastle.util.i.valueOf(3), new p(40, 2, uVar));
        map.put(org.bouncycastle.util.i.valueOf(4), new p(40, 4, uVar));
        map.put(org.bouncycastle.util.i.valueOf(5), new p(40, 8, uVar));
        map.put(org.bouncycastle.util.i.valueOf(6), new p(60, 3, uVar));
        map.put(org.bouncycastle.util.i.valueOf(7), new p(60, 6, uVar));
        map.put(org.bouncycastle.util.i.valueOf(8), new p(60, 12, uVar));
        Integer numValueOf2 = org.bouncycastle.util.i.valueOf(9);
        org.bouncycastle.asn1.u uVar2 = of.b.id_sha512;
        map.put(numValueOf2, new p(20, 2, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(10), new p(20, 4, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(11), new p(40, 2, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(12), new p(40, 4, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(13), new p(40, 8, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(14), new p(60, 3, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(15), new p(60, 6, uVar2));
        map.put(org.bouncycastle.util.i.valueOf(16), new p(60, 12, uVar2));
        Integer numValueOf3 = org.bouncycastle.util.i.valueOf(17);
        org.bouncycastle.asn1.u uVar3 = of.b.id_shake128;
        map.put(numValueOf3, new p(20, 2, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(18), new p(20, 4, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(19), new p(40, 2, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(20), new p(40, 4, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(21), new p(40, 8, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(22), new p(60, 3, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(23), new p(60, 6, uVar3));
        map.put(org.bouncycastle.util.i.valueOf(24), new p(60, 12, uVar3));
        Integer numValueOf4 = org.bouncycastle.util.i.valueOf(25);
        org.bouncycastle.asn1.u uVar4 = of.b.id_shake256;
        map.put(numValueOf4, new p(20, 2, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(26), new p(20, 4, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(27), new p(40, 2, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(28), new p(40, 4, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(29), new p(40, 8, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(30), new p(60, 3, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(31), new p(60, 6, uVar4));
        map.put(org.bouncycastle.util.i.valueOf(32), new p(60, 12, uVar4));
        f36214e = DesugarCollections.unmodifiableMap(map);
    }

    public p(int i10, int i11, org.bouncycastle.asn1.u uVar) {
        this.f36217c = i10;
        this.f36218d = i11;
        this.f36216b = new u(b(i10, i11), uVar);
        this.f36215a = a.lookup(getTreeDigest(), getTreeDigestSize(), a(), getLen(), getHeight(), i11);
    }

    public static int b(int i10, int i11) {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 != 1) {
            return i12;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public static p lookupByOID(int i10) {
        return (p) f36214e.get(org.bouncycastle.util.i.valueOf(i10));
    }

    public int a() {
        return this.f36216b.g();
    }

    public int getHeight() {
        return this.f36217c;
    }

    public int getLayers() {
        return this.f36218d;
    }

    public int getLen() {
        return this.f36216b.c();
    }

    public t getOid() {
        return this.f36215a;
    }

    public String getTreeDigest() {
        return this.f36216b.e();
    }

    public org.bouncycastle.asn1.u getTreeDigestOID() {
        return this.f36216b.getTreeDigestOID();
    }

    public int getTreeDigestSize() {
        return this.f36216b.getTreeDigestSize();
    }

    public h getWOTSPlus() {
        return this.f36216b.f();
    }

    public u getXMSSParameters() {
        return this.f36216b;
    }

    public p(int i10, int i11, org.bouncycastle.crypto.o oVar) {
        this(i10, i11, c.c(oVar.getAlgorithmName()));
    }
}
