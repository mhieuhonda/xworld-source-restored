package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;
import org.apache.http.HttpException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.TruncatedChunkException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.h f34867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharArrayBuffer f34868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ve.c f34869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f34872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public org.apache.http.d[] f34875i;

    public e(ef.h hVar, ve.c cVar) {
        this.f34873g = false;
        this.f34874h = false;
        this.f34875i = new org.apache.http.d[0];
        this.f34867a = (ef.h) jf.a.notNull(hVar, "Session input buffer");
        this.f34872f = 0L;
        this.f34868b = new CharArrayBuffer(16);
        this.f34869c = cVar == null ? ve.c.DEFAULT : cVar;
        this.f34870d = 1;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.f34867a instanceof ef.a) {
            return (int) Math.min(((ef.a) r0).length(), this.f34871e - this.f34872f);
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34874h) {
            return;
        }
        try {
            if (!this.f34873g && this.f34870d != Integer.MAX_VALUE) {
                do {
                } while (read(new byte[2048]) >= 0);
            }
        } finally {
            this.f34873g = true;
            this.f34874h = true;
        }
    }

    public final long d() throws MalformedChunkCodingException, ConnectionClosedException {
        int i10 = this.f34870d;
        if (i10 != 1) {
            if (i10 != 3) {
                throw new IllegalStateException("Inconsistent codec state");
            }
            this.f34868b.clear();
            if (this.f34867a.readLine(this.f34868b) == -1) {
                throw new MalformedChunkCodingException("CRLF expected at end of chunk");
            }
            if (!this.f34868b.isEmpty()) {
                throw new MalformedChunkCodingException("Unexpected content at the end of chunk");
            }
            this.f34870d = 1;
        }
        this.f34868b.clear();
        if (this.f34867a.readLine(this.f34868b) == -1) {
            throw new ConnectionClosedException("Premature end of chunk coded message body: closing chunk expected");
        }
        int iIndexOf = this.f34868b.indexOf(59);
        if (iIndexOf < 0) {
            iIndexOf = this.f34868b.length();
        }
        String strSubstringTrimmed = this.f34868b.substringTrimmed(0, iIndexOf);
        try {
            return Long.parseLong(strSubstringTrimmed, 16);
        } catch (NumberFormatException unused) {
            throw new MalformedChunkCodingException("Bad chunk header: " + strSubstringTrimmed);
        }
    }

    public final void e() throws MalformedChunkCodingException, ConnectionClosedException {
        if (this.f34870d == Integer.MAX_VALUE) {
            throw new MalformedChunkCodingException("Corrupt data stream");
        }
        try {
            long jD = d();
            this.f34871e = jD;
            if (jD < 0) {
                throw new MalformedChunkCodingException("Negative chunk size");
            }
            this.f34870d = 2;
            this.f34872f = 0L;
            if (jD == 0) {
                this.f34873g = true;
                f();
            }
        } catch (MalformedChunkCodingException e10) {
            this.f34870d = Integer.MAX_VALUE;
            throw e10;
        }
    }

    public final void f() throws MalformedChunkCodingException {
        try {
            this.f34875i = a.parseHeaders(this.f34867a, this.f34869c.getMaxHeaderCount(), this.f34869c.getMaxLineLength(), null);
        } catch (HttpException e10) {
            MalformedChunkCodingException malformedChunkCodingException = new MalformedChunkCodingException("Invalid footer: " + e10.getMessage());
            malformedChunkCodingException.initCause(e10);
            throw malformedChunkCodingException;
        }
    }

    public org.apache.http.d[] getFooters() {
        return (org.apache.http.d[]) this.f34875i.clone();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f34874h) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.f34873g) {
            return -1;
        }
        if (this.f34870d != 2) {
            e();
            if (this.f34873g) {
                return -1;
            }
        }
        int i10 = this.f34867a.read();
        if (i10 != -1) {
            long j10 = this.f34872f + 1;
            this.f34872f = j10;
            if (j10 >= this.f34871e) {
                this.f34870d = 3;
            }
        }
        return i10;
    }

    public e(ef.h hVar) {
        this(hVar, null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f34874h) {
            if (this.f34873g) {
                return -1;
            }
            if (this.f34870d != 2) {
                e();
                if (this.f34873g) {
                    return -1;
                }
            }
            int i12 = this.f34867a.read(bArr, i10, (int) Math.min(i11, this.f34871e - this.f34872f));
            if (i12 != -1) {
                long j10 = this.f34872f + ((long) i12);
                this.f34872f = j10;
                if (j10 >= this.f34871e) {
                    this.f34870d = 3;
                }
                return i12;
            }
            this.f34873g = true;
            throw new TruncatedChunkException("Truncated chunk (expected size: %,d; actual size: %,d)", Long.valueOf(this.f34871e), Long.valueOf(this.f34872f));
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
