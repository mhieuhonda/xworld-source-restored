package pe;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes7.dex */
public class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f37526a;

    public static class a extends InflaterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f37527a;

        public a(InputStream inputStream, Inflater inflater) {
            super(inputStream, inflater);
            this.f37527a = false;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f37527a) {
                return;
            }
            this.f37527a = true;
            ((InflaterInputStream) this).inf.end();
            super.close();
        }
    }

    public b(InputStream inputStream) throws IOException {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 2);
        int i10 = pushbackInputStream.read();
        int i11 = pushbackInputStream.read();
        if (i10 == -1 || i11 == -1) {
            throw new ZipException("Unexpected end of stream");
        }
        pushbackInputStream.unread(i11);
        pushbackInputStream.unread(i10);
        int i12 = i10 & 255;
        this.f37526a = new a(pushbackInputStream, new Inflater(((i10 & 15) == 8 && ((i12 >> 4) & 15) <= 7 && ((i12 << 8) | (i11 & 255)) % 31 == 0) ? false : true));
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f37526a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37526a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f37526a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f37526a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.f37526a.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f37526a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        return this.f37526a.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return this.f37526a.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f37526a.read(bArr, i10, i11);
    }
}
