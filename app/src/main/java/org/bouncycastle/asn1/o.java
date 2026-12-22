package org.bouncycastle.asn1;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class o extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f35046c;

    public o(InputStream inputStream) {
        this(inputStream, y2.a(inputStream));
    }

    public static y c(int i10, q2 q2Var, byte[][] bArr) throws IOException {
        try {
            switch (i10) {
                case 1:
                    return d.h(e(q2Var, bArr));
                case 2:
                    return p.h(q2Var.g());
                case 3:
                    return b.h(q2Var.g());
                case 4:
                    return v.h(q2Var.g());
                case 5:
                    return q.h(q2Var.g());
                case 6:
                    u.h(q2Var.e());
                    return u.j(e(q2Var, bArr), true);
                case 7:
                    return t.h(q2Var.g());
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                default:
                    throw new IOException("unknown tag " + i10 + " encountered");
                case 10:
                    return h.h(e(q2Var, bArr), true);
                case 12:
                    return n0.h(q2Var.g());
                case 13:
                    a0.h(q2Var.e());
                    return a0.j(e(q2Var, bArr), true);
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i10 + " encountered");
                case 18:
                    return r.h(q2Var.g());
                case 19:
                    return z.h(q2Var.g());
                case 20:
                    return h0.h(q2Var.g());
                case 21:
                    return s0.h(q2Var.g());
                case 22:
                    return n.h(q2Var.g());
                case 23:
                    return m0.h(q2Var.g());
                case 24:
                    return l.k(q2Var.g());
                case 25:
                    return m.h(q2Var.g());
                case 26:
                    return t0.h(q2Var.g());
                case 27:
                    return k.h(q2Var.g());
                case 28:
                    return o0.h(q2Var.g());
                case 30:
                    return a.i(d(q2Var));
            }
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception(e10.getMessage(), e10);
        } catch (IllegalStateException e11) {
            throw new ASN1Exception(e11.getMessage(), e11);
        }
    }

    public static char[] d(q2 q2Var) throws IOException {
        int iE = q2Var.e();
        if ((iE & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i10 = iE / 2;
        char[] cArr = new char[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        int i12 = 0;
        while (iE >= 8) {
            if (oi.a.readFully(q2Var, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i12] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i12 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i12 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i12 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i12 += 4;
            iE -= 8;
        }
        if (iE > 0) {
            if (oi.a.readFully(q2Var, bArr, 0, iE) != iE) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i13 = i11 + 1;
                int i14 = bArr[i11] << 8;
                i11 += 2;
                cArr[i12] = (char) ((bArr[i13] & 255) | i14);
                i12++;
            } while (i11 < iE);
        }
        if (q2Var.e() == 0 && i10 == i12) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    public static byte[] e(q2 q2Var, byte[][] bArr) throws IOException {
        int iE = q2Var.e();
        if (iE >= bArr.length) {
            return q2Var.g();
        }
        byte[] bArr2 = bArr[iE];
        if (bArr2 == null) {
            bArr2 = new byte[iE];
            bArr[iE] = bArr2;
        }
        q2Var.f(bArr2);
        return bArr2;
    }

    public static int g(InputStream inputStream, int i10, boolean z10) throws IOException {
        int i11 = inputStream.read();
        if ((i11 >>> 7) == 0) {
            return i11;
        }
        if (128 == i11) {
            return -1;
        }
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == i11) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i12 = i11 & 127;
        int i13 = 0;
        int i14 = 0;
        do {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i13 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i13 = (i13 << 8) + i15;
            i14++;
        } while (i14 < i12);
        if (i13 < i10 || z10) {
            return i13;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i13 + " >= " + i10);
    }

    public static int h(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if (i12 < 31) {
            if (i12 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i13 = i12 & 127;
        if (i13 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((i12 & 128) != 0) {
            if ((i13 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            int i14 = i13 << 7;
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            i13 = i14 | (i15 & 127);
            i12 = i15;
        }
        return i13;
    }

    public b a(g gVar) throws ASN1Exception {
        int size = gVar.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            f fVar = gVar.get(i10);
            if (!(fVar instanceof b)) {
                throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + fVar.getClass());
            }
            bVarArr[i10] = (b) fVar;
        }
        return new u0(bVarArr);
    }

    public v b(g gVar) throws ASN1Exception {
        int size = gVar.size();
        v[] vVarArr = new v[size];
        for (int i10 = 0; i10 != size; i10++) {
            f fVar = gVar.get(i10);
            if (!(fVar instanceof v)) {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + fVar.getClass());
            }
            vVarArr[i10] = (v) fVar;
        }
        return new x0(vVarArr);
    }

    public y buildObject(int i10, int i11, int i12) throws IOException {
        q2 q2Var = new q2(this, i12, this.f35044a);
        if ((i10 & 224) == 0) {
            return c(i11, q2Var, this.f35046c);
        }
        int i13 = i10 & 192;
        if (i13 != 0) {
            return i(i13, i11, (i10 & 32) != 0, q2Var);
        }
        if (i11 == 3) {
            return a(k(q2Var));
        }
        if (i11 == 4) {
            return b(k(q2Var));
        }
        if (i11 == 8) {
            return i2.a(k(q2Var)).k();
        }
        if (i11 == 16) {
            return q2Var.e() < 1 ? i2.f35018a : this.f35045b ? new u2(q2Var.g()) : i2.a(k(q2Var));
        }
        if (i11 == 17) {
            return i2.b(k(q2Var));
        }
        throw new IOException("unknown tag " + i11 + " encountered");
    }

    public int f() {
        return this.f35044a;
    }

    public y i(int i10, int i11, boolean z10, q2 q2Var) {
        return !z10 ? j0.m(i10, i11, q2Var.g()) : j0.k(i10, i11, k(q2Var));
    }

    public g j() throws IOException {
        y object = readObject();
        if (object == null) {
            return new g(0);
        }
        g gVar = new g();
        do {
            gVar.add(object);
            object = readObject();
        } while (object != null);
        return gVar;
    }

    public g k(q2 q2Var) {
        int iE = q2Var.e();
        return iE < 1 ? new g(0) : new o(q2Var, iE, this.f35045b, this.f35046c).j();
    }

    public void readFully(byte[] bArr) throws IOException {
        if (oi.a.readFully(this, bArr, 0, bArr.length) != bArr.length) {
            throw new EOFException("EOF encountered in middle of object");
        }
    }

    public int readLength() throws IOException {
        return g(this, this.f35044a, false);
    }

    public y readObject() throws IOException {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iH = h(this, i10);
        int length = readLength();
        if (length >= 0) {
            try {
                return buildObject(i10, iH, length);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        if ((i10 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        f0 f0Var = new f0(new s2(this, this.f35044a), this.f35044a, this.f35046c);
        int i11 = i10 & 192;
        if (i11 != 0) {
            return f0Var.c(i11, iH);
        }
        if (iH == 3) {
            return v0.a(f0Var);
        }
        if (iH == 4) {
            return y0.a(f0Var);
        }
        if (iH == 8) {
            return k1.a(f0Var);
        }
        if (iH == 16) {
            return a1.a(f0Var);
        }
        if (iH == 17) {
            return c1.a(f0Var);
        }
        throw new IOException("unknown BER object encountered");
    }

    public o(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public o(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11][]);
    }

    public o(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.f35044a = i10;
        this.f35045b = z10;
        this.f35046c = bArr;
    }

    public o(InputStream inputStream, boolean z10) {
        this(inputStream, y2.a(inputStream), z10);
    }

    public o(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public o(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }
}
