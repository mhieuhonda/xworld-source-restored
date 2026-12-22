package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36171g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36173f;

        public b() {
            super(2);
            this.f36172e = 0;
            this.f36173f = 0;
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new d(this);
        }

        @Override // org.bouncycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withTreeHeight(int i10) {
            this.f36172e = i10;
            return this;
        }

        public b withTreeIndex(int i10) {
            this.f36173f = i10;
            return this;
        }
    }

    public d(b bVar) {
        super(bVar);
        this.f36169e = 0;
        this.f36170f = bVar.f36172e;
        this.f36171g = bVar.f36173f;
    }

    public int getPadding() {
        return this.f36169e;
    }

    public int getTreeHeight() {
        return this.f36170f;
    }

    public int getTreeIndex() {
        return this.f36171g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.bouncycastle.util.n.intToBigEndian(this.f36169e, byteArray, 16);
        org.bouncycastle.util.n.intToBigEndian(this.f36170f, byteArray, 20);
        org.bouncycastle.util.n.intToBigEndian(this.f36171g, byteArray, 24);
        return byteArray;
    }
}
