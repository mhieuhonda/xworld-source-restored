package org.spongycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f36664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f36666c;

    public w(InputStream inputStream) {
        this(inputStream, a2.c(inputStream));
    }

    public f a(boolean z10, int i10) throws IOException {
        InputStream inputStream = this.f36664a;
        if (inputStream instanceof v1) {
            if (z10) {
                return b(i10);
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        if (z10) {
            if (i10 == 4) {
                return new f0(this);
            }
            if (i10 == 16) {
                return new e1(this);
            }
            if (i10 == 17) {
                return new g1(this);
            }
        } else {
            if (i10 == 4) {
                return new a1((t1) inputStream);
            }
            if (i10 == 16) {
                throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (i10 == 17) {
                throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
        }
        throw new ASN1Exception("implicit tagging not implemented");
    }

    public f b(int i10) throws ASN1Exception {
        if (i10 == 4) {
            return new f0(this);
        }
        if (i10 == 8) {
            return new r0(this);
        }
        if (i10 == 16) {
            return new h0(this);
        }
        if (i10 == 17) {
            return new j0(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    public r c(boolean z10, int i10) throws IOException {
        if (!z10) {
            return new i1(false, i10, new z0(((t1) this.f36664a).e()));
        }
        g gVarD = d();
        return this.f36664a instanceof v1 ? gVarD.size() == 1 ? new k0(true, i10, gVarD.get(0)) : new k0(false, i10, d0.a(gVarD)) : gVarD.size() == 1 ? new i1(true, i10, gVarD.get(0)) : new i1(false, i10, s0.a(gVarD));
    }

    public g d() throws IOException {
        g gVar = new g();
        while (true) {
            f object = readObject();
            if (object == null) {
                return gVar;
            }
            if (object instanceof u1) {
                gVar.add(((u1) object).getLoadedObject());
            } else {
                gVar.add(object.toASN1Primitive());
            }
        }
    }

    public final void e(boolean z10) {
        InputStream inputStream = this.f36664a;
        if (inputStream instanceof v1) {
            ((v1) inputStream).f(z10);
        }
    }

    public f readObject() throws IOException {
        int i10 = this.f36664a.read();
        if (i10 == -1) {
            return null;
        }
        e(false);
        int iJ = j.j(this.f36664a, i10);
        boolean z10 = (i10 & 32) != 0;
        int i11 = j.i(this.f36664a, this.f36665b);
        if (i11 < 0) {
            if (!z10) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            w wVar = new w(new v1(this.f36664a, this.f36665b), this.f36665b);
            return (i10 & 64) != 0 ? new c0(iJ, wVar) : (i10 & 128) != 0 ? new l0(true, iJ, wVar) : wVar.b(iJ);
        }
        t1 t1Var = new t1(this.f36664a, i11);
        if ((i10 & 64) != 0) {
            return new n0(z10, iJ, t1Var.e());
        }
        if ((i10 & 128) != 0) {
            return new l0(z10, iJ, new w(t1Var));
        }
        if (!z10) {
            if (iJ == 4) {
                return new a1(t1Var);
            }
            try {
                return j.e(iJ, t1Var, this.f36666c);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        if (iJ == 4) {
            return new f0(new w(t1Var));
        }
        if (iJ == 8) {
            return new r0(new w(t1Var));
        }
        if (iJ == 16) {
            return new e1(new w(t1Var));
        }
        if (iJ == 17) {
            return new g1(new w(t1Var));
        }
        throw new IOException("unknown tag " + iJ + " encountered");
    }

    public w(InputStream inputStream, int i10) {
        this.f36664a = inputStream;
        this.f36665b = i10;
        this.f36666c = new byte[11][];
    }

    public w(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }
}
