package org.bouncycastle.jcajce.provider.drbg;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class d implements fg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f35455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35456b;

    public class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f35458b;

        public a(int i10) {
            this.f35458b = i10;
            this.f35457a = (i10 + 7) / 8;
        }

        @Override // org.bouncycastle.jcajce.provider.drbg.c, fg.c
        public int entropySize() {
            return this.f35458b;
        }

        @Override // org.bouncycastle.jcajce.provider.drbg.c, fg.c
        public byte[] getEntropy() {
            try {
                return getEntropy(0L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("initial entropy fetch interrupted");
            }
        }

        @Override // org.bouncycastle.jcajce.provider.drbg.c, fg.c
        public boolean isPredictionResistant() {
            return d.this.f35456b;
        }

        @Override // org.bouncycastle.jcajce.provider.drbg.c
        public byte[] getEntropy(long j10) throws InterruptedException {
            int i10;
            int i11 = this.f35457a;
            byte[] bArr = new byte[i11];
            int i12 = 0;
            while (true) {
                i10 = this.f35457a;
                if (i12 >= i10 / 8) {
                    break;
                }
                d.d(j10);
                byte[] bArrGenerateSeed = d.this.f35455a.generateSeed(8);
                System.arraycopy(bArrGenerateSeed, 0, bArr, i12 * 8, bArrGenerateSeed.length);
                i12++;
            }
            int i13 = i10 - ((i10 / 8) * 8);
            if (i13 != 0) {
                d.d(j10);
                byte[] bArrGenerateSeed2 = d.this.f35455a.generateSeed(i13);
                System.arraycopy(bArrGenerateSeed2, 0, bArr, i11 - bArrGenerateSeed2.length, bArrGenerateSeed2.length);
            }
            return bArr;
        }
    }

    public d(SecureRandom secureRandom, boolean z10) {
        this.f35455a = secureRandom;
        this.f35456b = z10;
    }

    public static void d(long j10) throws InterruptedException {
        if (j10 != 0) {
            Thread.sleep(j10);
        }
    }

    @Override // fg.d
    public fg.c get(int i10) {
        return new a(i10);
    }
}
