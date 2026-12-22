package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class q2 extends v2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f35057d = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35059c;

    public q2(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 <= 0) {
            if (i10 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            setParentEofDetect(true);
        }
        this.f35058b = i10;
        this.f35059c = i10;
    }

    public int e() {
        return this.f35059c;
    }

    public void f(byte[] bArr) throws IOException {
        int i10 = this.f35059c;
        if (i10 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i10 == 0) {
            return;
        }
        int iD = d();
        int i11 = this.f35059c;
        if (i11 >= iD) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f35059c + " >= " + iD);
        }
        int fully = i11 - oi.a.readFully(this._in, bArr, 0, bArr.length);
        this.f35059c = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return;
        }
        throw new EOFException("DEF length " + this.f35058b + " object truncated by " + this.f35059c);
    }

    public byte[] g() throws IOException {
        if (this.f35059c == 0) {
            return f35057d;
        }
        int iD = d();
        int i10 = this.f35059c;
        if (i10 >= iD) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f35059c + " >= " + iD);
        }
        byte[] bArr = new byte[i10];
        int fully = i10 - oi.a.readFully(this._in, bArr, 0, i10);
        this.f35059c = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f35058b + " object truncated by " + this.f35059c);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f35059c == 0) {
            return -1;
        }
        int i10 = this._in.read();
        if (i10 >= 0) {
            int i11 = this.f35059c - 1;
            this.f35059c = i11;
            if (i11 == 0) {
                setParentEofDetect(true);
            }
            return i10;
        }
        throw new EOFException("DEF length " + this.f35058b + " object truncated by " + this.f35059c);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f35059c;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this._in.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.f35059c - i13;
            this.f35059c = i14;
            if (i14 == 0) {
                setParentEofDetect(true);
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.f35058b + " object truncated by " + this.f35059c);
    }
}
