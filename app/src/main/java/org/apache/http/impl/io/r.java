package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import org.apache.http.MessageConstraintException;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class r implements ef.h, ef.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f34899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f34900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteArrayBuffer f34901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ve.c f34903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharsetDecoder f34904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f34905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharBuffer f34908j;

    public r(o oVar, int i10, int i11, ve.c cVar, CharsetDecoder charsetDecoder) {
        jf.a.notNull(oVar, "HTTP transport metrcis");
        jf.a.positive(i10, "Buffer size");
        this.f34899a = oVar;
        this.f34900b = new byte[i10];
        this.f34906h = 0;
        this.f34907i = 0;
        this.f34902d = i11 < 0 ? 512 : i11;
        this.f34903e = cVar == null ? ve.c.DEFAULT : cVar;
        this.f34901c = new ByteArrayBuffer(i10);
        this.f34904f = charsetDecoder;
    }

    private int a(CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) {
        int iB = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f34908j == null) {
            this.f34908j = CharBuffer.allocate(1024);
        }
        this.f34904f.reset();
        while (byteBuffer.hasRemaining()) {
            iB += b(this.f34904f.decode(byteBuffer, this.f34908j, true), charArrayBuffer, byteBuffer);
        }
        int iB2 = iB + b(this.f34904f.flush(this.f34908j), charArrayBuffer, byteBuffer);
        this.f34908j.clear();
        return iB2;
    }

    private int b(CoderResult coderResult, CharArrayBuffer charArrayBuffer, ByteBuffer byteBuffer) throws CharacterCodingException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f34908j.flip();
        int iRemaining = this.f34908j.remaining();
        while (this.f34908j.hasRemaining()) {
            charArrayBuffer.append(this.f34908j.get());
        }
        this.f34908j.compact();
        return iRemaining;
    }

    private int c(CharArrayBuffer charArrayBuffer) {
        int length = this.f34901c.length();
        if (length > 0) {
            if (this.f34901c.byteAt(length - 1) == 10) {
                length--;
            }
            if (length > 0 && this.f34901c.byteAt(length - 1) == 13) {
                length--;
            }
        }
        if (this.f34904f == null) {
            charArrayBuffer.append(this.f34901c, 0, length);
        } else {
            length = a(charArrayBuffer, ByteBuffer.wrap(this.f34901c.buffer(), 0, length));
        }
        this.f34901c.clear();
        return length;
    }

    private int d(CharArrayBuffer charArrayBuffer, int i10) {
        int i11 = this.f34906h;
        this.f34906h = i10 + 1;
        if (i10 > i11 && this.f34900b[i10 - 1] == 13) {
            i10--;
        }
        int i12 = i10 - i11;
        if (this.f34904f != null) {
            return a(charArrayBuffer, ByteBuffer.wrap(this.f34900b, i11, i12));
        }
        charArrayBuffer.append(this.f34900b, i11, i12);
        return i12;
    }

    @Override // ef.a
    public int available() {
        return capacity() - length();
    }

    public void bind(InputStream inputStream) {
        this.f34905g = inputStream;
    }

    @Override // ef.a
    public int capacity() {
        return this.f34900b.length;
    }

    public void clear() {
        this.f34906h = 0;
        this.f34907i = 0;
    }

    public final int e(byte[] bArr, int i10, int i11) {
        jf.b.notNull(this.f34905g, "Input stream");
        return this.f34905g.read(bArr, i10, i11);
    }

    public int fillBuffer() throws IOException {
        int i10 = this.f34906h;
        if (i10 > 0) {
            int i11 = this.f34907i - i10;
            if (i11 > 0) {
                byte[] bArr = this.f34900b;
                System.arraycopy(bArr, i10, bArr, 0, i11);
            }
            this.f34906h = 0;
            this.f34907i = i11;
        }
        int i12 = this.f34907i;
        byte[] bArr2 = this.f34900b;
        int iE = e(bArr2, i12, bArr2.length - i12);
        if (iE == -1) {
            return -1;
        }
        this.f34907i = i12 + iE;
        this.f34899a.incrementBytesTransferred(iE);
        return iE;
    }

    @Override // ef.h
    public ef.g getMetrics() {
        return this.f34899a;
    }

    public boolean hasBufferedData() {
        return this.f34906h < this.f34907i;
    }

    public boolean isBound() {
        return this.f34905g != null;
    }

    @Override // ef.h
    public boolean isDataAvailable(int i10) throws IOException {
        return hasBufferedData();
    }

    @Override // ef.a
    public int length() {
        return this.f34907i - this.f34906h;
    }

    @Override // ef.h
    public int read() throws IOException {
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.f34900b;
        int i10 = this.f34906h;
        this.f34906h = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // ef.h
    public int readLine(CharArrayBuffer charArrayBuffer) throws IOException {
        jf.a.notNull(charArrayBuffer, "Char array buffer");
        int maxLineLength = this.f34903e.getMaxLineLength();
        boolean z10 = true;
        int iFillBuffer = 0;
        while (z10) {
            int i10 = this.f34906h;
            while (true) {
                if (i10 >= this.f34907i) {
                    i10 = -1;
                    break;
                }
                if (this.f34900b[i10] == 10) {
                    break;
                }
                i10++;
            }
            if (maxLineLength > 0) {
                if ((this.f34901c.length() + (i10 >= 0 ? i10 : this.f34907i)) - this.f34906h >= maxLineLength) {
                    throw new MessageConstraintException("Maximum line length limit exceeded");
                }
            }
            if (i10 == -1) {
                if (hasBufferedData()) {
                    int i11 = this.f34907i;
                    int i12 = this.f34906h;
                    this.f34901c.append(this.f34900b, i12, i11 - i12);
                    this.f34906h = this.f34907i;
                }
                iFillBuffer = fillBuffer();
                if (iFillBuffer == -1) {
                }
            } else {
                if (this.f34901c.isEmpty()) {
                    return d(charArrayBuffer, i10);
                }
                int i13 = i10 + 1;
                int i14 = this.f34906h;
                this.f34901c.append(this.f34900b, i14, i13 - i14);
                this.f34906h = i13;
            }
            z10 = false;
        }
        if (iFillBuffer == -1 && this.f34901c.isEmpty()) {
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
            int iMin = Math.min(i11, this.f34907i - this.f34906h);
            System.arraycopy(this.f34900b, this.f34906h, bArr, i10, iMin);
            this.f34906h += iMin;
            return iMin;
        }
        if (i11 > this.f34902d) {
            int iE = e(bArr, i10, i11);
            if (iE > 0) {
                this.f34899a.incrementBytesTransferred(iE);
            }
            return iE;
        }
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        int iMin2 = Math.min(i11, this.f34907i - this.f34906h);
        System.arraycopy(this.f34900b, this.f34906h, bArr, i10, iMin2);
        this.f34906h += iMin2;
        return iMin2;
    }

    public r(o oVar, int i10) {
        this(oVar, i10, i10, null, null);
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
