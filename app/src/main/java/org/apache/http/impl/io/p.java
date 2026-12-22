package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class p extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.h f34895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34896b = false;

    public p(ef.h hVar) {
        this.f34895a = (ef.h) jf.a.notNull(hVar, "Session input buffer");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        ef.h hVar = this.f34895a;
        if (hVar instanceof ef.a) {
            return ((ef.a) hVar).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f34896b = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f34896b) {
            return -1;
        }
        return this.f34895a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f34896b) {
            return -1;
        }
        return this.f34895a.read(bArr, i10, i11);
    }
}
