package org.spongycastle.pqc.crypto.xmss;

import org.spongycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37104g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37107g;

        public b() {
            super(1);
            this.f37105e = 0;
            this.f37106f = 0;
            this.f37107g = 0;
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new e(this);
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withLTreeAddress(int i10) {
            this.f37105e = i10;
            return this;
        }

        public b withTreeHeight(int i10) {
            this.f37106f = i10;
            return this;
        }

        public b withTreeIndex(int i10) {
            this.f37107g = i10;
            return this;
        }
    }

    public int getLTreeAddress() {
        return this.f37102e;
    }

    public int getTreeHeight() {
        return this.f37103f;
    }

    public int getTreeIndex() {
        return this.f37104g;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.spongycastle.util.i.intToBigEndian(this.f37102e, byteArray, 16);
        org.spongycastle.util.i.intToBigEndian(this.f37103f, byteArray, 20);
        org.spongycastle.util.i.intToBigEndian(this.f37104g, byteArray, 24);
        return byteArray;
    }

    public e(b bVar) {
        super(bVar);
        this.f37102e = bVar.f37105e;
        this.f37103f = bVar.f37106f;
        this.f37104g = bVar.f37107g;
    }
}
