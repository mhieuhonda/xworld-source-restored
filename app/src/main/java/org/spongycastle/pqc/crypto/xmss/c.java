package org.spongycastle.pqc.crypto.xmss;

import org.spongycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37097g;

    public static class b extends m.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37098e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37099f;

        public b() {
            super(2);
            this.f37098e = 0;
            this.f37099f = 0;
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public m build() {
            return new c(this);
        }

        @Override // org.spongycastle.pqc.crypto.xmss.m.a
        public b getThis() {
            return this;
        }

        public b withTreeHeight(int i10) {
            this.f37098e = i10;
            return this;
        }

        public b withTreeIndex(int i10) {
            this.f37099f = i10;
            return this;
        }
    }

    public int getPadding() {
        return this.f37095e;
    }

    public int getTreeHeight() {
        return this.f37096f;
    }

    public int getTreeIndex() {
        return this.f37097g;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.m
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        org.spongycastle.util.i.intToBigEndian(this.f37095e, byteArray, 16);
        org.spongycastle.util.i.intToBigEndian(this.f37096f, byteArray, 20);
        org.spongycastle.util.i.intToBigEndian(this.f37097g, byteArray, 24);
        return byteArray;
    }

    public c(b bVar) {
        super(bVar);
        this.f37095e = 0;
        this.f37096f = bVar.f37098e;
        this.f37097g = bVar.f37099f;
    }
}
