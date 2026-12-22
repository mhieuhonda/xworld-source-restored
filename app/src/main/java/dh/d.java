package dh;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.math.ec.e f24223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f24224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.math.ec.i f24225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f24226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f24227e;

    public d(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger) {
        this.f24223a = eVar;
        this.f24225c = iVar.normalize();
        this.f24226d = bigInteger;
        this.f24227e = BigInteger.valueOf(1L);
        this.f24224b = null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return getCurve().equals(dVar.getCurve()) && getG().equals(dVar.getG());
    }

    public org.bouncycastle.math.ec.e getCurve() {
        return this.f24223a;
    }

    public org.bouncycastle.math.ec.i getG() {
        return this.f24225c;
    }

    public BigInteger getH() {
        return this.f24227e;
    }

    public BigInteger getN() {
        return this.f24226d;
    }

    public byte[] getSeed() {
        return this.f24224b;
    }

    public int hashCode() {
        return getCurve().hashCode() ^ getG().hashCode();
    }

    public d(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f24223a = eVar;
        this.f24225c = iVar.normalize();
        this.f24226d = bigInteger;
        this.f24227e = bigInteger2;
        this.f24224b = null;
    }

    public d(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f24223a = eVar;
        this.f24225c = iVar.normalize();
        this.f24226d = bigInteger;
        this.f24227e = bigInteger2;
        this.f24224b = bArr;
    }
}
