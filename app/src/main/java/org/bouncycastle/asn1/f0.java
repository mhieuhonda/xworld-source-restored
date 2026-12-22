package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f34986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f34988c;

    public f0(InputStream inputStream) {
        this(inputStream, y2.a(inputStream));
    }

    public f a(int i10) throws IOException {
        k(false);
        int iH = o.h(this.f34986a, i10);
        int iG = o.g(this.f34986a, this.f34987b, iH == 3 || iH == 4 || iH == 16 || iH == 17 || iH == 8);
        if (iG < 0) {
            if ((i10 & 32) == 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            f0 f0Var = new f0(new s2(this.f34986a, this.f34987b), this.f34987b, this.f34988c);
            int i11 = i10 & 192;
            return i11 != 0 ? new e1(i11, iH, f0Var) : f0Var.e(iH);
        }
        q2 q2Var = new q2(this.f34986a, iG, this.f34987b);
        if ((i10 & 224) == 0) {
            return g(iH, q2Var);
        }
        f0 f0Var2 = new f0(q2Var, q2Var.d(), this.f34988c);
        int i12 = i10 & 192;
        if (i12 != 0) {
            return new p2(i12, iH, (i10 & 32) != 0, f0Var2);
        }
        return f0Var2.d(iH);
    }

    public y b(int i10, int i11, boolean z10) {
        return !z10 ? j0.m(i10, i11, ((q2) this.f34986a).g()) : j0.k(i10, i11, j());
    }

    public y c(int i10, int i11) {
        return j0.l(i10, i11, j());
    }

    public f d(int i10) throws ASN1Exception {
        if (i10 == 3) {
            return new v0(this);
        }
        if (i10 == 4) {
            return new y0(this);
        }
        if (i10 == 8) {
            return new k1(this);
        }
        if (i10 == 16) {
            return new l2(this);
        }
        if (i10 == 17) {
            return new n2(this);
        }
        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(i10));
    }

    public f e(int i10) throws ASN1Exception {
        if (i10 == 3) {
            return new v0(this);
        }
        if (i10 == 4) {
            return new y0(this);
        }
        if (i10 == 8) {
            return new k1(this);
        }
        if (i10 == 16) {
            return new a1(this);
        }
        if (i10 == 17) {
            return new c1(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    public f f(int i10) {
        return g(i10, (q2) this.f34986a);
    }

    public f g(int i10, q2 q2Var) throws ASN1Exception {
        if (i10 == 3) {
            return new g2(q2Var);
        }
        if (i10 == 4) {
            return new t1(q2Var);
        }
        if (i10 == 8) {
            throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
        }
        if (i10 == 16) {
            throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        }
        if (i10 == 17) {
            throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        try {
            return o.c(i10, q2Var, this.f34988c);
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception("corrupted stream detected", e10);
        }
    }

    public f h(int i10) throws IOException {
        if (i10 < 0 || i10 > 30) {
            throw new IllegalArgumentException("invalid universal tag number: " + i10);
        }
        int i11 = this.f34986a.read();
        if (i11 < 0) {
            return null;
        }
        if ((i11 & (-33)) == i10) {
            return a(i11);
        }
        throw new IOException("unexpected identifier encountered: " + i11);
    }

    public k0 i() throws IOException {
        int i10 = this.f34986a.read();
        if (i10 < 0) {
            return null;
        }
        if ((i10 & 192) != 0) {
            return (k0) a(i10);
        }
        throw new ASN1Exception("no tagged object found");
    }

    public g j() throws IOException {
        int i10 = this.f34986a.read();
        if (i10 < 0) {
            return new g(0);
        }
        g gVar = new g();
        do {
            f fVarA = a(i10);
            gVar.add(fVarA instanceof r2 ? ((r2) fVarA).getLoadedObject() : fVarA.toASN1Primitive());
            i10 = this.f34986a.read();
        } while (i10 >= 0);
        return gVar;
    }

    public final void k(boolean z10) {
        InputStream inputStream = this.f34986a;
        if (inputStream instanceof s2) {
            ((s2) inputStream).f(z10);
        }
    }

    public f readObject() throws IOException {
        int i10 = this.f34986a.read();
        if (i10 < 0) {
            return null;
        }
        return a(i10);
    }

    public f0(InputStream inputStream, int i10) {
        this(inputStream, i10, new byte[11][]);
    }

    public f0(InputStream inputStream, int i10, byte[][] bArr) {
        this.f34986a = inputStream;
        this.f34987b = i10;
        this.f34988c = bArr;
    }

    public f0(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }
}
