package qk;

import org.spongycastle.asn1.p0;

/* JADX INFO: loaded from: classes7.dex */
public class b extends p0 {
    public static final int objectSigning = 16;
    public static final int objectSigningCA = 1;
    public static final int reserved = 8;
    public static final int smime = 32;
    public static final int smimeCA = 2;
    public static final int sslCA = 4;
    public static final int sslClient = 128;
    public static final int sslServer = 64;

    public b(int i10) {
        super(org.spongycastle.asn1.c.getBytes(i10), org.spongycastle.asn1.c.getPadBits(i10));
    }

    @Override // org.spongycastle.asn1.c
    public String toString() {
        return "NetscapeCertType: 0x" + Integer.toHexString(this.data[0] & 255);
    }

    public b(p0 p0Var) {
        super(p0Var.getBytes(), p0Var.getPadBits());
    }
}
