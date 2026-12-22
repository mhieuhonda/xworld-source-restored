package org.spongycastle.asn1;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f36584a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    protected final byte[] data;
    protected final int padBits;

    public c(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.data = org.spongycastle.util.a.clone(bArr);
        this.padBits = i10;
    }

    public static byte[] derForm(byte[] bArr, int i10) {
        byte[] bArrClone = org.spongycastle.util.a.clone(bArr);
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrClone[length] = (byte) ((255 << i10) & bArrClone[length]);
        }
        return bArrClone;
    }

    public static c e(int i10, InputStream inputStream) throws IOException {
        if (i10 < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i11 = inputStream.read();
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        if (i12 != 0) {
            if (jm.a.readFully(inputStream, bArr) != i12) {
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            if (i11 > 0 && i11 < 8) {
                byte b10 = bArr[i10 - 2];
                if (b10 != ((byte) ((255 << i11) & b10))) {
                    return new o1(bArr, i11);
                }
            }
        }
        return new p0(bArr, i11);
    }

    public static byte[] getBytes(int i10) {
        if (i10 == 0) {
            return new byte[0];
        }
        int i11 = 4;
        for (int i12 = 3; i12 >= 1 && ((255 << (i12 * 8)) & i10) == 0; i12--) {
            i11--;
        }
        byte[] bArr = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr[i13] = (byte) ((i10 >> (i13 * 8)) & 255);
        }
        return bArr;
    }

    public static int getPadBits(int i10) {
        int i11;
        int i12 = 3;
        while (true) {
            if (i12 < 0) {
                i11 = 0;
                break;
            }
            if (i12 != 0) {
                int i13 = i10 >> (i12 * 8);
                if (i13 != 0) {
                    i11 = i13 & 255;
                    break;
                }
                i12--;
            } else {
                if (i10 != 0) {
                    i11 = i10 & 255;
                    break;
                }
                i12--;
            }
        }
        if (i11 == 0) {
            return 0;
        }
        int i14 = 1;
        while (true) {
            i11 <<= 1;
            if ((i11 & 255) == 0) {
                return 8 - i14;
            }
            i14++;
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (!(rVar instanceof c)) {
            return false;
        }
        c cVar = (c) rVar;
        return this.padBits == cVar.padBits && org.spongycastle.util.a.areEqual(getBytes(), cVar.getBytes());
    }

    @Override // org.spongycastle.asn1.r
    public r c() {
        return new p0(this.data, this.padBits);
    }

    @Override // org.spongycastle.asn1.r
    public r d() {
        return new o1(this.data, this.padBits);
    }

    public r getLoadedObject() {
        return toASN1Primitive();
    }

    public byte[] getOctets() {
        if (this.padBits == 0) {
            return org.spongycastle.util.a.clone(this.data);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new q(byteArrayOutputStream).writeObject(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i10 = 0; i10 != byteArray.length; i10++) {
                char[] cArr = f36584a;
                stringBuffer.append(cArr[(byteArray[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i10] & Ascii.SI]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return this.padBits ^ org.spongycastle.util.a.hashCode(getBytes());
    }

    public int intValue() {
        byte[] bArrDerForm = this.data;
        int i10 = this.padBits;
        if (i10 > 0 && bArrDerForm.length <= 4) {
            bArrDerForm = derForm(bArrDerForm, i10);
        }
        int i11 = 0;
        for (int i12 = 0; i12 != bArrDerForm.length && i12 != 4; i12++) {
            i11 |= (bArrDerForm[i12] & 255) << (i12 * 8);
        }
        return i11;
    }

    public String toString() {
        return getString();
    }

    public int getPadBits() {
        return this.padBits;
    }

    public byte[] getBytes() {
        return derForm(this.data, this.padBits);
    }
}
