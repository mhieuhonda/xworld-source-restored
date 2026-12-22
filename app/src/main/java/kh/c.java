package kh;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final c dilithium2 = new c("dilithium2", 2, false);
    public static final c dilithium3 = new c("dilithium3", 3, false);
    public static final c dilithium5 = new c("dilithium5", 5, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30141c;

    public c(String str, int i10, boolean z10) {
        this.f30140b = str;
        this.f30139a = i10;
        this.f30141c = z10;
    }

    public a a(SecureRandom secureRandom) {
        return new a(this.f30139a, secureRandom, this.f30141c);
    }

    public String getName() {
        return this.f30140b;
    }
}
