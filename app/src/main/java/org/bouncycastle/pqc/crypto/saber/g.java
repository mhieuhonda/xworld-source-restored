package org.bouncycastle.pqc.crypto.saber;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.j;
import org.bouncycastle.crypto.digests.k;
import org.bouncycastle.crypto.digests.m;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    public static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final org.bouncycastle.crypto.digests.h f36088a = new org.bouncycastle.crypto.digests.h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f36089b = new k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a0 f36090c = dg.d.newInstance(org.bouncycastle.crypto.engines.a.newInstance());

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void a(byte[] bArr, byte[] bArr2) {
            this.f36089b.update(bArr2, 0, bArr2.length);
            this.f36089b.doFinal(bArr, 0);
        }

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void b(byte[] bArr, byte[] bArr2, int i10) {
            this.f36088a.update(bArr2, 0, bArr2.length);
            this.f36088a.doFinal(bArr, i10);
        }

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void c(byte[] bArr, byte[] bArr2, int i10, int i11) {
            this.f36090c.init(true, new p0(new l0(bArr2, 0, i10), new byte[16]));
            this.f36090c.processBytes(new byte[i11], 0, i11, bArr, 0);
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c0 f36093c = new m(128);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f36091a = new j(256);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f36092b = new j(512);

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void a(byte[] bArr, byte[] bArr2) {
            this.f36092b.update(bArr2, 0, bArr2.length);
            this.f36092b.doFinal(bArr, 0);
        }

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void b(byte[] bArr, byte[] bArr2, int i10) {
            this.f36091a.update(bArr2, 0, bArr2.length);
            this.f36091a.doFinal(bArr, i10);
        }

        @Override // org.bouncycastle.pqc.crypto.saber.g
        public void c(byte[] bArr, byte[] bArr2, int i10, int i11) {
            this.f36093c.reset();
            this.f36093c.update(bArr2, 0, i10);
            this.f36093c.doFinal(bArr, 0, i11);
        }
    }

    public abstract void a(byte[] bArr, byte[] bArr2);

    public abstract void b(byte[] bArr, byte[] bArr2, int i10);

    public abstract void c(byte[] bArr, byte[] bArr2, int i10, int i11);
}
