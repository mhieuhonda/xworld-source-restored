package uk;

import java.io.IOException;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.i1;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.o;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.u;
import org.spongycastle.asn1.y;
import org.spongycastle.asn1.z0;

/* JADX INFO: loaded from: classes7.dex */
public class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f46723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bl.a f46724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f46725c;

    public d(bl.a aVar, org.spongycastle.asn1.f fVar) throws IOException {
        this(aVar, fVar, null);
    }

    public static d getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, z10));
    }

    public bl.a getAlgorithmId() {
        return this.f46724b;
    }

    public u getAttributes() {
        return this.f46725c;
    }

    public r getPrivateKey() {
        try {
            return parsePrivateKey().toASN1Primitive();
        } catch (IOException unused) {
            throw new IllegalStateException("unable to parse private key");
        }
    }

    public bl.a getPrivateKeyAlgorithm() {
        return this.f46724b;
    }

    public org.spongycastle.asn1.f parsePrivateKey() throws IOException {
        return r.fromByteArray(this.f46723a.getOctets());
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(new k(0L));
        gVar.add(this.f46724b);
        gVar.add(this.f46723a);
        if (this.f46725c != null) {
            gVar.add(new i1(false, 0, this.f46725c));
        }
        return new d1(gVar);
    }

    public d(bl.a aVar, org.spongycastle.asn1.f fVar, u uVar) throws IOException {
        this.f46723a = new z0(fVar.toASN1Primitive().getEncoded("DER"));
        this.f46724b = aVar;
        this.f46725c = uVar;
    }

    public static d getInstance(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(s.getInstance(obj));
        }
        return null;
    }

    public d(s sVar) {
        Enumeration objects = sVar.getObjects();
        if (((k) objects.nextElement()).getValue().intValue() == 0) {
            this.f46724b = bl.a.getInstance(objects.nextElement());
            this.f46723a = o.getInstance(objects.nextElement());
            if (objects.hasMoreElements()) {
                this.f46725c = u.getInstance((y) objects.nextElement(), false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for private key info");
    }
}
