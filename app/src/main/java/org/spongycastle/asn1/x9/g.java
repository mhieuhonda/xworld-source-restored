package org.spongycastle.asn1.x9;

import org.spongycastle.asn1.r;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class g extends org.spongycastle.asn1.m implements org.spongycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f36727a;

    public g(i iVar) {
        this.f36727a = null;
        this.f36727a = iVar.toASN1Primitive();
    }

    public static g getInstance(Object obj) {
        if (obj == null || (obj instanceof g)) {
            return (g) obj;
        }
        if (obj instanceof r) {
            return new g((r) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new g(r.fromByteArray((byte[]) obj));
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to parse encoded data: " + e10.getMessage());
        }
    }

    public r getParameters() {
        return this.f36727a;
    }

    public boolean isImplicitlyCA() {
        return this.f36727a instanceof org.spongycastle.asn1.l;
    }

    public boolean isNamedCurve() {
        return this.f36727a instanceof org.spongycastle.asn1.n;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return this.f36727a;
    }

    public g(org.spongycastle.asn1.n nVar) {
        this.f36727a = nVar;
    }

    public g(org.spongycastle.asn1.l lVar) {
        this.f36727a = lVar;
    }

    public g(r rVar) {
        this.f36727a = rVar;
    }

    public static g getInstance(y yVar, boolean z10) {
        return getInstance(yVar.getObject());
    }
}
