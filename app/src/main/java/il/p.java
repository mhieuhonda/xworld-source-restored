package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.spongycastle.asn1.n f25775f;

    public p(org.spongycastle.asn1.n nVar, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        this(nVar, dVar, gVar, bigInteger, null, null);
    }

    public org.spongycastle.asn1.n getName() {
        return this.f25775f;
    }

    public p(org.spongycastle.asn1.n nVar, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(nVar, dVar, gVar, bigInteger, bigInteger2, null);
    }

    public p(org.spongycastle.asn1.n nVar, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(dVar, gVar, bigInteger, bigInteger2, bArr);
        this.f25775f = nVar;
    }
}
