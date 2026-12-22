package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class j extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static l f35163a = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected org.bouncycastle.math.ec.f f35164f;

    public j(org.bouncycastle.math.ec.f fVar) {
        this.f35164f = fVar;
    }

    public org.bouncycastle.math.ec.f getValue() {
        return this.f35164f;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        return new s1(f35163a.integerToBytes(this.f35164f.toBigInteger(), f35163a.getByteLength(this.f35164f)));
    }
}
