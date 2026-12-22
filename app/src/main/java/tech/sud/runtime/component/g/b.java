package tech.sud.runtime.component.g;

import io.ipfs.multibase.CharEncoding;
import java.io.EOFException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f46328c;

    public b(InputStream inputStream) {
        b(inputStream);
    }

    public static e a(InputStream inputStream) {
        e eVar = new e();
        eVar.a(new b(inputStream));
        return eVar;
    }

    private void b(InputStream inputStream) {
        byte[] bArrA = c.a(inputStream);
        this.f46328c = bArrA;
        this.f46326a = bArrA.length;
        this.f46327b = 0;
    }

    private byte g() throws EOFException {
        int i10 = this.f46327b;
        if (i10 < this.f46326a) {
            byte[] bArr = this.f46328c;
            this.f46327b = i10 + 1;
            return bArr[i10];
        }
        throw new EOFException("Reached EOF, file size=" + this.f46326a);
    }

    public int c() {
        return (int) ((((((((long) d()) << 8) + ((long) d())) << 8) + ((long) d())) << 8) + ((long) d()));
    }

    public int d() throws EOFException {
        byte bG = g();
        return bG < 0 ? bG + 256 : bG;
    }

    public long e() {
        return (((((((long) d()) << 8) + ((long) d())) << 8) + ((long) d())) << 8) + ((long) d());
    }

    public int f() {
        return d() + (d() << 8);
    }

    public int a() {
        return this.f46327b;
    }

    public String a(int i10) throws EOFException {
        String str;
        int i11 = this.f46327b;
        if (i10 + i11 <= this.f46326a) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f46328c, i11, bArr, 0, i10);
            this.f46327b += i10;
            if (i10 > 0 && bArr[0] == 0) {
                str = CharEncoding.UTF_16BE;
            } else {
                str = "ISO-8859-1";
            }
            return new String(bArr, str);
        }
        throw new EOFException("Reached EOF, file size=" + this.f46326a);
    }

    public byte b() {
        return g();
    }

    public void b(long j10) {
        a(((long) this.f46327b) + j10);
    }

    public String a(int i10, int i11) throws EOFException {
        int i12 = this.f46327b;
        if (i10 + i12 <= this.f46326a) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f46328c, i12, bArr, 0, i10);
            this.f46327b += i10;
            return new String(bArr, CharEncoding.UTF_16BE);
        }
        throw new EOFException("Reached EOF, file size=" + this.f46326a);
    }

    public void a(long j10) {
        if (j10 <= this.f46326a && j10 >= 0) {
            this.f46327b = (int) j10;
            return;
        }
        throw new EOFException("Reached EOF, file size=" + this.f46326a + " offset=" + j10);
    }
}
