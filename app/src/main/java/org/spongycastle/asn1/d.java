package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f36588b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f36589c = {0};
    public static final d FALSE = new d(false);
    public static final d TRUE = new d(true);

    public d(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        if (b10 == 0) {
            this.f36590a = f36589c;
        } else if ((b10 & 255) == 255) {
            this.f36590a = f36588b;
        } else {
            this.f36590a = org.spongycastle.util.a.clone(bArr);
        }
    }

    public static d e(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        return b10 == 0 ? FALSE : (b10 & 255) == 255 ? TRUE : new d(bArr);
    }

    public static d getInstance(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (d) r.fromByteArray((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        return (rVar instanceof d) && this.f36590a[0] == ((d) rVar).f36590a[0];
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return 3;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(1, this.f36590a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return this.f36590a[0];
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public boolean isTrue() {
        return this.f36590a[0] != 0;
    }

    public String toString() {
        return this.f36590a[0] != 0 ? "TRUE" : "FALSE";
    }

    public d(boolean z10) {
        this.f36590a = z10 ? f36588b : f36589c;
    }

    public static d getInstance(boolean z10) {
        return z10 ? TRUE : FALSE;
    }

    public static d getInstance(int i10) {
        return i10 != 0 ? TRUE : FALSE;
    }

    public static d getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof d)) {
            return e(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
