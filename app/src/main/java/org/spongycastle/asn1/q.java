package org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f36631a;

    public class a extends q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f36632b;

        public a(OutputStream outputStream) {
            super(outputStream);
            this.f36632b = true;
        }

        @Override // org.spongycastle.asn1.q
        public void write(int i10) throws IOException {
            if (this.f36632b) {
                this.f36632b = false;
            } else {
                super.write(i10);
            }
        }
    }

    public q(OutputStream outputStream) {
        this.f36631a = outputStream;
    }

    public q a() {
        return new b1(this.f36631a);
    }

    public q b() {
        return new p1(this.f36631a);
    }

    public void c(byte[] bArr) {
        this.f36631a.write(bArr);
    }

    public void close() throws IOException {
        this.f36631a.close();
    }

    public void d(byte[] bArr, int i10, int i11) throws IOException {
        this.f36631a.write(bArr, i10, i11);
    }

    public void e(int i10, int i11, byte[] bArr) throws IOException {
        i(i10, i11);
        h(bArr.length);
        c(bArr);
    }

    public void f(int i10, byte[] bArr) {
        write(i10);
        h(bArr.length);
        c(bArr);
    }

    public void flush() throws IOException {
        this.f36631a.flush();
    }

    public void g(r rVar) throws IOException {
        if (rVar == null) {
            throw new IOException("null object detected");
        }
        rVar.encode(new a(this.f36631a));
    }

    public void h(int i10) {
        if (i10 <= 127) {
            write((byte) i10);
            return;
        }
        int i11 = i10;
        int i12 = 1;
        while (true) {
            i11 >>>= 8;
            if (i11 == 0) {
                break;
            } else {
                i12++;
            }
        }
        write((byte) (i12 | 128));
        for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
            write((byte) (i10 >> i13));
        }
    }

    public void i(int i10, int i11) throws IOException {
        if (i11 < 31) {
            write(i10 | i11);
            return;
        }
        write(i10 | 31);
        if (i11 < 128) {
            write(i11);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 4;
        bArr[4] = (byte) (i11 & 127);
        do {
            i11 >>= 7;
            i12--;
            bArr[i12] = (byte) ((i11 & 127) | 128);
        } while (i11 > 127);
        d(bArr, i12, 5 - i12);
    }

    public void write(int i10) {
        this.f36631a.write(i10);
    }

    public void writeNull() throws IOException {
        this.f36631a.write(5);
        this.f36631a.write(0);
    }

    public void writeObject(f fVar) throws IOException {
        if (fVar == null) {
            throw new IOException("null object detected");
        }
        fVar.toASN1Primitive().encode(this);
    }
}
