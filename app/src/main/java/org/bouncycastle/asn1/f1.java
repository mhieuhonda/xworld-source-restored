package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f34989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34991c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34992d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f34993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InputStream f34994f;

    public f1(f0 f0Var, boolean z10) {
        this.f34989a = f0Var;
        this.f34990b = z10;
    }

    public final c d() throws IOException {
        f object = this.f34989a.readObject();
        if (object == null) {
            if (!this.f34990b || this.f34992d == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f34992d);
        }
        if (object instanceof c) {
            if (this.f34992d == 0) {
                return (c) object;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + object.getClass());
    }

    public int e() {
        return this.f34992d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f34994f == null) {
            if (!this.f34991c) {
                return -1;
            }
            c cVarD = d();
            this.f34993e = cVarD;
            if (cVarD == null) {
                return -1;
            }
            this.f34991c = false;
            this.f34994f = cVarD.getBitStream();
        }
        while (true) {
            int i10 = this.f34994f.read();
            if (i10 >= 0) {
                return i10;
            }
            this.f34992d = this.f34993e.getPadBits();
            c cVarD2 = d();
            this.f34993e = cVarD2;
            if (cVarD2 == null) {
                this.f34994f = null;
                return -1;
            }
            this.f34994f = cVarD2.getBitStream();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        if (this.f34994f == null) {
            if (!this.f34991c) {
                return -1;
            }
            c cVarD = d();
            this.f34993e = cVarD;
            if (cVarD == null) {
                return -1;
            }
            this.f34991c = false;
            this.f34994f = cVarD.getBitStream();
        }
        while (true) {
            int i13 = this.f34994f.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                this.f34992d = this.f34993e.getPadBits();
                c cVarD2 = d();
                this.f34993e = cVarD2;
                if (cVarD2 == null) {
                    this.f34994f = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f34994f = cVarD2.getBitStream();
            }
        }
    }
}
