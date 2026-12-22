package nh;

import eg.l0;
import org.bouncycastle.crypto.digests.m;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33946b;

    public static class a extends c {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // nh.c
        public short[] a(byte[] bArr) {
            int i10 = this.f33945a;
            short[] sArr = new short[i10 * i10];
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[16];
            org.bouncycastle.crypto.engines.a aVar = new org.bouncycastle.crypto.engines.a();
            aVar.init(true, new l0(bArr));
            for (int i11 = 0; i11 < this.f33945a; i11++) {
                n.shortToLittleEndian((short) i11, bArr2, 0);
                for (int i12 = 0; i12 < this.f33945a; i12 += 8) {
                    n.shortToLittleEndian((short) i12, bArr2, 2);
                    aVar.processBlock(bArr2, 0, bArr3, 0);
                    for (int i13 = 0; i13 < 8; i13++) {
                        sArr[(this.f33945a * i11) + i12 + i13] = (short) (n.littleEndianToShort(bArr3, i13 * 2) & (this.f33946b - 1));
                    }
                }
            }
            return sArr;
        }
    }

    public static class b extends c {
        public b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // nh.c
        public short[] a(byte[] bArr) {
            int i10 = this.f33945a;
            short[] sArr = new short[i10 * i10];
            int i11 = (i10 * 16) / 8;
            byte[] bArr2 = new byte[i11];
            int length = bArr.length + 2;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr3, 2, bArr.length);
            m mVar = new m(128);
            for (short s10 = 0; s10 < this.f33945a; s10 = (short) (s10 + 1)) {
                n.shortToLittleEndian(s10, bArr3, 0);
                mVar.update(bArr3, 0, length);
                mVar.doFinal(bArr2, 0, i11);
                short s11 = 0;
                while (true) {
                    int i12 = this.f33945a;
                    if (s11 < i12) {
                        sArr[(i12 * s10) + s11] = (short) (n.littleEndianToShort(bArr2, s11 * 2) & (this.f33946b - 1));
                        s11 = (short) (s11 + 1);
                    }
                }
            }
            return sArr;
        }
    }

    public c(int i10, int i11) {
        this.f33945a = i10;
        this.f33946b = i11;
    }

    public abstract short[] a(byte[] bArr);
}
