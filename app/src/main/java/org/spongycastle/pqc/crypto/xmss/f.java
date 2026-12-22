package org.spongycastle.pqc.crypto.xmss;

import org.spongycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37110g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37113g;

        public b() {
            super(0);
            this.f37111e = 0;
            this.f37112f = 0;
            this.f37113g = 0;
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new f(this);
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withChainAddress(int i10) {
            this.f37112f = i10;
            return this;
        }

        public b withHashAddress(int i10) {
            this.f37113g = i10;
            return this;
        }

        public b withOTSAddress(int i10) {
            this.f37111e = i10;
            return this;
        }
    }

    public int getChainAddress() {
        return this.f37109f;
    }

    public int getHashAddress() {
        return this.f37110g;
    }

    public int getOTSAddress() {
        return this.f37108e;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.spongycastle.util.i.intToBigEndian(this.f37108e, byteArray, 16);
        org.spongycastle.util.i.intToBigEndian(this.f37109f, byteArray, 20);
        org.spongycastle.util.i.intToBigEndian(this.f37110g, byteArray, 24);
        return byteArray;
    }

    public f(b bVar) {
        super(bVar);
        this.f37108e = bVar.f37111e;
        this.f37109f = bVar.f37112f;
        this.f37110g = bVar.f37113g;
    }
}
