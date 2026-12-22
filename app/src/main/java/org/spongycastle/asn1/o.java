package org.spongycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class o extends r implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36629a;

    public o(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.f36629a = bArr;
    }

    public static o getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        return (z10 || (object instanceof o)) ? getInstance(object) : e0.f(s.getInstance(object));
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof o) {
            return org.spongycastle.util.a.areEqual(this.f36629a, ((o) rVar).f36629a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public r c() {
        return new z0(this.f36629a);
    }

    @Override // org.spongycastle.asn1.r
    public r d() {
        return new z0(this.f36629a);
    }

    @Override // org.spongycastle.asn1.p, org.spongycastle.asn1.u1
    public r getLoadedObject() {
        return toASN1Primitive();
    }

    @Override // org.spongycastle.asn1.p
    public InputStream getOctetStream() {
        return new ByteArrayInputStream(this.f36629a);
    }

    public byte[] getOctets() {
        return this.f36629a;
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(getOctets());
    }

    public p parser() {
        return this;
    }

    public String toString() {
        return "#" + Strings.fromByteArray(org.spongycastle.util.encoders.d.encode(this.f36629a));
    }

    public static o getInstance(Object obj) {
        if (obj != null && !(obj instanceof o)) {
            if (obj instanceof byte[]) {
                try {
                    return getInstance(r.fromByteArray((byte[]) obj));
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
                }
            }
            if (obj instanceof f) {
                r aSN1Primitive = ((f) obj).toASN1Primitive();
                if (aSN1Primitive instanceof o) {
                    return (o) aSN1Primitive;
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (o) obj;
    }
}
