package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36207d;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36209b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f36210c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36211d = 0;

        public a(int i10) {
            this.f36208a = i10;
        }

        public abstract m build();

        public abstract a getThis();

        public a withKeyAndMask(int i10) {
            this.f36211d = i10;
            return getThis();
        }

        public a withLayerAddress(int i10) {
            this.f36209b = i10;
            return getThis();
        }

        public a withTreeAddress(long j10) {
            this.f36210c = j10;
            return getThis();
        }
    }

    public m(a aVar) {
        this.f36204a = aVar.f36209b;
        this.f36205b = aVar.f36210c;
        this.f36206c = aVar.f36208a;
        this.f36207d = aVar.f36211d;
    }

    public final int getKeyAndMask() {
        return this.f36207d;
    }

    public final int getLayerAddress() {
        return this.f36204a;
    }

    public final long getTreeAddress() {
        return this.f36205b;
    }

    public final int getType() {
        return this.f36206c;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[32];
        org.bouncycastle.util.n.intToBigEndian(this.f36204a, bArr, 0);
        org.bouncycastle.util.n.longToBigEndian(this.f36205b, bArr, 4);
        org.bouncycastle.util.n.intToBigEndian(this.f36206c, bArr, 12);
        org.bouncycastle.util.n.intToBigEndian(this.f36207d, bArr, 28);
        return bArr;
    }
}
