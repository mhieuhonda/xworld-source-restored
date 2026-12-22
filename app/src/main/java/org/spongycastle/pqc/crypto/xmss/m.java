package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37134d;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37136b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f37137c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37138d = 0;

        public a(int i10) {
            this.f37135a = i10;
        }

        public abstract m build();

        public abstract a getThis();

        public a withKeyAndMask(int i10) {
            this.f37138d = i10;
            return getThis();
        }

        public a withLayerAddress(int i10) {
            this.f37136b = i10;
            return getThis();
        }

        public a withTreeAddress(long j10) {
            this.f37137c = j10;
            return getThis();
        }
    }

    public m(a aVar) {
        this.f37131a = aVar.f37136b;
        this.f37132b = aVar.f37137c;
        this.f37133c = aVar.f37135a;
        this.f37134d = aVar.f37138d;
    }

    public final int getKeyAndMask() {
        return this.f37134d;
    }

    public final int getLayerAddress() {
        return this.f37131a;
    }

    public final long getTreeAddress() {
        return this.f37132b;
    }

    public final int getType() {
        return this.f37133c;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[32];
        org.spongycastle.util.i.intToBigEndian(this.f37131a, bArr, 0);
        org.spongycastle.util.i.longToBigEndian(this.f37132b, bArr, 4);
        org.spongycastle.util.i.intToBigEndian(this.f37133c, bArr, 12);
        org.spongycastle.util.i.intToBigEndian(this.f37134d, bArr, 28);
        return bArr;
    }
}
