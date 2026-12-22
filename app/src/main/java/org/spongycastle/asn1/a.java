package org.spongycastle.asn1;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends r {
    protected final boolean isConstructed;
    protected final byte[] octets;
    protected final int tag;

    public a(boolean z10, int i10, byte[] bArr) {
        this.isConstructed = z10;
        this.tag = i10;
        this.octets = org.spongycastle.util.a.clone(bArr);
    }

    public static a getInstance(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        try {
            return getInstance(r.fromByteArray((byte[]) obj));
        } catch (IOException e10) {
            throw new IllegalArgumentException("Failed to construct object from byte[]: " + e10.getMessage());
        }
    }

    public static int getLengthOfHeader(byte[] bArr) {
        byte b10 = bArr[1];
        int i10 = b10 & 255;
        if (i10 == 128 || i10 <= 127) {
            return 2;
        }
        int i11 = b10 & 127;
        if (i11 <= 4) {
            return i11 + 2;
        }
        throw new IllegalStateException("DER length more than 4 bytes: " + i11);
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (!(rVar instanceof a)) {
            return false;
        }
        a aVar = (a) rVar;
        return this.isConstructed == aVar.isConstructed && this.tag == aVar.tag && org.spongycastle.util.a.areEqual(this.octets, aVar.octets);
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.b(this.tag) + a2.a(this.octets.length) + this.octets.length;
    }

    public final byte[] e(int i10, byte[] bArr) {
        int i11;
        if ((bArr[0] & Ascii.US) == 31) {
            byte b10 = bArr[1];
            int i12 = b10 & 255;
            if ((b10 & 127) == 0) {
                throw new ASN1ParsingException("corrupted stream - invalid high tag number found");
            }
            i11 = 2;
            while (i12 >= 0 && (i12 & 128) != 0) {
                i12 = bArr[i11] & 255;
                i11++;
            }
        } else {
            i11 = 1;
        }
        int length = bArr.length - i11;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, i11, bArr2, 1, length);
        bArr2[0] = (byte) i10;
        return bArr2;
    }

    public int getApplicationTag() {
        return this.tag;
    }

    public byte[] getContents() {
        return org.spongycastle.util.a.clone(this.octets);
    }

    public r getObject() throws IOException {
        return r.fromByteArray(getContents());
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        boolean z10 = this.isConstructed;
        return ((z10 ? 1 : 0) ^ this.tag) ^ org.spongycastle.util.a.hashCode(this.octets);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return this.isConstructed;
    }

    public r getObject(int i10) throws IOException {
        if (i10 >= 31) {
            throw new IOException("unsupported tag number");
        }
        byte[] encoded = getEncoded();
        byte[] bArrE = e(i10, encoded);
        if ((encoded[0] & 32) != 0) {
            bArrE[0] = (byte) (bArrE[0] | 32);
        }
        return r.fromByteArray(bArrE);
    }
}
