package dh;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24221f;

    public b(String str, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger) {
        super(eVar, iVar, bigInteger);
        this.f24221f = str;
    }

    public String getName() {
        return this.f24221f;
    }

    public b(String str, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        super(eVar, iVar, bigInteger, bigInteger2);
        this.f24221f = str;
    }

    public b(String str, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eVar, iVar, bigInteger, bigInteger2, bArr);
        this.f24221f = str;
    }
}
