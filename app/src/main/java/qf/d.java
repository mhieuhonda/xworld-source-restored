package qf;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.v;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z1;

/* JADX INFO: loaded from: classes7.dex */
public class d extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f43493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public wf.b f43494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f43495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f43496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.bouncycastle.asn1.b f43497e;

    public d(b0 b0Var) {
        Enumeration objects = b0Var.getObjects();
        p pVar = p.getInstance(objects.nextElement());
        this.f43493a = pVar;
        int iB = b(pVar);
        this.f43494b = wf.b.getInstance(objects.nextElement());
        this.f43495c = v.getInstance(objects.nextElement());
        int i10 = -1;
        while (objects.hasMoreElements()) {
            j0 j0Var = (j0) objects.nextElement();
            int tagNo = j0Var.getTagNo();
            if (tagNo <= i10) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (tagNo == 0) {
                this.f43496d = d0.getInstance(j0Var, false);
            } else {
                if (tagNo != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iB < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f43497e = org.bouncycastle.asn1.b.getInstance(j0Var, false);
            }
            i10 = tagNo;
        }
    }

    public static int b(p pVar) {
        int iIntValueExact = pVar.intValueExact();
        if (iIntValueExact < 0 || iIntValueExact > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return iIntValueExact;
    }

    public static d getInstance(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(b0.getInstance(obj));
        }
        return null;
    }

    public d0 getAttributes() {
        return this.f43496d;
    }

    public v getPrivateKey() {
        return new s1(this.f43495c.getOctets());
    }

    public wf.b getPrivateKeyAlgorithm() {
        return this.f43494b;
    }

    public int getPrivateKeyLength() {
        return this.f43495c.getOctetsLength();
    }

    public org.bouncycastle.asn1.b getPublicKeyData() {
        return this.f43497e;
    }

    public p getVersion() {
        return this.f43493a;
    }

    public boolean hasPublicKey() {
        return this.f43497e != null;
    }

    public org.bouncycastle.asn1.f parsePrivateKey() throws IOException {
        return y.fromByteArray(this.f43495c.getOctets());
    }

    public org.bouncycastle.asn1.f parsePublicKey() throws IOException {
        org.bouncycastle.asn1.b bVar = this.f43497e;
        if (bVar == null) {
            return null;
        }
        return y.fromByteArray(bVar.getOctets());
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(5);
        gVar.add(this.f43493a);
        gVar.add(this.f43494b);
        gVar.add(this.f43495c);
        d0 d0Var = this.f43496d;
        if (d0Var != null) {
            gVar.add(new z1(false, 0, (org.bouncycastle.asn1.f) d0Var));
        }
        org.bouncycastle.asn1.b bVar = this.f43497e;
        if (bVar != null) {
            gVar.add(new z1(false, 1, (org.bouncycastle.asn1.f) bVar));
        }
        return new w1(gVar);
    }

    public d(wf.b bVar, org.bouncycastle.asn1.f fVar) throws IOException {
        this(bVar, fVar, null, null);
    }

    public static d getInstance(j0 j0Var, boolean z10) {
        return getInstance(b0.getInstance(j0Var, z10));
    }

    public d(wf.b bVar, org.bouncycastle.asn1.f fVar, d0 d0Var) throws IOException {
        this(bVar, fVar, d0Var, null);
    }

    public d(wf.b bVar, org.bouncycastle.asn1.f fVar, d0 d0Var, byte[] bArr) throws IOException {
        this.f43493a = new p(bArr != null ? org.bouncycastle.util.b.ONE : org.bouncycastle.util.b.ZERO);
        this.f43494b = bVar;
        this.f43495c = new s1(fVar);
        this.f43496d = d0Var;
        this.f43497e = bArr == null ? null : new i1(bArr);
    }
}
