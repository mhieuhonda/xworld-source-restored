package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36178g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36181g;

        public b() {
            super(1);
            this.f36179e = 0;
            this.f36180f = 0;
            this.f36181g = 0;
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new f(this);
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withLTreeAddress(int i10) {
            this.f36179e = i10;
            return this;
        }

        public b withTreeHeight(int i10) {
            this.f36180f = i10;
            return this;
        }

        public b withTreeIndex(int i10) {
            this.f36181g = i10;
            return this;
        }
    }

    public f(b bVar) {
        super(bVar);
        this.f36176e = bVar.f36179e;
        this.f36177f = bVar.f36180f;
        this.f36178g = bVar.f36181g;
    }

    public int getLTreeAddress() {
        return this.f36176e;
    }

    public int getTreeHeight() {
        return this.f36177f;
    }

    public int getTreeIndex() {
        return this.f36178g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.bouncycastle.util.n.intToBigEndian(this.f36176e, byteArray, 16);
        org.bouncycastle.util.n.intToBigEndian(this.f36177f, byteArray, 20);
        org.bouncycastle.util.n.intToBigEndian(this.f36178g, byteArray, 24);
        return byteArray;
    }
}
