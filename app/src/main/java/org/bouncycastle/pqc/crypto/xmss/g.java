package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36184g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36187g;

        public b() {
            super(0);
            this.f36185e = 0;
            this.f36186f = 0;
            this.f36187g = 0;
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new g(this);
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withChainAddress(int i10) {
            this.f36186f = i10;
            return this;
        }

        public b withHashAddress(int i10) {
            this.f36187g = i10;
            return this;
        }

        public b withOTSAddress(int i10) {
            this.f36185e = i10;
            return this;
        }
    }

    public g(b bVar) {
        super(bVar);
        this.f36182e = bVar.f36185e;
        this.f36183f = bVar.f36186f;
        this.f36184g = bVar.f36187g;
    }

    public int getChainAddress() {
        return this.f36183f;
    }

    public int getHashAddress() {
        return this.f36184g;
    }

    public int getOTSAddress() {
        return this.f36182e;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.bouncycastle.util.n.intToBigEndian(this.f36182e, byteArray, 16);
        org.bouncycastle.util.n.intToBigEndian(this.f36183f, byteArray, 20);
        org.bouncycastle.util.n.intToBigEndian(this.f36184g, byteArray, 24);
        return byteArray;
    }
}
