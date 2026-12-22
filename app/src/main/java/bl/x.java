package bl;

import java.io.IOException;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.p0;

/* JADX INFO: loaded from: classes7.dex */
public class x extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f16292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f16293b;

    public x(a aVar, org.spongycastle.asn1.f fVar) throws IOException {
        this.f16293b = new p0(fVar);
        this.f16292a = aVar;
    }

    public static x getInstance(org.spongycastle.asn1.y yVar, boolean z10) {
        return getInstance(org.spongycastle.asn1.s.getInstance(yVar, z10));
    }

    public a getAlgorithm() {
        return this.f16292a;
    }

    public a getAlgorithmId() {
        return this.f16292a;
    }

    public org.spongycastle.asn1.r getPublicKey() throws IOException {
        return new org.spongycastle.asn1.j(this.f16293b.getOctets()).readObject();
    }

    public p0 getPublicKeyData() {
        return this.f16293b;
    }

    public org.spongycastle.asn1.r parsePublicKey() throws IOException {
        return new org.spongycastle.asn1.j(this.f16293b.getOctets()).readObject();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f16292a);
        gVar.add(this.f16293b);
        return new d1(gVar);
    }

    public static x getInstance(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(org.spongycastle.asn1.s.getInstance(obj));
        }
        return null;
    }

    public x(a aVar, byte[] bArr) {
        this.f16293b = new p0(bArr);
        this.f16292a = aVar;
    }

    public x(org.spongycastle.asn1.s sVar) {
        if (sVar.size() == 2) {
            Enumeration objects = sVar.getObjects();
            this.f16292a = a.getInstance(objects.nextElement());
            this.f16293b = p0.getInstance(objects.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
        }
    }
}
