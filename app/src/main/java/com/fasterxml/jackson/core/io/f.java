package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f17921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputStream f17922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f17923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17925e;

    public f(d dVar, InputStream inputStream, byte[] bArr, int i10, int i11) {
        this.f17921a = dVar;
        this.f17922b = inputStream;
        this.f17923c = bArr;
        this.f17924d = i10;
        this.f17925e = i11;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f17923c != null ? this.f17925e - this.f17924d : this.f17922b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        d();
        this.f17922b.close();
    }

    public final void d() {
        byte[] bArr = this.f17923c;
        if (bArr != null) {
            this.f17923c = null;
            d dVar = this.f17921a;
            if (dVar != null) {
                dVar.releaseReadIOBuffer(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        if (this.f17923c == null) {
            this.f17922b.mark(i10);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f17923c == null && this.f17922b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f17923c;
        if (bArr == null) {
            return this.f17922b.read();
        }
        int i10 = this.f17924d;
        int i11 = i10 + 1;
        this.f17924d = i11;
        int i12 = bArr[i10] & 255;
        if (i11 >= this.f17925e) {
            d();
        }
        return i12;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f17923c == null) {
            this.f17922b.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        long j11;
        if (this.f17923c != null) {
            int i10 = this.f17925e;
            int i11 = this.f17924d;
            j11 = i10 - i11;
            if (j11 > j10) {
                this.f17924d = i11 + ((int) j10);
                return j10;
            }
            d();
            j10 -= j11;
        } else {
            j11 = 0;
        }
        return j10 > 0 ? j11 + this.f17922b.skip(j10) : j11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = this.f17923c;
        if (bArr2 != null) {
            int i12 = this.f17925e;
            int i13 = this.f17924d;
            int i14 = i12 - i13;
            if (i11 > i14) {
                i11 = i14;
            }
            System.arraycopy(bArr2, i13, bArr, i10, i11);
            int i15 = this.f17924d + i11;
            this.f17924d = i15;
            if (i15 >= this.f17925e) {
                d();
            }
            return i11;
        }
        return this.f17922b.read(bArr, i10, i11);
    }
}
