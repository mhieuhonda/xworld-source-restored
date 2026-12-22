package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m implements org.spongycastle.math.ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.math.ec.d f25768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.math.ec.g f25770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f25771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f25772e;

    public m(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        this(dVar, gVar, bigInteger, org.spongycastle.math.ec.c.ONE, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f25768a.equals(mVar.f25768a) && this.f25770c.equals(mVar.f25770c) && this.f25771d.equals(mVar.f25771d) && this.f25772e.equals(mVar.f25772e)) {
                return true;
            }
        }
        return false;
    }

    public org.spongycastle.math.ec.d getCurve() {
        return this.f25768a;
    }

    public org.spongycastle.math.ec.g getG() {
        return this.f25770c;
    }

    public BigInteger getH() {
        return this.f25772e;
    }

    public BigInteger getN() {
        return this.f25771d;
    }

    public byte[] getSeed() {
        return org.spongycastle.util.a.clone(this.f25769b);
    }

    public int hashCode() {
        return (((((this.f25768a.hashCode() * 37) ^ this.f25770c.hashCode()) * 37) ^ this.f25771d.hashCode()) * 37) ^ this.f25772e.hashCode();
    }

    public m(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, gVar, bigInteger, bigInteger2, null);
    }

    public m(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f25768a = dVar;
        this.f25770c = gVar.normalize();
        this.f25771d = bigInteger;
        this.f25772e = bigInteger2;
        this.f25769b = bArr;
    }
}
