package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f36195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f36201g;

    public j(org.bouncycastle.asn1.u uVar) {
        if (uVar == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f36201g = uVar;
        org.bouncycastle.crypto.o oVarA = c.a(uVar);
        int digestSize = y.getDigestSize(oVarA);
        this.f36196b = digestSize;
        this.f36197c = 16;
        int iCeil = (int) Math.ceil(((double) (digestSize * 8)) / ((double) y.log2(16)));
        this.f36199e = iCeil;
        int iFloor = ((int) Math.floor(y.log2((16 - 1) * iCeil) / y.log2(16))) + 1;
        this.f36200f = iFloor;
        int i10 = iCeil + iFloor;
        this.f36198d = i10;
        i iVarLookup = i.lookup(oVarA.getAlgorithmName(), digestSize, 16, i10);
        this.f36195a = iVarLookup;
        if (iVarLookup != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + oVarA.getAlgorithmName());
    }

    public int getLen() {
        return this.f36198d;
    }

    public int getLen1() {
        return this.f36199e;
    }

    public int getLen2() {
        return this.f36200f;
    }

    public t getOid() {
        return this.f36195a;
    }

    public org.bouncycastle.asn1.u getTreeDigest() {
        return this.f36201g;
    }

    public int getTreeDigestSize() {
        return this.f36196b;
    }

    public int getWinternitzParameter() {
        return this.f36197c;
    }
}
