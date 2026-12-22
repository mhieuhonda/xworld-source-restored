package org.spongycastle.asn1;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class x1 extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36671a;

    public x1(byte[] bArr) {
        this.f36671a = bArr;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        byte[] bArr = this.f36671a;
        return bArr != null ? a2.a(bArr.length) + 1 + this.f36671a.length : super.d().b();
    }

    @Override // org.spongycastle.asn1.s, org.spongycastle.asn1.r
    public r c() {
        if (this.f36671a != null) {
            f();
        }
        return super.c();
    }

    @Override // org.spongycastle.asn1.s, org.spongycastle.asn1.r
    public r d() {
        if (this.f36671a != null) {
            f();
        }
        return super.d();
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        byte[] bArr = this.f36671a;
        if (bArr != null) {
            qVar.f(48, bArr);
        } else {
            super.d().encode(qVar);
        }
    }

    public final void f() {
        w1 w1Var = new w1(this.f36671a);
        while (w1Var.hasMoreElements()) {
            this.seq.addElement(w1Var.nextElement());
        }
        this.f36671a = null;
    }

    @Override // org.spongycastle.asn1.s
    public synchronized f getObjectAt(int i10) {
        try {
            if (this.f36671a != null) {
                f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return super.getObjectAt(i10);
    }

    @Override // org.spongycastle.asn1.s
    public synchronized Enumeration getObjects() {
        byte[] bArr = this.f36671a;
        if (bArr == null) {
            return super.getObjects();
        }
        return new w1(bArr);
    }

    @Override // org.spongycastle.asn1.s
    public synchronized int size() {
        try {
            if (this.f36671a != null) {
                f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return super.size();
    }
}
