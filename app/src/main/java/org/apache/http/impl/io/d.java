package org.apache.http.impl.io;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d implements ef.i, ef.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f34856k = {Ascii.CR, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f34857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteArrayBuffer f34858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Charset f34859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f34862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CodingErrorAction f34863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CodingErrorAction f34864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharsetEncoder f34865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ByteBuffer f34866j;

    public d(OutputStream outputStream, int i10, Charset charset, int i11, CodingErrorAction codingErrorAction, CodingErrorAction codingErrorAction2) {
        jf.a.notNull(outputStream, "Input stream");
        jf.a.notNegative(i10, "Buffer size");
        this.f34857a = outputStream;
        this.f34858b = new ByteArrayBuffer(i10);
        charset = charset == null ? org.apache.http.b.ASCII : charset;
        this.f34859c = charset;
        this.f34860d = charset.equals(org.apache.http.b.ASCII);
        this.f34865i = null;
        this.f34861e = i11 < 0 ? 512 : i11;
        this.f34862f = createTransportMetrics();
        this.f34863g = codingErrorAction == null ? CodingErrorAction.REPORT : codingErrorAction;
        this.f34864h = codingErrorAction2 == null ? CodingErrorAction.REPORT : codingErrorAction2;
    }

    public final void a(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f34866j.flip();
        while (this.f34866j.hasRemaining()) {
            write(this.f34866j.get());
        }
        this.f34866j.compact();
    }

    @Override // ef.a
    public int available() {
        return capacity() - length();
    }

    public final void b(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.f34865i == null) {
                CharsetEncoder charsetEncoderNewEncoder = this.f34859c.newEncoder();
                this.f34865i = charsetEncoderNewEncoder;
                charsetEncoderNewEncoder.onMalformedInput(this.f34863g);
                this.f34865i.onUnmappableCharacter(this.f34864h);
            }
            if (this.f34866j == null) {
                this.f34866j = ByteBuffer.allocate(1024);
            }
            this.f34865i.reset();
            while (charBuffer.hasRemaining()) {
                a(this.f34865i.encode(charBuffer, this.f34866j, true));
            }
            a(this.f34865i.flush(this.f34866j));
            this.f34866j.clear();
        }
    }

    @Override // ef.a
    public int capacity() {
        return this.f34858b.capacity();
    }

    public o createTransportMetrics() {
        return new o();
    }

    @Override // ef.i
    public void flush() throws IOException {
        flushBuffer();
        this.f34857a.flush();
    }

    public void flushBuffer() throws IOException {
        int length = this.f34858b.length();
        if (length > 0) {
            this.f34857a.write(this.f34858b.buffer(), 0, length);
            this.f34858b.clear();
            this.f34862f.incrementBytesTransferred(length);
        }
    }

    @Override // ef.i
    public ef.g getMetrics() {
        return this.f34862f;
    }

    public void init(OutputStream outputStream, int i10, ff.d dVar) {
        jf.a.notNull(outputStream, "Input stream");
        jf.a.notNegative(i10, "Buffer size");
        jf.a.notNull(dVar, "HTTP parameters");
        this.f34857a = outputStream;
        this.f34858b = new ByteArrayBuffer(i10);
        String str = (String) dVar.getParameter("http.protocol.element-charset");
        Charset charsetForName = str != null ? Charset.forName(str) : org.apache.http.b.ASCII;
        this.f34859c = charsetForName;
        this.f34860d = charsetForName.equals(org.apache.http.b.ASCII);
        this.f34865i = null;
        this.f34861e = dVar.getIntParameter("http.connection.min-chunk-limit", 512);
        this.f34862f = createTransportMetrics();
        CodingErrorAction codingErrorAction = (CodingErrorAction) dVar.getParameter("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.f34863g = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) dVar.getParameter("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.f34864h = codingErrorAction2;
    }

    @Override // ef.a
    public int length() {
        return this.f34858b.length();
    }

    @Override // ef.i
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (bArr == null) {
            return;
        }
        if (i11 > this.f34861e || i11 > this.f34858b.capacity()) {
            flushBuffer();
            this.f34857a.write(bArr, i10, i11);
            this.f34862f.incrementBytesTransferred(i11);
        } else {
            if (i11 > this.f34858b.capacity() - this.f34858b.length()) {
                flushBuffer();
            }
            this.f34858b.append(bArr, i10, i11);
        }
    }

    @Override // ef.i
    public void writeLine(String str) throws IOException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            if (this.f34860d) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    write(str.charAt(i10));
                }
            } else {
                b(CharBuffer.wrap(str));
            }
        }
        write(f34856k);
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
        if (this.f34860d) {
            int length = charArrayBuffer.length();
            while (length > 0) {
                int iMin = Math.min(this.f34858b.capacity() - this.f34858b.length(), length);
                if (iMin > 0) {
                    this.f34858b.append(charArrayBuffer, i10, iMin);
                }
                if (this.f34858b.isFull()) {
                    flushBuffer();
                }
                i10 += iMin;
                length -= iMin;
            }
        } else {
            b(CharBuffer.wrap(charArrayBuffer.buffer(), 0, charArrayBuffer.length()));
        }
        write(f34856k);
    }

    @Override // ef.i
    public void write(int i10) throws IOException {
        if (this.f34858b.isFull()) {
            flushBuffer();
        }
        this.f34858b.append(i10);
    }

    public d() {
    }
}
