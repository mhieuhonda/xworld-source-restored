package sl;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.math.ec.d f45655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f45656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.math.ec.g f45657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f45658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f45659e;

    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        this.f45655a = dVar;
        this.f45657c = gVar.normalize();
        this.f45658d = bigInteger;
        this.f45659e = BigInteger.valueOf(1L);
        this.f45656b = null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return getCurve().equals(dVar.getCurve()) && getG().equals(dVar.getG());
    }

    public org.spongycastle.math.ec.d getCurve() {
        return this.f45655a;
    }

    public org.spongycastle.math.ec.g getG() {
        return this.f45657c;
    }

    public BigInteger getH() {
        return this.f45659e;
    }

    public BigInteger getN() {
        return this.f45658d;
    }

    public byte[] getSeed() {
        return this.f45656b;
    }

    public int hashCode() {
        return getCurve().hashCode() ^ getG().hashCode();
    }

    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f45655a = dVar;
        this.f45657c = gVar.normalize();
        this.f45658d = bigInteger;
        this.f45659e = bigInteger2;
        this.f45656b = null;
    }

    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f45655a = dVar;
        this.f45657c = gVar.normalize();
        this.f45658d = bigInteger;
        this.f45659e = bigInteger2;
        this.f45656b = bArr;
    }
}
