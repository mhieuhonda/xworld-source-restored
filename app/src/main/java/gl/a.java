package gl;

import il.m;
import il.q;
import il.r;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.n;
import org.spongycastle.math.ec.f;
import org.spongycastle.math.ec.i;
import org.spongycastle.math.ec.t;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.spongycastle.crypto.c, org.spongycastle.math.ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f25343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecureRandom f25344b;

    public f createBasePointMultiplier() {
        return new i();
    }

    @Override // org.spongycastle.crypto.c
    public org.spongycastle.crypto.b generateKeyPair() {
        BigInteger n10 = this.f25343a.getN();
        int iBitLength = n10.bitLength();
        int i10 = iBitLength >>> 2;
        while (true) {
            BigInteger bigInteger = new BigInteger(iBitLength, this.f25344b);
            if (bigInteger.compareTo(org.spongycastle.math.ec.c.TWO) >= 0 && bigInteger.compareTo(n10) < 0 && t.getNafWeight(bigInteger) >= i10) {
                return new org.spongycastle.crypto.b((il.a) new r(createBasePointMultiplier().multiply(this.f25343a.getG(), bigInteger), this.f25343a), (il.a) new q(bigInteger, this.f25343a));
            }
        }
    }

    @Override // org.spongycastle.crypto.c
    public void init(n nVar) {
        il.n nVar2 = (il.n) nVar;
        this.f25344b = nVar2.getRandom();
        this.f25343a = nVar2.getDomainParameters();
        if (this.f25344b == null) {
            this.f25344b = new SecureRandom();
        }
    }
}
