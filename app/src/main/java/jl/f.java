package jl;

import java.security.SecureRandom;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.o;
import org.spongycastle.crypto.prng.SP800SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f29768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f29769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f29770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29772e;

    public static class a implements jl.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f29774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f29775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29776d;

        public a(org.spongycastle.crypto.e eVar, int i10, byte[] bArr, byte[] bArr2, int i11) {
            this.f29773a = i10;
            this.f29774b = bArr;
            this.f29775c = bArr2;
            this.f29776d = i11;
        }

        @Override // jl.b
        public kl.d get(jl.c cVar) {
            return new kl.a(null, this.f29773a, this.f29776d, cVar, this.f29775c, this.f29774b);
        }
    }

    public static class b implements jl.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f29777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f29778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f29779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29780d;

        public b(o oVar, byte[] bArr, byte[] bArr2, int i10) {
            this.f29777a = oVar;
            this.f29778b = bArr;
            this.f29779c = bArr2;
            this.f29780d = i10;
        }

        @Override // jl.b
        public kl.d get(jl.c cVar) {
            return new kl.b(this.f29777a, this.f29780d, cVar, this.f29779c, this.f29778b);
        }
    }

    public static class c implements jl.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f29781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f29782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f29783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29784d;

        public c(l lVar, byte[] bArr, byte[] bArr2, int i10) {
            this.f29781a = lVar;
            this.f29782b = bArr;
            this.f29783c = bArr2;
            this.f29784d = i10;
        }

        @Override // jl.b
        public kl.d get(jl.c cVar) {
            return new kl.c(this.f29781a, this.f29784d, cVar, this.f29783c, this.f29782b);
        }
    }

    public f() {
        this(new SecureRandom(), false);
    }

    public SP800SecureRandom buildCTR(org.spongycastle.crypto.e eVar, int i10, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f29768a, this.f29769b.get(this.f29772e), new a(eVar, i10, bArr, this.f29770c, this.f29771d), z10);
    }

    public SP800SecureRandom buildHMAC(o oVar, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f29768a, this.f29769b.get(this.f29772e), new b(oVar, bArr, this.f29770c, this.f29771d), z10);
    }

    public SP800SecureRandom buildHash(l lVar, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f29768a, this.f29769b.get(this.f29772e), new c(lVar, bArr, this.f29770c, this.f29771d), z10);
    }

    public f setEntropyBitsRequired(int i10) {
        this.f29772e = i10;
        return this;
    }

    public f setPersonalizationString(byte[] bArr) {
        this.f29770c = bArr;
        return this;
    }

    public f setSecurityStrength(int i10) {
        this.f29771d = i10;
        return this;
    }

    public f(SecureRandom secureRandom, boolean z10) {
        this.f29771d = 256;
        this.f29772e = 256;
        this.f29768a = secureRandom;
        this.f29769b = new jl.a(secureRandom, z10);
    }

    public f(d dVar) {
        this.f29771d = 256;
        this.f29772e = 256;
        this.f29768a = null;
        this.f29769b = dVar;
    }
}
