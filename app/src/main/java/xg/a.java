package xg;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MessageDigest f47729a;

    public a(MessageDigest messageDigest) {
        this.f47729a = messageDigest;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.f47729a.update((byte) i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f47729a.update(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f47729a.update(bArr, i10, i11);
    }
}
