package org.apache.http.impl.io;

import com.facebook.appevents.AppEventsConstants;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.i f34876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f34877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34880e;

    @Deprecated
    public f(ef.i iVar, int i10) throws IOException {
        this(i10, iVar);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34880e) {
            return;
        }
        this.f34880e = true;
        finish();
        this.f34876a.flush();
    }

    public void finish() throws IOException {
        if (this.f34879d) {
            return;
        }
        flushCache();
        writeClosingChunk();
        this.f34879d = true;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        flushCache();
        this.f34876a.flush();
    }

    public void flushCache() throws IOException {
        int i10 = this.f34878c;
        if (i10 > 0) {
            this.f34876a.writeLine(Integer.toHexString(i10));
            this.f34876a.write(this.f34877b, 0, this.f34878c);
            this.f34876a.writeLine("");
            this.f34878c = 0;
        }
    }

    public void flushCacheWithAppend(byte[] bArr, int i10, int i11) throws IOException {
        this.f34876a.writeLine(Integer.toHexString(this.f34878c + i11));
        this.f34876a.write(this.f34877b, 0, this.f34878c);
        this.f34876a.write(bArr, i10, i11);
        this.f34876a.writeLine("");
        this.f34878c = 0;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        if (this.f34880e) {
            throw new IOException("Attempted write to closed stream.");
        }
        byte[] bArr = this.f34877b;
        int i11 = this.f34878c;
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        this.f34878c = i12;
        if (i12 == bArr.length) {
            flushCache();
        }
    }

    public void writeClosingChunk() throws IOException {
        this.f34876a.writeLine(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        this.f34876a.writeLine("");
    }

    @Deprecated
    public f(ef.i iVar) throws IOException {
        this(2048, iVar);
    }

    public f(int i10, ef.i iVar) {
        this.f34878c = 0;
        this.f34879d = false;
        this.f34880e = false;
        this.f34877b = new byte[i10];
        this.f34876a = iVar;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f34880e) {
            byte[] bArr2 = this.f34877b;
            int length = bArr2.length;
            int i12 = this.f34878c;
            if (i11 >= length - i12) {
                flushCacheWithAppend(bArr, i10, i11);
                return;
            } else {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f34878c += i11;
                return;
            }
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
