package lh;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.m;
import org.bouncycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32981a;

    public static class a extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.h f32982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.k f32983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a0 f32984d;

        public a() {
            super(64);
            this.f32982b = new org.bouncycastle.crypto.digests.h();
            this.f32983c = new org.bouncycastle.crypto.digests.k();
            this.f32984d = dg.d.newInstance(org.bouncycastle.crypto.engines.a.newInstance());
        }

        @Override // lh.l
        public void a(byte[] bArr, byte[] bArr2) {
            g(this.f32983c, bArr, bArr2, 0);
        }

        @Override // lh.l
        public void b(byte[] bArr, byte[] bArr2, int i10) {
            g(this.f32982b, bArr, bArr2, i10);
        }

        @Override // lh.l
        public void c(byte[] bArr, byte[] bArr2, byte b10) {
            byte[] bArr3 = new byte[12];
            bArr3[0] = b10;
            this.f32984d.init(true, new p0(new l0(bArr2, 0, 32), bArr3));
            f(bArr, 0, bArr.length);
        }

        @Override // lh.l
        public void d(byte[] bArr, byte b10, byte b11) {
            byte[] bArr2 = new byte[12];
            bArr2[0] = b10;
            bArr2[1] = b11;
            this.f32984d.init(true, new p0(new l0(bArr, 0, 32), bArr2));
        }

        @Override // lh.l
        public void e(byte[] bArr, int i10, int i11) {
            f(bArr, i10, i11);
        }

        public final void f(byte[] bArr, int i10, int i11) {
            this.f32984d.processBytes(new byte[i11], 0, i11, bArr, i10);
        }

        public final void g(p pVar, byte[] bArr, byte[] bArr2, int i10) {
            pVar.update(bArr2, 0, bArr2.length);
            pVar.doFinal(bArr, i10);
        }
    }

    public static class b extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f32985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.j f32986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.j f32987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m f32988e;

        public b() {
            super(168);
            this.f32985b = new m(128);
            this.f32988e = new m(256);
            this.f32987d = new org.bouncycastle.crypto.digests.j(256);
            this.f32986c = new org.bouncycastle.crypto.digests.j(512);
        }

        @Override // lh.l
        public void a(byte[] bArr, byte[] bArr2) {
            this.f32986c.update(bArr2, 0, bArr2.length);
            this.f32986c.doFinal(bArr, 0);
        }

        @Override // lh.l
        public void b(byte[] bArr, byte[] bArr2, int i10) {
            this.f32987d.update(bArr2, 0, bArr2.length);
            this.f32987d.doFinal(bArr, i10);
        }

        @Override // lh.l
        public void c(byte[] bArr, byte[] bArr2, byte b10) {
            int length = bArr2.length + 1;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            bArr3[bArr2.length] = b10;
            this.f32988e.update(bArr3, 0, length);
            this.f32988e.doFinal(bArr, 0, bArr.length);
        }

        @Override // lh.l
        public void d(byte[] bArr, byte b10, byte b11) {
            this.f32985b.reset();
            byte[] bArr2 = new byte[bArr.length + 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[bArr.length] = b10;
            bArr2[bArr.length + 1] = b11;
            this.f32985b.update(bArr2, 0, bArr.length + 2);
        }

        @Override // lh.l
        public void e(byte[] bArr, int i10, int i11) {
            this.f32985b.doOutput(bArr, i10, i11);
        }
    }

    public l(int i10) {
        this.f32981a = i10;
    }

    public abstract void a(byte[] bArr, byte[] bArr2);

    public abstract void b(byte[] bArr, byte[] bArr2, int i10);

    public abstract void c(byte[] bArr, byte[] bArr2, byte b10);

    public abstract void d(byte[] bArr, byte b10, byte b11);

    public abstract void e(byte[] bArr, int i10, int i11);
}
