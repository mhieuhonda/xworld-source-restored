package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.z0;
import org.spongycastle.math.ec.e;

/* JADX INFO: loaded from: classes7.dex */
public class l extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static n f36742a = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected org.spongycastle.math.ec.e f36743f;

    public l(org.spongycastle.math.ec.e eVar) {
        this.f36743f = eVar;
    }

    public org.spongycastle.math.ec.e getValue() {
        return this.f36743f;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return new z0(f36742a.integerToBytes(this.f36743f.toBigInteger(), f36742a.getByteLength(this.f36743f)));
    }

    public l(BigInteger bigInteger, org.spongycastle.asn1.o oVar) {
        this(new e.b(bigInteger, new BigInteger(1, oVar.getOctets())));
    }

    public l(int i10, int i11, int i12, int i13, org.spongycastle.asn1.o oVar) {
        this(new e.a(i10, i11, i12, i13, new BigInteger(1, oVar.getOctets())));
    }
}
