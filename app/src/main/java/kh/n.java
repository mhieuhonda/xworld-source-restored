package kh;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.a0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30171b;

    public static class a extends n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a0 f30172c;

        public a() {
            super(64, 64);
            this.f30172c = dg.d.newInstance(org.bouncycastle.crypto.engines.a.newInstance());
        }

        @Override // kh.n
        public void a(byte[] bArr, short s10) {
            f(bArr, s10);
        }

        @Override // kh.n
        public void b(byte[] bArr, int i10, int i11) {
            e(bArr, i10, i11);
        }

        @Override // kh.n
        public void c(byte[] bArr, short s10) {
            f(bArr, s10);
        }

        @Override // kh.n
        public void d(byte[] bArr, int i10, int i11) {
            e(bArr, i10, i11);
        }

        public final void e(byte[] bArr, int i10, int i11) {
            this.f30172c.processBytes(new byte[i11], 0, i11, bArr, i10);
        }

        public final void f(byte[] bArr, short s10) {
            byte[] bArr2 = new byte[12];
            bArr2[0] = (byte) s10;
            bArr2[1] = (byte) (s10 >> 8);
            this.f30172c.init(true, new p0(new l0(bArr, 0, 32), bArr2));
        }
    }

    public static class b extends n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.m f30173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.m f30174d;

        public b() {
            super(168, 136);
            this.f30173c = new org.bouncycastle.crypto.digests.m(128);
            this.f30174d = new org.bouncycastle.crypto.digests.m(256);
        }

        @Override // kh.n
        public void a(byte[] bArr, short s10) {
            e(this.f30173c, bArr, s10);
        }

        @Override // kh.n
        public void b(byte[] bArr, int i10, int i11) {
            this.f30173c.doOutput(bArr, i10, i11);
        }

        @Override // kh.n
        public void c(byte[] bArr, short s10) {
            e(this.f30174d, bArr, s10);
        }

        @Override // kh.n
        public void d(byte[] bArr, int i10, int i11) {
            this.f30174d.doOutput(bArr, i10, i11);
        }

        public final void e(org.bouncycastle.crypto.digests.m mVar, byte[] bArr, short s10) {
            mVar.reset();
            mVar.update(bArr, 0, bArr.length);
            mVar.update(new byte[]{(byte) s10, (byte) (s10 >> 8)}, 0, 2);
        }
    }

    public n(int i10, int i11) {
        this.f30170a = i10;
        this.f30171b = i11;
    }

    public abstract void a(byte[] bArr, short s10);

    public abstract void b(byte[] bArr, int i10, int i11);

    public abstract void c(byte[] bArr, short s10);

    public abstract void d(byte[] bArr, int i10, int i11);
}
