package org.apache.http.impl.auth;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class e extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f34548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f34550c;

    public e(MessageDigest messageDigest) {
        this.f34548a = messageDigest;
        messageDigest.reset();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34549b) {
            return;
        }
        this.f34549b = true;
        this.f34550c = this.f34548a.digest();
        super.close();
    }

    public byte[] getDigest() {
        return this.f34550c;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        if (this.f34549b) {
            throw new IOException("Stream has been already closed");
        }
        this.f34548a.update((byte) i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f34549b) {
            this.f34548a.update(bArr, i10, i11);
            return;
        }
        throw new IOException("Stream has been already closed");
    }
}
