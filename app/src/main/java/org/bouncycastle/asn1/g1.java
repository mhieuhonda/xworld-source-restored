package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class g1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f34999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35000b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f35001c;

    public g1(f0 f0Var) {
        this.f34999a = f0Var;
    }

    public final w d() throws IOException {
        f object = this.f34999a.readObject();
        if (object == null) {
            return null;
        }
        if (object instanceof w) {
            return (w) object;
        }
        throw new IOException("unknown object encountered: " + object.getClass());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        w wVarD;
        if (this.f35001c == null) {
            if (!this.f35000b || (wVarD = d()) == null) {
                return -1;
            }
            this.f35000b = false;
            this.f35001c = wVarD.getOctetStream();
        }
        while (true) {
            int i10 = this.f35001c.read();
            if (i10 >= 0) {
                return i10;
            }
            w wVarD2 = d();
            if (wVarD2 == null) {
                this.f35001c = null;
                return -1;
            }
            this.f35001c = wVarD2.getOctetStream();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        w wVarD;
        int i12 = 0;
        if (this.f35001c == null) {
            if (!this.f35000b || (wVarD = d()) == null) {
                return -1;
            }
            this.f35000b = false;
            this.f35001c = wVarD.getOctetStream();
        }
        while (true) {
            int i13 = this.f35001c.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                w wVarD2 = d();
                if (wVarD2 == null) {
                    this.f35001c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f35001c = wVarD2.getOctetStream();
            }
        }
    }
}
