package org.bouncycastle.pqc.crypto.sphincsplus;

import eg.l0;
import eg.m0;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.m;
import org.bouncycastle.crypto.o;
import org.bouncycastle.util.l;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f36115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36117m;

    public static class a extends f {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public org.bouncycastle.pqc.crypto.sphincsplus.c f36118n;

        public a(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            super(z10, i10, i11, i12, i13, i14, i15);
        }

        public byte[] F(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2) {
            throw null;
        }

        public byte[] H(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[this.f36106b];
            byte[] bArr5 = new byte[bArr2.length + bArr3.length];
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            System.arraycopy(bArr3, 0, bArr5, bArr2.length, bArr3.length);
            bitmask(aVar, bArr5);
            throw null;
        }

        public byte[] PRF_msg(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            int i10 = this.f36106b;
            byte[] bArr4 = new byte[i10];
            this.f36118n.update(bArr, 0, bArr.length);
            this.f36118n.update(bArr2, 0, bArr2.length);
            this.f36118n.update(bArr3, 0, bArr3.length);
            this.f36118n.doFinal(bArr4, 0, i10);
            return bArr4;
        }

        public byte[] T_l(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2) {
            byte[] bArr3 = new byte[this.f36106b];
            bitmask(aVar, bArr2);
            throw null;
        }

        public byte[] bitmask(org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr) {
            if (!this.f36105a) {
                return bArr;
            }
            byte[] bArr2 = new byte[bArr.length];
            throw null;
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final cg.a f36119n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final bg.c f36120o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final byte[] f36121p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final o f36122q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final byte[] f36123r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f36124s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final o f36125t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final byte[] f36126u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public l f36127v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public l f36128w;

        public b(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            int i16;
            super(z10, i10, i11, i12, i13, i14, i15);
            org.bouncycastle.crypto.digests.h hVar = new org.bouncycastle.crypto.digests.h();
            this.f36125t = hVar;
            this.f36126u = new byte[hVar.getDigestSize()];
            if (i10 == 16) {
                this.f36122q = new org.bouncycastle.crypto.digests.h();
                this.f36119n = new cg.a(new org.bouncycastle.crypto.digests.h());
                this.f36120o = new bg.c(new org.bouncycastle.crypto.digests.h());
                i16 = 64;
            } else {
                this.f36122q = new org.bouncycastle.crypto.digests.k();
                this.f36119n = new cg.a(new org.bouncycastle.crypto.digests.k());
                this.f36120o = new bg.c(new org.bouncycastle.crypto.digests.k());
                i16 = 128;
            }
            this.f36124s = i16;
            this.f36121p = new byte[this.f36119n.getMacSize()];
            this.f36123r = new byte[this.f36122q.getDigestSize()];
        }

        public byte[] F(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2) {
            byte[] bArrA = a(aVar);
            if (this.f36105a) {
                bArr2 = bitmask256(org.bouncycastle.util.a.concatenate(bArr, bArrA), bArr2);
            }
            ((l) this.f36125t).reset(this.f36128w);
            this.f36125t.update(bArrA, 0, bArrA.length);
            this.f36125t.update(bArr2, 0, bArr2.length);
            this.f36125t.doFinal(this.f36126u, 0);
            return org.bouncycastle.util.a.copyOfRange(this.f36126u, 0, this.f36106b);
        }

        public byte[] H(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2, byte[] bArr3) {
            byte[] bArrA = a(aVar);
            ((l) this.f36122q).reset(this.f36127v);
            this.f36122q.update(bArrA, 0, bArrA.length);
            if (this.f36105a) {
                byte[] bArrBitmask = bitmask(org.bouncycastle.util.a.concatenate(bArr, bArrA), bArr2, bArr3);
                this.f36122q.update(bArrBitmask, 0, bArrBitmask.length);
            } else {
                this.f36122q.update(bArr2, 0, bArr2.length);
                this.f36122q.update(bArr3, 0, bArr3.length);
            }
            this.f36122q.doFinal(this.f36123r, 0);
            return org.bouncycastle.util.a.copyOfRange(this.f36123r, 0, this.f36106b);
        }

        public byte[] PRF_msg(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.f36119n.init(new l0(bArr));
            this.f36119n.update(bArr2, 0, bArr2.length);
            this.f36119n.update(bArr3, 0, bArr3.length);
            this.f36119n.doFinal(this.f36121p, 0);
            return org.bouncycastle.util.a.copyOfRange(this.f36121p, 0, this.f36106b);
        }

        public byte[] T_l(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2) {
            byte[] bArrA = a(aVar);
            if (this.f36105a) {
                bArr2 = bitmask(org.bouncycastle.util.a.concatenate(bArr, bArrA), bArr2);
            }
            ((l) this.f36122q).reset(this.f36127v);
            this.f36122q.update(bArrA, 0, bArrA.length);
            this.f36122q.update(bArr2, 0, bArr2.length);
            this.f36122q.doFinal(this.f36123r, 0);
            return org.bouncycastle.util.a.copyOfRange(this.f36123r, 0, this.f36106b);
        }

        public final byte[] a(org.bouncycastle.pqc.crypto.sphincsplus.a aVar) {
            throw null;
        }

        public byte[] bitmask(byte[] bArr, byte[] bArr2) {
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            this.f36120o.init(new m0(bArr));
            this.f36120o.generateBytes(bArr3, 0, length);
            org.bouncycastle.util.c.xorTo(bArr2.length, bArr2, bArr3);
            return bArr3;
        }

        public byte[] bitmask256(byte[] bArr, byte[] bArr2) {
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            bg.c cVar = new bg.c(new org.bouncycastle.crypto.digests.h());
            cVar.init(new m0(bArr));
            cVar.generateBytes(bArr3, 0, length);
            org.bouncycastle.util.c.xorTo(bArr2.length, bArr2, bArr3);
            return bArr3;
        }

        public byte[] bitmask(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            int length = bArr2.length + bArr3.length;
            byte[] bArr4 = new byte[length];
            this.f36120o.init(new m0(bArr));
            this.f36120o.generateBytes(bArr4, 0, length);
            org.bouncycastle.util.c.xorTo(bArr2.length, bArr2, bArr4);
            org.bouncycastle.util.c.xorTo(bArr3.length, bArr3, 0, bArr4, bArr2.length);
            return bArr4;
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final c0 f36129n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final c0 f36130o;

        public c(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            super(z10, i10, i11, i12, i13, i14, i15);
            this.f36129n = new m(256);
            this.f36130o = new m(256);
        }

        public byte[] PRF_msg(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.f36129n.update(bArr, 0, bArr.length);
            this.f36129n.update(bArr2, 0, bArr2.length);
            this.f36129n.update(bArr3, 0, bArr3.length);
            int i10 = this.f36106b;
            byte[] bArr4 = new byte[i10];
            this.f36129n.doFinal(bArr4, 0, i10);
            return bArr4;
        }

        public byte[] bitmask(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr2.length];
            this.f36130o.update(bArr, 0, bArr.length);
            throw null;
        }

        public byte[] bitmask(byte[] bArr, org.bouncycastle.pqc.crypto.sphincsplus.a aVar, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[bArr2.length + bArr3.length];
            this.f36130o.update(bArr, 0, bArr.length);
            throw null;
        }
    }

    public f(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f36106b = i10;
        if (i11 == 16) {
            this.f36108d = 4;
            this.f36110f = (i10 * 8) / 4;
            if (i10 <= 8) {
                this.f36111g = 2;
            } else if (i10 <= 136) {
                this.f36111g = 3;
            } else {
                if (i10 > 256) {
                    throw new IllegalArgumentException("cannot precompute SPX_WOTS_LEN2 for n outside {2, .., 256}");
                }
                this.f36111g = 4;
            }
        } else {
            if (i11 != 256) {
                throw new IllegalArgumentException("wots_w assumed 16 or 256");
            }
            this.f36108d = 8;
            this.f36110f = (i10 * 8) / 8;
            if (i10 <= 1) {
                this.f36111g = 1;
            } else {
                if (i10 > 256) {
                    throw new IllegalArgumentException("cannot precompute SPX_WOTS_LEN2 for n outside {2, .., 256}");
                }
                this.f36111g = 2;
            }
        }
        this.f36107c = i11;
        this.f36109e = this.f36110f + this.f36111g;
        this.f36105a = z10;
        this.f36112h = i12;
        this.f36113i = i13;
        this.f36114j = i14;
        this.f36115k = i15;
        this.f36116l = i15 / i12;
        this.f36117m = 1 << i13;
    }
}
