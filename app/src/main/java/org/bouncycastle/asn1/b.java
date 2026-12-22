package org.bouncycastle.asn1;

import com.google.common.base.Ascii;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends y implements g0, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f34964b = new a(b.class, 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f34965c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f34966a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y c(b0 b0Var) {
            return b0Var.j();
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return b.h(s1Var.getOctets());
        }
    }

    public b(byte b10, int i10) {
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f34966a = new byte[]{(byte) i10, b10};
    }

    public static b getInstance(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof b) {
                return (b) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (b) f34964b.b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static b h(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i10 = bArr[0] & 255;
        if (i10 > 0) {
            if (i10 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b10 = bArr[length - 1];
            if (b10 != ((byte) ((255 << i10) & b10))) {
                return new f2(bArr, false);
            }
        }
        return new i1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (!(yVar instanceof b)) {
            return false;
        }
        byte[] bArr = this.f34966a;
        byte[] bArr2 = ((b) yVar).f34966a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i10 = length - 1;
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        int i12 = 255 << (bArr[0] & 255);
        return ((byte) (bArr[i10] & i12)) == ((byte) (bArr2[i10] & i12));
    }

    @Override // org.bouncycastle.asn1.y
    public y f() {
        return new i1(this.f34966a, false);
    }

    @Override // org.bouncycastle.asn1.y
    public y g() {
        return new f2(this.f34966a, false);
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getBitStream() throws IOException {
        byte[] bArr = this.f34966a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    public byte[] getBytes() {
        byte[] bArr = this.f34966a;
        if (bArr.length == 1) {
            return v.f35085c;
        }
        int i10 = bArr[0] & 255;
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr, 1, bArr.length);
        int length = bArrCopyOfRange.length - 1;
        bArrCopyOfRange[length] = (byte) (((byte) (255 << i10)) & bArrCopyOfRange[length]);
        return bArrCopyOfRange;
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.r2
    public y getLoadedObject() {
        return toASN1Primitive();
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getOctetStream() throws IOException {
        int i10 = this.f34966a[0] & 255;
        if (i10 == 0) {
            return getBitStream();
        }
        throw new IOException("expected octet-aligned bitstring, but found padBits: " + i10);
    }

    public byte[] getOctets() {
        byte[] bArr = this.f34966a;
        if (bArr[0] == 0) {
            return org.bouncycastle.util.a.copyOfRange(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    @Override // org.bouncycastle.asn1.c
    public int getPadBits() {
        return this.f34966a[0] & 255;
    }

    @Override // org.bouncycastle.asn1.g0
    public String getString() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i10 = 0; i10 != encoded.length; i10++) {
                byte b10 = encoded[i10];
                char[] cArr = f34965c;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & Ascii.SI]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        byte[] bArr = this.f34966a;
        if (bArr.length < 2) {
            return 1;
        }
        int i10 = bArr[0] & 255;
        int length = bArr.length - 1;
        return (org.bouncycastle.util.a.hashCode(bArr, 0, length) * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD) ^ ((byte) ((255 << i10) & bArr[length]));
    }

    public int intValue() {
        int iMin = Math.min(5, this.f34966a.length - 1);
        int i10 = 0;
        for (int i11 = 1; i11 < iMin; i11++) {
            i10 |= (255 & this.f34966a[i11]) << ((i11 - 1) * 8);
        }
        if (1 > iMin || iMin >= 5) {
            return i10;
        }
        byte[] bArr = this.f34966a;
        return ((((byte) (bArr[iMin] & (255 << (bArr[0] & 255)))) & 255) << ((iMin - 1) * 8)) | i10;
    }

    public c parser() {
        return this;
    }

    public String toString() {
        return getString();
    }

    public b(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f34966a = org.bouncycastle.util.a.prepend(bArr, (byte) i10);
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

    public static b getInstance(j0 j0Var, boolean z10) {
        return (b) f34964b.e(j0Var, z10);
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

    public b(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i10 = bArr[0] & 255;
            if (i10 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i10 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.f34966a = bArr;
    }
}
