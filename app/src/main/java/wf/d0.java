package wf;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.w1;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f47411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.asn1.b f47412b;

    public d0(org.bouncycastle.asn1.b0 b0Var) {
        if (b0Var.size() == 2) {
            Enumeration objects = b0Var.getObjects();
            this.f47411a = b.getInstance(objects.nextElement());
            this.f47412b = org.bouncycastle.asn1.b.getInstance(objects.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + b0Var.size());
        }
    }

    public static d0 getInstance(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        if (obj != null) {
            return new d0(org.bouncycastle.asn1.b0.getInstance(obj));
        }
        return null;
    }

    public b getAlgorithm() {
        return this.f47411a;
    }

    public b getAlgorithmId() {
        return this.f47411a;
    }

    public org.bouncycastle.asn1.y getPublicKey() throws IOException {
        return org.bouncycastle.asn1.y.fromByteArray(this.f47412b.getOctets());
    }

    public org.bouncycastle.asn1.b getPublicKeyData() {
        return this.f47412b;
    }

    public org.bouncycastle.asn1.y parsePublicKey() throws IOException {
        return org.bouncycastle.asn1.y.fromByteArray(this.f47412b.getOctets());
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.add(this.f47411a);
        gVar.add(this.f47412b);
        return new w1(gVar);
    }

    public d0(b bVar, org.bouncycastle.asn1.b bVar2) {
        this.f47412b = bVar2;
        this.f47411a = bVar;
    }

    public static d0 getInstance(org.bouncycastle.asn1.j0 j0Var, boolean z10) {
        return getInstance(org.bouncycastle.asn1.b0.getInstance(j0Var, z10));
    }

    public d0(b bVar, org.bouncycastle.asn1.f fVar) throws IOException {
        this.f47412b = new i1(fVar);
        this.f47411a = bVar;
    }

    public d0(b bVar, byte[] bArr) {
        this.f47412b = new i1(bArr);
        this.f47411a = bVar;
    }
}
