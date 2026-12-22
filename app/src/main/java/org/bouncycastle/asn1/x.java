package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f35094a;

    public x(OutputStream outputStream) {
        this.f35094a = outputStream;
    }

    public static x create(OutputStream outputStream) {
        return new x(outputStream);
    }

    public static int d(int i10) {
        if (i10 < 128) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 8;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public static int e(boolean z10, int i10) {
        return (z10 ? 1 : 0) + d(i10) + i10;
    }

    public static int f(int i10) {
        if (i10 < 31) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 7;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public void a() {
    }

    public u1 b() {
        return new u1(this.f35094a);
    }

    public j2 c() {
        return new j2(this.f35094a);
    }

    public void close() throws IOException {
        this.f35094a.close();
    }

    public void flush() throws IOException {
        this.f35094a.flush();
    }

    public final void g(int i10) throws IOException {
        this.f35094a.write(i10);
    }

    public final void h(byte[] bArr, int i10, int i11) throws IOException {
        this.f35094a.write(bArr, i10, i11);
    }

    public final void i(int i10) throws IOException {
        if (i10 < 128) {
            g(i10);
            return;
        }
        int i11 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i12 = i11 - 1;
            bArr[i12] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                int i13 = i11 - 2;
                bArr[i13] = (byte) ((5 - i12) | 128);
                h(bArr, i13, 6 - i12);
                return;
            }
            i11 = i12;
        }
    }

    public void j(f[] fVarArr) {
        for (f fVar : fVarArr) {
            fVar.toASN1Primitive().c(this, true);
        }
    }

    public final void k(boolean z10, int i10, byte b10) throws IOException {
        q(z10, i10);
        i(1);
        g(b10);
    }

    public final void l(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12) throws IOException {
        q(z10, i10);
        i(i12 + 1);
        g(b10);
        h(bArr, i11, i12);
    }

    public final void m(boolean z10, int i10, byte[] bArr) {
        q(z10, i10);
        i(bArr.length);
        h(bArr, 0, bArr.length);
    }

    public final void n(boolean z10, int i10, byte[] bArr, int i11, int i12) throws IOException {
        q(z10, i10);
        i(i12);
        h(bArr, i11, i12);
    }

    public final void o(boolean z10, int i10, byte[] bArr, int i11, int i12, byte b10) throws IOException {
        q(z10, i10);
        i(i12 + 1);
        h(bArr, i11, i12);
        g(b10);
    }

    public final void p(boolean z10, int i10, f[] fVarArr) throws IOException {
        q(z10, i10);
        g(128);
        j(fVarArr);
        g(0);
        g(0);
    }

    public final void q(boolean z10, int i10) throws IOException {
        if (z10) {
            g(i10);
        }
    }

    public final void r(boolean z10, int i10, int i11) throws IOException {
        if (z10) {
            if (i11 < 31) {
                g(i10 | i11);
                return;
            }
            byte[] bArr = new byte[6];
            int i12 = 5;
            bArr[5] = (byte) (i11 & 127);
            while (i11 > 127) {
                i11 >>>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & 127) | 128);
            }
            int i13 = i12 - 1;
            bArr[i13] = (byte) (31 | i10);
            h(bArr, i13, 6 - i13);
        }
    }

    public void s(y yVar, boolean z10) {
        yVar.c(this, z10);
    }

    public void t(y[] yVarArr) {
        for (y yVar : yVarArr) {
            yVar.c(this, true);
        }
    }

    public final void writeObject(f fVar) throws IOException {
        if (fVar == null) {
            throw new IOException("null object detected");
        }
        s(fVar.toASN1Primitive(), true);
        a();
    }

    public static x create(OutputStream outputStream, String str) {
        return str.equals("DER") ? new u1(outputStream) : str.equals("DL") ? new j2(outputStream) : new x(outputStream);
    }

    public final void writeObject(y yVar) throws IOException {
        if (yVar == null) {
            throw new IOException("null object detected");
        }
        s(yVar, true);
        a();
    }
}
