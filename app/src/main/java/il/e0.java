package il;

/* JADX INFO: loaded from: classes7.dex */
public class e0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f25734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f25735b;

    public e0(r rVar, r rVar2) {
        if (rVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        }
        if (rVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        }
        if (!rVar.getParameters().equals(rVar2.getParameters())) {
            throw new IllegalArgumentException("Static and ephemeral public keys have different domain parameters");
        }
        this.f25734a = rVar;
        this.f25735b = rVar2;
    }

    public r getEphemeralPublicKey() {
        return this.f25735b;
    }

    public r getStaticPublicKey() {
        return this.f25734a;
    }
}
