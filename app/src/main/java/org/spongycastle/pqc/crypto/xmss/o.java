package org.spongycastle.pqc.crypto.xmss;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends il.a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f37143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f37145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f37146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f37147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f37148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BDSStateMap f37149h;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f37150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f37151b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f37152c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f37153d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f37154e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f37155f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public BDSStateMap f37156g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[] f37157h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public s f37158i = null;

        public b(n nVar) {
            this.f37150a = nVar;
        }

        public o build() {
            return new o(this);
        }

        public b withBDSState(BDSStateMap bDSStateMap) {
            this.f37156g = bDSStateMap;
            return this;
        }

        public b withIndex(long j10) {
            this.f37151b = j10;
            return this;
        }

        public b withPrivateKey(byte[] bArr, s sVar) {
            this.f37157h = w.cloneArray(bArr);
            this.f37158i = sVar;
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f37154e = w.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f37155f = w.cloneArray(bArr);
            return this;
        }

        public b withSecretKeyPRF(byte[] bArr) {
            this.f37153d = w.cloneArray(bArr);
            return this;
        }

        public b withSecretKeySeed(byte[] bArr) {
            this.f37152c = w.cloneArray(bArr);
            return this;
        }
    }

    public long getIndex() {
        return this.f37144c;
    }

    public o getNextKey() {
        return new b(this.f37143b).withIndex(this.f37144c + 1).withSecretKeySeed(this.f37145d).withSecretKeyPRF(this.f37146e).withPublicSeed(this.f37147f).withRoot(this.f37148g).withBDSState(new BDSStateMap(this.f37149h, this.f37143b, getIndex(), this.f37147f, this.f37145d)).build();
    }

    public n getParameters() {
        return this.f37143b;
    }

    public byte[] getPublicSeed() {
        return w.cloneArray(this.f37147f);
    }

    public byte[] getRoot() {
        return w.cloneArray(this.f37148g);
    }

    public byte[] getSecretKeyPRF() {
        return w.cloneArray(this.f37146e);
    }

    public byte[] getSecretKeySeed() {
        return w.cloneArray(this.f37145d);
    }

    @Override // org.spongycastle.pqc.crypto.xmss.v
    public byte[] toByteArray() {
        int digestSize = this.f37143b.getDigestSize();
        int height = (this.f37143b.getHeight() + 7) / 8;
        byte[] bArr = new byte[height + digestSize + digestSize + digestSize + digestSize];
        w.copyBytesAtOffset(bArr, w.toBytesBigEndian(this.f37144c, height), 0);
        w.copyBytesAtOffset(bArr, this.f37145d, height);
        int i10 = height + digestSize;
        w.copyBytesAtOffset(bArr, this.f37146e, i10);
        int i11 = i10 + digestSize;
        w.copyBytesAtOffset(bArr, this.f37147f, i11);
        w.copyBytesAtOffset(bArr, this.f37148g, i11 + digestSize);
        try {
            return org.spongycastle.util.a.concatenate(bArr, w.serialize(this.f37149h));
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new RuntimeException("error serializing bds state");
        }
    }

    public o(b bVar) {
        BDSStateMap bDSStateMap;
        super(true);
        n nVar = bVar.f37150a;
        this.f37143b = nVar;
        if (nVar == null) {
            throw new NullPointerException("params == null");
        }
        int digestSize = nVar.getDigestSize();
        byte[] bArr = bVar.f37157h;
        if (bArr != null) {
            if (bVar.f37158i == null) {
                throw new NullPointerException("xmss == null");
            }
            int height = nVar.getHeight();
            int i10 = (height + 7) / 8;
            long jBytesToXBigEndian = w.bytesToXBigEndian(bArr, 0, i10);
            this.f37144c = jBytesToXBigEndian;
            if (!w.isIndexValid(height, jBytesToXBigEndian)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f37145d = w.extractBytesAtOffset(bArr, i10, digestSize);
            int i11 = i10 + digestSize;
            this.f37146e = w.extractBytesAtOffset(bArr, i11, digestSize);
            int i12 = i11 + digestSize;
            this.f37147f = w.extractBytesAtOffset(bArr, i12, digestSize);
            int i13 = i12 + digestSize;
            this.f37148g = w.extractBytesAtOffset(bArr, i13, digestSize);
            int i14 = i13 + digestSize;
            try {
                bDSStateMap = (BDSStateMap) w.deserialize(w.extractBytesAtOffset(bArr, i14, bArr.length - i14));
            } catch (IOException e10) {
                e10.printStackTrace();
                bDSStateMap = null;
            } catch (ClassNotFoundException e11) {
                e11.printStackTrace();
                bDSStateMap = null;
            }
            bDSStateMap.setXMSS(bVar.f37158i);
            this.f37149h = bDSStateMap;
            return;
        }
        this.f37144c = bVar.f37151b;
        byte[] bArr2 = bVar.f37152c;
        if (bArr2 == null) {
            this.f37145d = new byte[digestSize];
        } else {
            if (bArr2.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f37145d = bArr2;
        }
        byte[] bArr3 = bVar.f37153d;
        if (bArr3 == null) {
            this.f37146e = new byte[digestSize];
        } else {
            if (bArr3.length != digestSize) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f37146e = bArr3;
        }
        byte[] bArr4 = bVar.f37154e;
        if (bArr4 == null) {
            this.f37147f = new byte[digestSize];
        } else {
            if (bArr4.length != digestSize) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f37147f = bArr4;
        }
        byte[] bArr5 = bVar.f37155f;
        if (bArr5 == null) {
            this.f37148g = new byte[digestSize];
        } else {
            if (bArr5.length != digestSize) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f37148g = bArr5;
        }
        BDSStateMap bDSStateMap2 = bVar.f37156g;
        if (bDSStateMap2 != null) {
            this.f37149h = bDSStateMap2;
            return;
        }
        if (!w.isIndexValid(nVar.getHeight(), bVar.f37151b) || bArr4 == null || bArr2 == null) {
            this.f37149h = new BDSStateMap();
        } else {
            this.f37149h = new BDSStateMap(nVar, bVar.f37151b, bArr4, bArr2);
        }
    }
}
