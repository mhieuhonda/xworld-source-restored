package org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class q0 extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f36634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f36635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f36636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f36638e;

    public q0(g gVar) {
        int i10 = 0;
        r rVarE = e(gVar, 0);
        if (rVarE instanceof n) {
            this.f36634a = (n) rVarE;
            rVarE = e(gVar, 1);
            i10 = 1;
        }
        if (rVarE instanceof k) {
            this.f36635b = (k) rVarE;
            i10++;
            rVarE = e(gVar, i10);
        }
        if (!(rVarE instanceof y)) {
            this.f36636c = rVarE;
            i10++;
            rVarE = e(gVar, i10);
        }
        if (gVar.size() != i10 + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(rVarE instanceof y)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        y yVar = (y) rVarE;
        h(yVar.getTagNo());
        this.f36638e = yVar.getObject();
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        r rVar2;
        k kVar;
        n nVar;
        if (!(rVar instanceof q0)) {
            return false;
        }
        if (this == rVar) {
            return true;
        }
        q0 q0Var = (q0) rVar;
        n nVar2 = this.f36634a;
        if (nVar2 != null && ((nVar = q0Var.f36634a) == null || !nVar.equals(nVar2))) {
            return false;
        }
        k kVar2 = this.f36635b;
        if (kVar2 != null && ((kVar = q0Var.f36635b) == null || !kVar.equals(kVar2))) {
            return false;
        }
        r rVar3 = this.f36636c;
        if (rVar3 == null || ((rVar2 = q0Var.f36636c) != null && rVar2.equals(rVar3))) {
            return this.f36638e.equals(q0Var.f36638e);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return getEncoded().length;
    }

    public final r e(g gVar, int i10) {
        if (gVar.size() > i10) {
            return gVar.get(i10).toASN1Primitive();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        n nVar = this.f36634a;
        if (nVar != null) {
            byteArrayOutputStream.write(nVar.getEncoded("DER"));
        }
        k kVar = this.f36635b;
        if (kVar != null) {
            byteArrayOutputStream.write(kVar.getEncoded("DER"));
        }
        r rVar = this.f36636c;
        if (rVar != null) {
            byteArrayOutputStream.write(rVar.getEncoded("DER"));
        }
        byteArrayOutputStream.write(new i1(true, this.f36637d, this.f36638e).getEncoded("DER"));
        qVar.e(32, 8, byteArrayOutputStream.toByteArray());
    }

    public final void f(r rVar) {
        this.f36636c = rVar;
    }

    public final void g(n nVar) {
        this.f36634a = nVar;
    }

    public r getDataValueDescriptor() {
        return this.f36636c;
    }

    public n getDirectReference() {
        return this.f36634a;
    }

    public int getEncoding() {
        return this.f36637d;
    }

    public r getExternalContent() {
        return this.f36638e;
    }

    public k getIndirectReference() {
        return this.f36635b;
    }

    public final void h(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            this.f36637d = i10;
            return;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        n nVar = this.f36634a;
        int iHashCode = nVar != null ? nVar.hashCode() : 0;
        k kVar = this.f36635b;
        if (kVar != null) {
            iHashCode ^= kVar.hashCode();
        }
        r rVar = this.f36636c;
        if (rVar != null) {
            iHashCode ^= rVar.hashCode();
        }
        return iHashCode ^ this.f36638e.hashCode();
    }

    public final void i(r rVar) {
        this.f36638e = rVar;
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return true;
    }

    public final void j(k kVar) {
        this.f36635b = kVar;
    }

    public q0(n nVar, k kVar, r rVar, i1 i1Var) {
        this(nVar, kVar, rVar, i1Var.getTagNo(), i1Var.toASN1Primitive());
    }

    public q0(n nVar, k kVar, r rVar, int i10, r rVar2) {
        g(nVar);
        j(kVar);
        f(rVar);
        h(i10);
        i(rVar2.toASN1Primitive());
    }
}
