package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class d0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f13344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f13345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13346c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f13350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13352i;

    public d0(Iterable iterable) {
        this.f13344a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f13346c++;
        }
        this.f13347d = -1;
        if (d()) {
            return;
        }
        this.f13345b = y.EMPTY_BYTE_BUFFER;
        this.f13347d = 0;
        this.f13348e = 0;
        this.f13352i = 0L;
    }

    public final boolean d() {
        this.f13347d++;
        if (!this.f13344a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f13344a.next();
        this.f13345b = byteBuffer;
        this.f13348e = byteBuffer.position();
        if (this.f13345b.hasArray()) {
            this.f13349f = true;
            this.f13350g = this.f13345b.array();
            this.f13351h = this.f13345b.arrayOffset();
        } else {
            this.f13349f = false;
            this.f13352i = r1.k(this.f13345b);
            this.f13350g = null;
        }
        return true;
    }

    public final void e(int i10) {
        int i11 = this.f13348e + i10;
        this.f13348e = i11;
        if (i11 == this.f13345b.limit()) {
            d();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f13347d == this.f13346c) {
            return -1;
        }
        if (this.f13349f) {
            int i10 = this.f13350g[this.f13348e + this.f13351h] & 255;
            e(1);
            return i10;
        }
        int iX = r1.x(((long) this.f13348e) + this.f13352i) & 255;
        e(1);
        return iX;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f13347d == this.f13346c) {
            return -1;
        }
        int iLimit = this.f13345b.limit();
        int i12 = this.f13348e;
        int i13 = iLimit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f13349f) {
            System.arraycopy(this.f13350g, i12 + this.f13351h, bArr, i10, i11);
            e(i11);
            return i11;
        }
        int iPosition = this.f13345b.position();
        e0.d(this.f13345b, this.f13348e);
        this.f13345b.get(bArr, i10, i11);
        e0.d(this.f13345b, iPosition);
        e(i11);
        return i11;
    }
}
