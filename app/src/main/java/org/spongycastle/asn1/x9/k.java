package org.spongycastle.asn1.x9;

import org.spongycastle.asn1.r;
import org.spongycastle.asn1.z0;

/* JADX INFO: loaded from: classes7.dex */
public class k extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.spongycastle.asn1.o f36739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.math.ec.d f36740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.math.ec.g f36741c;

    public k(org.spongycastle.math.ec.g gVar) {
        this(gVar, false);
    }

    public synchronized org.spongycastle.math.ec.g getPoint() {
        try {
            if (this.f36741c == null) {
                this.f36741c = this.f36740b.decodePoint(this.f36739a.getOctets()).normalize();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f36741c;
    }

    public byte[] getPointEncoding() {
        return org.spongycastle.util.a.clone(this.f36739a.getOctets());
    }

    public boolean isPointCompressed() {
        byte b10;
        byte[] octets = this.f36739a.getOctets();
        return octets != null && octets.length > 0 && ((b10 = octets[0]) == 2 || b10 == 3);
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return this.f36739a;
    }

    public k(org.spongycastle.math.ec.g gVar, boolean z10) {
        this.f36741c = gVar.normalize();
        this.f36739a = new z0(gVar.getEncoded(z10));
    }

    public k(org.spongycastle.math.ec.d dVar, byte[] bArr) {
        this.f36740b = dVar;
        this.f36739a = new z0(org.spongycastle.util.a.clone(bArr));
    }

    public k(org.spongycastle.math.ec.d dVar, org.spongycastle.asn1.o oVar) {
        this(dVar, oVar.getOctets());
    }
}
