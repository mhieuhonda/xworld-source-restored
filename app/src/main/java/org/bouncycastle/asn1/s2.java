package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class s2 extends v2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35067e;

    public s2(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.f35066d = false;
        this.f35067e = true;
        this.f35064b = inputStream.read();
        int i11 = inputStream.read();
        this.f35065c = i11;
        if (i11 < 0) {
            throw new EOFException();
        }
        e();
    }

    public final boolean e() {
        if (!this.f35066d && this.f35067e && this.f35064b == 0 && this.f35065c == 0) {
            this.f35066d = true;
            setParentEofDetect(true);
        }
        return this.f35066d;
    }

    public void f(boolean z10) {
        this.f35067e = z10;
        e();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (e()) {
            return -1;
        }
        int i10 = this._in.read();
        if (i10 < 0) {
            throw new EOFException();
        }
        int i11 = this.f35064b;
        this.f35064b = this.f35065c;
        this.f35065c = i10;
        return i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f35067e || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f35066d) {
            return -1;
        }
        int i12 = this._in.read(bArr, i10 + 2, i11 - 2);
        if (i12 < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.f35064b;
        bArr[i10 + 1] = (byte) this.f35065c;
        this.f35064b = this._in.read();
        int i13 = this._in.read();
        this.f35065c = i13;
        if (i13 >= 0) {
            return i12 + 2;
        }
        throw new EOFException();
    }
}
