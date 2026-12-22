package org.spongycastle.jcajce.provider.drbg;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jl.c;
import jl.d;
import jl.f;
import org.spongycastle.crypto.digests.k;
import org.spongycastle.crypto.prng.SP800SecureRandom;
import org.spongycastle.util.Strings;
import org.spongycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public class DRBG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[][] f36904a = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f36905b = g();

    public static class CoreSecureRandom extends SecureRandom {
        public CoreSecureRandom() {
            super((SecureRandomSpi) DRBG.f36905b[1], (Provider) DRBG.f36905b[0]);
        }
    }

    public static class Default extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.d(true);

        @Override // java.security.SecureRandomSpi
        public byte[] engineGenerateSeed(int i10) {
            return random.generateSeed(i10);
        }

        @Override // java.security.SecureRandomSpi
        public void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.d(false);

        @Override // java.security.SecureRandomSpi
        public byte[] engineGenerateSeed(int i10) {
            return random.generateSeed(i10);
        }

        @Override // java.security.SecureRandomSpi
        public void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    public static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36913a;

        public a(String str) {
            this.f36913a = str;
        }

        @Override // java.security.PrivilegedAction
        public d run() {
            try {
                return (d) org.spongycastle.jcajce.provider.symmetric.util.a.loadClass(DRBG.class, this.f36913a).newInstance();
            } catch (Exception e10) {
                throw new IllegalStateException("entropy source " + this.f36913a + " not created: " + e10.getMessage(), e10);
            }
        }
    }

    public static SecureRandom d(boolean z10) {
        if (System.getProperty("org.spongycastle.drbg.entropysource") == null) {
            HybridSecureRandom hybridSecureRandom = new HybridSecureRandom();
            return new f(hybridSecureRandom, true).setPersonalizationString(z10 ? h(hybridSecureRandom.generateSeed(16)) : i(hybridSecureRandom.generateSeed(16))).buildHash(new k(), hybridSecureRandom.generateSeed(32), z10);
        }
        d dVarE = e();
        c cVar = dVarE.get(128);
        return new f(dVarE).setPersonalizationString(z10 ? h(cVar.getEntropy()) : i(cVar.getEntropy())).buildHash(new k(), org.spongycastle.util.a.concatenate(cVar.getEntropy(), cVar.getEntropy()), z10);
    }

    public static d e() {
        return (d) AccessController.doPrivileged(new a(System.getProperty("org.spongycastle.drbg.entropysource")));
    }

    public static SecureRandom f() {
        return f36905b != null ? new CoreSecureRandom() : new SecureRandom();
    }

    public static final Object[] g() {
        int i10 = 0;
        while (true) {
            String[][] strArr = f36904a;
            if (i10 >= strArr.length) {
                return null;
            }
            String[] strArr2 = strArr[i10];
            try {
                return new Object[]{Class.forName(strArr2[0]).newInstance(), Class.forName(strArr2[1]).newInstance()};
            } catch (Throwable unused) {
                i10++;
            }
        }
    }

    public static byte[] h(byte[] bArr) {
        return org.spongycastle.util.a.concatenate(Strings.toByteArray("Default"), bArr, i.longToBigEndian(Thread.currentThread().getId()), i.longToBigEndian(System.currentTimeMillis()));
    }

    public static byte[] i(byte[] bArr) {
        return org.spongycastle.util.a.concatenate(Strings.toByteArray("Nonce"), bArr, i.longToLittleEndian(Thread.currentThread().getId()), i.longToLittleEndian(System.currentTimeMillis()));
    }

    public static class HybridSecureRandom extends SecureRandom {
        private final SecureRandom baseRandom;
        private final SP800SecureRandom drbg;
        private final AtomicInteger samples;
        private final AtomicBoolean seedAvailable;

        public class a implements d {
            public a() {
            }

            @Override // jl.d
            public c get(int i10) {
                return HybridSecureRandom.this.new b(i10);
            }
        }

        public class b implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f36907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final AtomicReference f36908b = new AtomicReference();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final AtomicBoolean f36909c = new AtomicBoolean(false);

            public class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f36911a;

                public a(int i10) {
                    this.f36911a = i10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.this.f36908b.set(HybridSecureRandom.this.baseRandom.generateSeed(this.f36911a));
                    HybridSecureRandom.this.seedAvailable.set(true);
                }
            }

            public b(int i10) {
                this.f36907a = (i10 + 7) / 8;
            }

            @Override // jl.c
            public int entropySize() {
                return this.f36907a * 8;
            }

            @Override // jl.c
            public byte[] getEntropy() {
                byte[] bArrGenerateSeed = (byte[]) this.f36908b.getAndSet(null);
                if (bArrGenerateSeed == null || bArrGenerateSeed.length != this.f36907a) {
                    bArrGenerateSeed = HybridSecureRandom.this.baseRandom.generateSeed(this.f36907a);
                } else {
                    this.f36909c.set(false);
                }
                if (!this.f36909c.getAndSet(true)) {
                    new Thread(new a(this.f36907a)).start();
                }
                return bArrGenerateSeed;
            }

            @Override // jl.c
            public boolean isPredictionResistant() {
                return true;
            }
        }

        public HybridSecureRandom() {
            super(null, null);
            this.seedAvailable = new AtomicBoolean(false);
            this.samples = new AtomicInteger(0);
            SecureRandom secureRandomF = DRBG.f();
            this.baseRandom = secureRandomF;
            this.drbg = new f(new a()).setPersonalizationString(Strings.toByteArray("Bouncy Castle Hybrid Entropy Source")).buildHMAC(new hl.a(new k()), secureRandomF.generateSeed(32), false);
        }

        @Override // java.security.SecureRandom
        public byte[] generateSeed(int i10) {
            byte[] bArr = new byte[i10];
            if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed(null);
            }
            this.drbg.nextBytes(bArr);
            return bArr;
        }

        @Override // java.security.SecureRandom
        public void setSeed(byte[] bArr) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(bArr);
            }
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void setSeed(long j10) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(j10);
            }
        }
    }
}
