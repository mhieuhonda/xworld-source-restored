package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class e1 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f34985c;

    public e1(int i10, int i11, f0 f0Var) {
        this.f34983a = i10;
        this.f34984b = i11;
        this.f34985c = f0Var;
    }

    @Override // org.bouncycastle.asn1.k0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return this.f34985c.c(this.f34983a, this.f34984b);
    }

    @Override // org.bouncycastle.asn1.k0
    public int getTagClass() {
        return this.f34983a;
    }

    @Override // org.bouncycastle.asn1.k0
    public int getTagNo() {
        return this.f34984b;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasContextTag() {
        return this.f34983a == 128;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasTag(int i10, int i11) {
        return this.f34983a == i10 && this.f34984b == i11;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasTagClass(int i10) {
        return this.f34983a == i10;
    }

    @Override // org.bouncycastle.asn1.k0
    public f parseBaseUniversal(boolean z10, int i10) throws IOException {
        return z10 ? this.f34985c.h(i10) : this.f34985c.e(i10);
    }

    @Override // org.bouncycastle.asn1.k0
    public f parseExplicitBaseObject() throws IOException {
        return this.f34985c.readObject();
    }

    @Override // org.bouncycastle.asn1.k0
    public k0 parseExplicitBaseTagged() throws IOException {
        return this.f34985c.i();
    }

    @Override // org.bouncycastle.asn1.k0
    public k0 parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return new e1(i10, i11, this.f34985c);
    }

    @Override // org.bouncycastle.asn1.k0, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasContextTag(int i10) {
        return this.f34983a == 128 && this.f34984b == i10;
    }
}
