package rg;

import org.bouncycastle.asn1.i1;

/* JADX INFO: loaded from: classes7.dex */
public class b extends i1 {
    public static final int objectSigning = 16;
    public static final int objectSigningCA = 1;
    public static final int reserved = 8;
    public static final int smime = 32;
    public static final int smimeCA = 2;
    public static final int sslCA = 4;
    public static final int sslClient = 128;
    public static final int sslServer = 64;

    public b(int i10) {
        super(org.bouncycastle.asn1.b.getBytes(i10), org.bouncycastle.asn1.b.getPadBits(i10));
    }

    public boolean hasUsages(int i10) {
        return (intValue() & i10) == i10;
    }

    @Override // org.bouncycastle.asn1.b
    public String toString() {
        return "NetscapeCertType: 0x" + Integer.toHexString(intValue());
    }

    public b(org.bouncycastle.asn1.b bVar) {
        super(bVar.getBytes(), bVar.getPadBits());
    }
}
