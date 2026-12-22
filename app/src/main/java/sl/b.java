package sl;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f45653f;

    public b(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        super(dVar, gVar, bigInteger);
        this.f45653f = str;
    }

    public String getName() {
        return this.f45653f;
    }

    public b(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        super(dVar, gVar, bigInteger, bigInteger2);
        this.f45653f = str;
    }

    public b(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(dVar, gVar, bigInteger, bigInteger2, bArr);
        this.f45653f = str;
    }
}
