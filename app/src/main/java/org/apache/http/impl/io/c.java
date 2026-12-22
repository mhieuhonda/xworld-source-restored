package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements ef.h, ef.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f34842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f34843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteArrayBuffer f34844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Charset f34845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f34849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CodingErrorAction f34850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CodingErrorAction f34851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f34852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharsetDecoder f34854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharBuffer f34855n;

    public final int a(CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) {
        int iB = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f34854m == null) {
            CharsetDecoder charsetDecoderNewDecoder = this.f34845d.newDecoder();
            this.f34854m = charsetDecoderNewDecoder;
            charsetDecoderNewDecoder.onMalformedInput(this.f34850i);
            this.f34854m.onUnmappableCharacter(this.f34851j);
        }
        if (this.f34855n == null) {
            this.f34855n = CharBuffer.allocate(1024);
        }
        this.f34854m.reset();
        while (byteBuffer.hasRemaining()) {
            iB += b(this.f34854m.decode(byteBuffer, this.f34855n, true), charArrayBuffer, byteBuffer);
        }
        int iB2 = iB + b(this.f34854m.flush(this.f34855n), charArrayBuffer, byteBuffer);
        this.f34855n.clear();
        return iB2;
    }

    @Override // ef.a
    public int available() {
        return capacity() - length();
    }

    public final int b(CoderResult coderResult, CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws CharacterCodingException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f34855n.flip();
        int iRemaining = this.f34855n.remaining();
        while (this.f34855n.hasRemaining()) {
            charArrayBuffer.append(this.f34855n.get());
        }
        this.f34855n.compact();
        return iRemaining;
    }

    public final int c(CharArrayBuffer charArrayBuffer) {
        int length = this.f34844c.length();
        if (length > 0) {
            if (this.f34844c.byteAt(length - 1) == 10) {
                length--;
            }
            if (length > 0 && this.f34844c.byteAt(length - 1) == 13) {
                length--;
            }
        }
        if (this.f34846e) {
            charArrayBuffer.append(this.f34844c, 0, length);
        } else {
            length = a(charArrayBuffer, ByteBuffer.wrap(this.f34844c.buffer(), 0, length));
        }
        this.f34844c.clear();
        return length;
    }

    @Override // ef.a
    public int capacity() {
        return this.f34843b.length;
    }

    public o createTransportMetrics() {
        return new o();
    }

    public final int d(CharArrayBuffer charArrayBuffer, int i10) {
        int i11 = this.f34852k;
        this.f34852k = i10 + 1;
        if (i10 > i11 && this.f34843b[i10 - 1] == 13) {
            i10--;
        }
        int i12 = i10 - i11;
        if (!this.f34846e) {
            return a(charArrayBuffer, ByteBuffer.wrap(this.f34843b, i11, i12));
        }
        charArrayBuffer.append(this.f34843b, i11, i12);
        return i12;
    }

    public final int e() {
        for (int i10 = this.f34852k; i10 < this.f34853l; i10++) {
            if (this.f34843b[i10] == 10) {
                return i10;
            }
        }
        return -1;
    }

    public int fillBuffer() throws IOException {
        int i10 = this.f34852k;
        if (i10 > 0) {
            int i11 = this.f34853l - i10;
            if (i11 > 0) {
                byte[] bArr = this.f34843b;
                System.arraycopy(bArr, i10, bArr, 0, i11);
            }
            this.f34852k = 0;
            this.f34853l = i11;
        }
        int i12 = this.f34853l;
        byte[] bArr2 = this.f34843b;
        int i13 = this.f34842a.read(bArr2, i12, bArr2.length - i12);
        if (i13 == -1) {
            return -1;
        }
        this.f34853l = i12 + i13;
        this.f34849h.incrementBytesTransferred(i13);
        return i13;
    }

    @Override // ef.h
    public ef.g getMetrics() {
        return this.f34849h;
    }

    public boolean hasBufferedData() {
        return this.f34852k < this.f34853l;
    }

    public void init(InputStream inputStream, int i10, ff.d dVar) {
        jf.a.notNull(inputStream, "Input stream");
        jf.a.notNegative(i10, "Buffer size");
        jf.a.notNull(dVar, "HTTP parameters");
        this.f34842a = inputStream;
        this.f34843b = new byte[i10];
        this.f34852k = 0;
        this.f34853l = 0;
        this.f34844c = new ByteArrayBuffer(i10);
        String str = (String) dVar.getParameter("http.protocol.element-charset");
        Charset charsetForName = str != null ? Charset.forName(str) : org.apache.http.b.ASCII;
        this.f34845d = charsetForName;
        this.f34846e = charsetForName.equals(org.apache.http.b.ASCII);
        this.f34854m = null;
        this.f34847f = dVar.getIntParameter("http.connection.max-line-length", -1);
        this.f34848g = dVar.getIntParameter("http.connection.min-chunk-limit", 512);
        this.f34849h = createTransportMetrics();
        CodingErrorAction codingErrorAction = (CodingErrorAction) dVar.getParameter("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.f34850i = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) dVar.getParameter("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.f34851j = codingErrorAction2;
    }

    @Override // ef.h
    @Deprecated
    public abstract /* synthetic */ boolean isDataAvailable(int i10) throws IOException;

    @Override // ef.a
    public int length() {
        return this.f34853l - this.f34852k;
    }

    @Override // ef.h
    public int read() throws IOException {
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.f34843b;
        int i10 = this.f34852k;
        this.f34852k = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // ef.h
    public int readLine(CharArrayBuffer charArrayBuffer) throws IOException {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        boolean z10 = true;
        int iFillBuffer = 0;
        while (z10) {
            int iE = e();
            if (iE == -1) {
                if (hasBufferedData()) {
                    int i10 = this.f34853l;
                    int i11 = this.f34852k;
                    this.f34844c.append(this.f34843b, i11, i10 - i11);
                    this.f34852k = this.f34853l;
                }
                iFillBuffer = fillBuffer();
                if (iFillBuffer == -1) {
                }
                if (this.f34847f <= 0 && this.f34844c.length() >= this.f34847f) {
                    throw new IOException("Maximum line length limit exceeded");
                }
            } else {
                if (this.f34844c.isEmpty()) {
                    return d(charArrayBuffer, iE);
                }
                int i12 = iE + 1;
                int i13 = this.f34852k;
                this.f34844c.append(this.f34843b, i13, i12 - i13);
                this.f34852k = i12;
            }
            z10 = false;
            if (this.f34847f <= 0) {
            }
        }
        if (iFillBuffer == -1 && this.f34844c.isEmpty()) {
            return -1;
        }
        return c(charArrayBuffer);
    }

    @Override // ef.h
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (hasBufferedData()) {
            int iMin = Math.min(i11, this.f34853l - this.f34852k);
            System.arraycopy(this.f34843b, this.f34852k, bArr, i10, iMin);
            this.f34852k += iMin;
            return iMin;
        }
        if (i11 > this.f34848g) {
            int i12 = this.f34842a.read(bArr, i10, i11);
            if (i12 > 0) {
                this.f34849h.incrementBytesTransferred(i12);
            }
            return i12;
        }
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        int iMin2 = Math.min(i11, this.f34853l - this.f34852k);
        System.arraycopy(this.f34843b, this.f34852k, bArr, i10, iMin2);
        this.f34852k += iMin2;
        return iMin2;
    }

    @Override // ef.h
    public int read(byte[] bArr) throws IOException {
        if (bArr == null) {
            return 0;
        }
        return read(bArr, 0, bArr.length);
    }

    @Override // ef.h
    public String readLine() throws IOException {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(64);
        if (readLine(charArrayBuffer) != -1) {
            return charArrayBuffer.toString();
        }
        return null;
    }
}
