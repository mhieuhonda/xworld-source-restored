package org.msgpack.core.buffer;

/* JADX INFO: loaded from: classes7.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f36407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36408b;

    public a(g gVar) {
        this.f36407a = gVar;
        if (gVar == null) {
            this.f36408b = true;
        } else {
            this.f36408b = false;
        }
    }

    @Override // org.msgpack.core.buffer.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f36407a = null;
        this.f36408b = true;
    }

    @Override // org.msgpack.core.buffer.h
    public g next() {
        if (this.f36408b) {
            return null;
        }
        this.f36408b = true;
        return this.f36407a;
    }

    public g reset(g gVar) {
        g gVar2 = this.f36407a;
        this.f36407a = gVar;
        if (gVar == null) {
            this.f36408b = true;
            return gVar2;
        }
        this.f36408b = false;
        return gVar2;
    }

    public a(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public void reset(byte[] bArr) {
        reset(g.wrap((byte[]) org.msgpack.core.i.checkNotNull(bArr, "input array is null")));
    }

    public a(byte[] bArr, int i10, int i11) {
        this(g.wrap((byte[]) org.msgpack.core.i.checkNotNull(bArr, "input array is null"), i10, i11));
    }

    public void reset(byte[] bArr, int i10, int i11) {
        reset(g.wrap((byte[]) org.msgpack.core.i.checkNotNull(bArr, "input array is null"), i10, i11));
    }
}
