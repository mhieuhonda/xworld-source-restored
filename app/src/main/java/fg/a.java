package fg;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.crypto.prng.X931SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f24860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24861b;

    /* JADX INFO: renamed from: fg.a$a, reason: collision with other inner class name */
    public class C0374a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24862a;

        public C0374a(int i10) {
            this.f24862a = i10;
        }

        @Override // fg.c
        public int entropySize() {
            return this.f24862a;
        }

        @Override // fg.c
        public byte[] getEntropy() {
            if (!(a.this.f24860a instanceof SP800SecureRandom) && !(a.this.f24860a instanceof X931SecureRandom)) {
                return a.this.f24860a.generateSeed((this.f24862a + 7) / 8);
            }
            byte[] bArr = new byte[(this.f24862a + 7) / 8];
            a.this.f24860a.nextBytes(bArr);
            return bArr;
        }

        @Override // fg.c
        public boolean isPredictionResistant() {
            return a.this.f24861b;
        }
    }

    public a(SecureRandom secureRandom, boolean z10) {
        this.f24860a = secureRandom;
        this.f24861b = z10;
    }

    @Override // fg.d
    public c get(int i10) {
        return new C0374a(i10);
    }
}
