package org.bouncycastle.crypto.engines;

import eg.l0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.i;

/* JADX INFO: loaded from: classes7.dex */
public class e extends d implements org.bouncycastle.crypto.d {
    protected static final int BLOCK_SIZE = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f35270n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f35271o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f35272p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35273q;

    public e() {
        i.checkConstraints(new zf.b(getAlgorithmName(), a()));
    }

    public final int a() {
        int[] iArr = this.f35270n;
        return (iArr == null || iArr != this.f35272p) ? 112 : 80;
    }

    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public String getAlgorithmName() {
        return "DESede";
    }

    @Override // org.bouncycastle.crypto.d
    public int getBlockSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void init(boolean z10, org.bouncycastle.crypto.f fVar) {
        if (!(fVar instanceof l0)) {
            throw new IllegalArgumentException("invalid parameter passed to DESede init - " + fVar.getClass().getName());
        }
        byte[] key = ((l0) fVar).getKey();
        if (key.length != 24 && key.length != 16) {
            throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
        }
        this.f35273q = z10;
        byte[] bArr = new byte[8];
        System.arraycopy(key, 0, bArr, 0, 8);
        this.f35270n = generateWorkingKey(z10, bArr);
        byte[] bArr2 = new byte[8];
        System.arraycopy(key, 8, bArr2, 0, 8);
        this.f35271o = generateWorkingKey(!z10, bArr2);
        if (key.length == 24) {
            byte[] bArr3 = new byte[8];
            System.arraycopy(key, 16, bArr3, 0, 8);
            this.f35272p = generateWorkingKey(z10, bArr3);
        } else {
            this.f35272p = this.f35270n;
        }
        i.checkConstraints(new zf.b(getAlgorithmName(), a(), fVar, g.a(this.f35273q)));
    }

    @Override // org.bouncycastle.crypto.d
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.f35270n;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        byte[] bArr3 = new byte[8];
        if (this.f35273q) {
            desFunc(iArr, bArr, i10, bArr3, 0);
            desFunc(this.f35271o, bArr3, 0, bArr3, 0);
            desFunc(this.f35272p, bArr3, 0, bArr2, i11);
        } else {
            desFunc(this.f35272p, bArr, i10, bArr3, 0);
            desFunc(this.f35271o, bArr3, 0, bArr3, 0);
            desFunc(this.f35270n, bArr3, 0, bArr2, i11);
        }
        return 8;
    }

    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void reset() {
    }
}
