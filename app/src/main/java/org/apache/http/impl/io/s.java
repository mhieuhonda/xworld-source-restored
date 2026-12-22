package org.apache.http.impl.io;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class s implements ef.i, ef.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f34909g = {Ascii.CR, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f34910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteArrayBuffer f34911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharsetEncoder f34913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OutputStream f34914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f34915f;

    public s(o oVar, int i10, int i11, CharsetEncoder charsetEncoder) {
        jf.a.positive(i10, "Buffer size");
        jf.a.notNull(oVar, "HTTP transport metrcis");
        this.f34910a = oVar;
        this.f34911b = new ByteArrayBuffer(i10);
        this.f34912c = i11 < 0 ? 0 : i11;
        this.f34913d = charsetEncoder;
    }

    private void a() throws IOException {
        int length = this.f34911b.length();
        if (length > 0) {
            d(this.f34911b.buffer(), 0, length);
            this.f34911b.clear();
            this.f34910a.incrementBytesTransferred(length);
        }
    }

    private void c(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f34915f.flip();
        while (this.f34915f.hasRemaining()) {
            write(this.f34915f.get());
        }
        this.f34915f.compact();
    }

    private void e(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.f34915f == null) {
                this.f34915f = ByteBuffer.allocate(1024);
            }
            this.f34913d.reset();
            while (charBuffer.hasRemaining()) {
                c(this.f34913d.encode(charBuffer, this.f34915f, true));
            }
            c(this.f34913d.flush(this.f34915f));
            this.f34915f.clear();
        }
    }

    @Override // ef.a
    public int available() {
        return capacity() - length();
    }

    public final void b() throws IOException {
        OutputStream outputStream = this.f34914e;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public void bind(OutputStream outputStream) {
        this.f34914e = outputStream;
    }

    @Override // ef.a
    public int capacity() {
        return this.f34911b.capacity();
    }

    public final void d(byte[] bArr, int i10, int i11) throws IOException {
        jf.b.notNull(this.f34914e, "Output stream");
        this.f34914e.write(bArr, i10, i11);
    }

    @Override // ef.i
    public void flush() throws IOException {
        a();
        b();
    }

    @Override // ef.i
    public ef.g getMetrics() {
        return this.f34910a;
    }

    public boolean isBound() {
        return this.f34914e != null;
    }

    @Override // ef.a
    public int length() {
        return this.f34911b.length();
    }

    @Override // ef.i
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (bArr == null) {
            return;
        }
        if (i11 > this.f34912c || i11 > this.f34911b.capacity()) {
            a();
            d(bArr, i10, i11);
            this.f34910a.incrementBytesTransferred(i11);
        } else {
            if (i11 > this.f34911b.capacity() - this.f34911b.length()) {
                a();
            }
            this.f34911b.append(bArr, i10, i11);
        }
    }

    @Override // ef.i
    public void writeLine(String str) throws IOException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            if (this.f34913d == null) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    write(str.charAt(i10));
                }
            } else {
                e(CharBuffer.wrap(str));
            }
        }
        write(f34909g);
    }

    public s(o oVar, int i10) {
        this(oVar, i10, i10, null);
    }

    @Override // ef.i
    public void write(byte[] bArr) throws IOException {
        if (bArr == null) {
            return;
        }
        write(bArr, 0, bArr.length);
    }

    @Override // ef.i
    public void writeLine(CharArrayBuffer charArrayBuffer) throws IOException {
        if (charArrayBuffer == null) {
            return;
        }
        int i10 = 0;
        if (this.f34913d == null) {
            int length = charArrayBuffer.length();
            while (length > 0) {
                int iMin = Math.min(this.f34911b.capacity() - this.f34911b.length(), length);
                if (iMin > 0) {
                    this.f34911b.append(charArrayBuffer, i10, iMin);
                }
                if (this.f34911b.isFull()) {
                    a();
                }
                i10 += iMin;
                length -= iMin;
            }
        } else {
            e(CharBuffer.wrap(charArrayBuffer.buffer(), 0, charArrayBuffer.length()));
        }
        write(f34909g);
    }

    @Override // ef.i
    public void write(int i10) throws IOException {
        if (this.f34912c > 0) {
            if (this.f34911b.isFull()) {
                a();
            }
            this.f34911b.append(i10);
        } else {
            a();
            this.f34914e.write(i10);
        }
    }
}
