package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;

/* JADX INFO: loaded from: classes7.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34882b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34883c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ef.h f34884d;

    public g(ef.h hVar, long j10) {
        this.f34884d = null;
        this.f34884d = (ef.h) jf.a.notNull(hVar, "Session input buffer");
        this.f34881a = jf.a.notNegative(j10, "Content length");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        ef.h hVar = this.f34884d;
        if (hVar instanceof ef.a) {
            return Math.min(((ef.a) hVar).length(), (int) (this.f34881a - this.f34882b));
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34883c) {
            return;
        }
        try {
            if (this.f34882b < this.f34881a) {
                do {
                } while (read(new byte[2048]) >= 0);
            }
        } finally {
            this.f34883c = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f34883c) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.f34882b >= this.f34881a) {
            return -1;
        }
        int i10 = this.f34884d.read();
        if (i10 != -1) {
            this.f34882b++;
            return i10;
        }
        if (this.f34882b >= this.f34881a) {
            return i10;
        }
        throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: %,d; received: %,d)", Long.valueOf(this.f34881a), Long.valueOf(this.f34882b));
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        int i10;
        if (j10 <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[2048];
        long jMin = Math.min(j10, this.f34881a - this.f34882b);
        long j11 = 0;
        while (jMin > 0 && (i10 = read(bArr, 0, (int) Math.min(2048L, jMin))) != -1) {
            long j12 = i10;
            j11 += j12;
            jMin -= j12;
        }
        return j11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f34883c) {
            long j10 = this.f34882b;
            long j11 = this.f34881a;
            if (j10 >= j11) {
                return -1;
            }
            if (((long) i11) + j10 > j11) {
                i11 = (int) (j11 - j10);
            }
            int i12 = this.f34884d.read(bArr, i10, i11);
            if (i12 == -1 && this.f34882b < this.f34881a) {
                throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: %,d; received: %,d)", Long.valueOf(this.f34881a), Long.valueOf(this.f34882b));
            }
            if (i12 > 0) {
                this.f34882b += (long) i12;
            }
            return i12;
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
