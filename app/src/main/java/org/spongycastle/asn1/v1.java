package org.spongycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class v1 extends y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36663e;

    public v1(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.f36662d = false;
        this.f36663e = true;
        this.f36660b = inputStream.read();
        int i11 = inputStream.read();
        this.f36661c = i11;
        if (i11 < 0) {
            throw new EOFException();
        }
        e();
    }

    public final boolean e() {
        if (!this.f36662d && this.f36663e && this.f36660b == 0 && this.f36661c == 0) {
            this.f36662d = true;
            setParentEofDetect(true);
        }
        return this.f36662d;
    }

    public void f(boolean z10) {
        this.f36663e = z10;
        e();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f36663e || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f36662d) {
            return -1;
        }
        int i12 = this._in.read(bArr, i10 + 2, i11 - 2);
        if (i12 < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.f36660b;
        bArr[i10 + 1] = (byte) this.f36661c;
        this.f36660b = this._in.read();
        int i13 = this._in.read();
        this.f36661c = i13;
        if (i13 >= 0) {
            return i12 + 2;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (e()) {
            return -1;
        }
        int i10 = this._in.read();
        if (i10 >= 0) {
            int i11 = this.f36660b;
            this.f36660b = this.f36661c;
            this.f36661c = i10;
            return i11;
        }
        throw new EOFException();
    }
}
