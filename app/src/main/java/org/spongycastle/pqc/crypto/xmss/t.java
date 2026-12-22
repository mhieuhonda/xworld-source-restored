package org.spongycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.spongycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends il.a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f37170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f37171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f37172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f37173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f37174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BDS f37175g;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f37176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37177b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f37178c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f37179d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f37180e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f37181f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public BDS f37182g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[] f37183h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public s f37184i = null;

        public b(s sVar) {
            this.f37176a = sVar;
        }

        public t build() {
            return new t(this);
        }

        public b withBDSState(BDS bds) {
            this.f37182g = bds;
            return this;
        }

        public b withIndex(int i10) {
            this.f37177b = i10;
            return this;
        }

        public b withPrivateKey(byte[] bArr, s sVar) {
            this.f37183h = w.cloneArray(bArr);
            this.f37184i = sVar;
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f37180e = w.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f37181f = w.cloneArray(bArr);
            return this;
        }

        public b withSecretKeyPRF(byte[] bArr) {
            this.f37179d = w.cloneArray(bArr);
            return this;
        }

        public b withSecretKeySeed(byte[] bArr) {
            this.f37178c = w.cloneArray(bArr);
            return this;
        }
    }

    public int getIndex() {
        return this.f37175g.getIndex();
    }

    public t getNextKey() {
        return getIndex() < (1 << this.f37170b.getHeight()) - 1 ? new b(this.f37170b).withSecretKeySeed(this.f37171c).withSecretKeyPRF(this.f37172d).withPublicSeed(this.f37173e).withRoot(this.f37174f).withBDSState(this.f37175g.getNextState(this.f37173e, this.f37171c, (f) new f.b().build())).build() : new b(this.f37170b).withSecretKeySeed(this.f37171c).withSecretKeyPRF(this.f37172d).withPublicSeed(this.f37173e).withRoot(this.f37174f).withBDSState(new BDS(this.f37170b, getIndex() + 1)).build();
    }

    public s getParameters() {
        return this.f37170b;
    }

    public byte[] getPublicSeed() {
        return w.cloneArray(this.f37173e);
    }

    public byte[] getRoot() {
        return w.cloneArray(this.f37174f);
    }

    public byte[] getSecretKeyPRF() {
        return w.cloneArray(this.f37172d);
    }

    public byte[] getSecretKeySeed() {
        return w.cloneArray(this.f37171c);
    }

    @Override // org.spongycastle.pqc.crypto.xmss.v
    public byte[] toByteArray() {
        int digestSize = this.f37170b.getDigestSize();
        byte[] bArr = new byte[digestSize + 4 + digestSize + digestSize + digestSize];
        org.spongycastle.util.i.intToBigEndian(this.f37175g.getIndex(), bArr, 0);
        w.copyBytesAtOffset(bArr, this.f37171c, 4);
        int i10 = 4 + digestSize;
        w.copyBytesAtOffset(bArr, this.f37172d, i10);
        int i11 = i10 + digestSize;
        w.copyBytesAtOffset(bArr, this.f37173e, i11);
        w.copyBytesAtOffset(bArr, this.f37174f, i11 + digestSize);
        try {
            return org.spongycastle.util.a.concatenate(bArr, w.serialize(this.f37175g));
        } catch (IOException e10) {
            throw new RuntimeException("error serializing bds state: " + e10.getMessage());
        }
    }

    public t(b bVar) {
        BDS bds;
        super(true);
        s sVar = bVar.f37176a;
        this.f37170b = sVar;
        if (sVar == null) {
            throw new NullPointerException("params == null");
        }
        int digestSize = sVar.getDigestSize();
        byte[] bArr = bVar.f37183h;
        if (bArr != null) {
            if (bVar.f37184i == null) {
                throw new NullPointerException("xmss == null");
            }
            int height = sVar.getHeight();
            int iBigEndianToInt = org.spongycastle.util.i.bigEndianToInt(bArr, 0);
            if (!w.isIndexValid(height, iBigEndianToInt)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f37171c = w.extractBytesAtOffset(bArr, 4, digestSize);
            int i10 = 4 + digestSize;
            this.f37172d = w.extractBytesAtOffset(bArr, i10, digestSize);
            int i11 = i10 + digestSize;
            this.f37173e = w.extractBytesAtOffset(bArr, i11, digestSize);
            int i12 = i11 + digestSize;
            this.f37174f = w.extractBytesAtOffset(bArr, i12, digestSize);
            int i13 = i12 + digestSize;
            try {
                bds = (BDS) w.deserialize(w.extractBytesAtOffset(bArr, i13, bArr.length - i13));
            } catch (IOException e10) {
                e10.printStackTrace();
                bds = null;
            } catch (ClassNotFoundException e11) {
                e11.printStackTrace();
                bds = null;
            }
            bds.setXMSS(bVar.f37184i);
            bds.validate();
            if (bds.getIndex() != iBigEndianToInt) {
                throw new IllegalStateException("serialized BDS has wrong index");
            }
            this.f37175g = bds;
            return;
        }
        byte[] bArr2 = bVar.f37178c;
        if (bArr2 == null) {
            this.f37171c = new byte[digestSize];
        } else {
            if (bArr2.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f37171c = bArr2;
        }
        byte[] bArr3 = bVar.f37179d;
        if (bArr3 == null) {
            this.f37172d = new byte[digestSize];
        } else {
            if (bArr3.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f37172d = bArr3;
        }
        byte[] bArr4 = bVar.f37180e;
        if (bArr4 == null) {
            this.f37173e = new byte[digestSize];
        } else {
            if (bArr4.length != digestSize) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f37173e = bArr4;
        }
        byte[] bArr5 = bVar.f37181f;
        if (bArr5 == null) {
            this.f37174f = new byte[digestSize];
        } else {
            if (bArr5.length != digestSize) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f37174f = bArr5;
        }
        BDS bds2 = bVar.f37182g;
        if (bds2 != null) {
            this.f37175g = bds2;
        } else if (bVar.f37177b >= (1 << sVar.getHeight()) - 2 || bArr4 == null || bArr2 == null) {
            this.f37175g = new BDS(sVar, bVar.f37177b);
        } else {
            this.f37175g = new BDS(sVar, bArr4, bArr2, (f) new f.b().build(), bVar.f37177b);
        }
    }
}
