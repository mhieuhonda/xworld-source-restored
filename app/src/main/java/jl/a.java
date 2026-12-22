package jl;

import java.security.SecureRandom;
import org.spongycastle.crypto.prng.SP800SecureRandom;
import org.spongycastle.crypto.prng.X931SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f29764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29765b;

    /* JADX INFO: renamed from: jl.a$a, reason: collision with other inner class name */
    public class C0405a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f29766a;

        public C0405a(int i10) {
            this.f29766a = i10;
        }

        @Override // jl.c
        public int entropySize() {
            return this.f29766a;
        }

        @Override // jl.c
        public byte[] getEntropy() {
            if (!(a.this.f29764a instanceof SP800SecureRandom) && !(a.this.f29764a instanceof X931SecureRandom)) {
                return a.this.f29764a.generateSeed((this.f29766a + 7) / 8);
            }
            byte[] bArr = new byte[(this.f29766a + 7) / 8];
            a.this.f29764a.nextBytes(bArr);
            return bArr;
        }

        @Override // jl.c
        public boolean isPredictionResistant() {
            return a.this.f29765b;
        }
    }

    public a(SecureRandom secureRandom, boolean z10) {
        this.f29764a = secureRandom;
        this.f29765b = z10;
    }

    @Override // jl.d
    public c get(int i10) {
        return new C0405a(i10);
    }
}
