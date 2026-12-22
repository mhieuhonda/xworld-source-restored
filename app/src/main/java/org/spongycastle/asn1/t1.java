package org.spongycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class t1 extends y1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f36650d = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36652c;

    public t1(InputStream inputStream, int i10) {
        super(inputStream, i10);
        if (i10 < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.f36651b = i10;
        this.f36652c = i10;
        if (i10 == 0) {
            setParentEofDetect(true);
        }
    }

    @Override // org.spongycastle.asn1.y1
    public int d() {
        return this.f36652c;
    }

    public byte[] e() throws EOFException {
        int i10 = this.f36652c;
        if (i10 == 0) {
            return f36650d;
        }
        byte[] bArr = new byte[i10];
        int fully = i10 - jm.a.readFully(this._in, bArr);
        this.f36652c = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f36651b + " object truncated by " + this.f36652c);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f36652c == 0) {
            return -1;
        }
        int i10 = this._in.read();
        if (i10 >= 0) {
            int i11 = this.f36652c - 1;
            this.f36652c = i11;
            if (i11 == 0) {
                setParentEofDetect(true);
            }
            return i10;
        }
        throw new EOFException("DEF length " + this.f36651b + " object truncated by " + this.f36652c);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f36652c;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this._in.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.f36652c - i13;
            this.f36652c = i14;
            if (i14 == 0) {
                setParentEofDetect(true);
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.f36651b + " object truncated by " + this.f36652c);
    }
}
