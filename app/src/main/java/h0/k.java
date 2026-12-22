package h0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final InputStream f25393Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public long f25394Sudif;

    public k(InputStream inputStream, long j10) {
        this.f25393Suddo = inputStream;
        this.f25394Sudif = j10;
    }

    @Override // java.io.InputStream
    public final int read() {
        long j10 = this.f25394Sudif;
        if (j10 <= 0) {
            return -1;
        }
        this.f25394Sudif = j10 - 1;
        return this.f25393Suddo.read();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        long jSkip = this.f25393Suddo.skip(Math.min(this.f25394Sudif, j10));
        this.f25394Sudif -= jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f25394Sudif;
        if (j10 == 0) {
            return -1;
        }
        if (i11 > j10) {
            i11 = (int) j10;
        }
        int i12 = this.f25393Suddo.read(bArr, i10, i11);
        if (i12 >= 0) {
            this.f25394Sudif -= (long) i12;
        }
        return i12;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
