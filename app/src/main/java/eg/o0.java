package eg;

/* JADX INFO: loaded from: classes7.dex */
public class o0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f24482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f24483b;

    public o0(u uVar, u uVar2) {
        if (uVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        }
        if (uVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        }
        if (!uVar.getParameters().equals(uVar2.getParameters())) {
            throw new IllegalArgumentException("Static and ephemeral public keys have different domain parameters");
        }
        this.f24482a = uVar;
        this.f24483b = uVar2;
    }

    public u getEphemeralPublicKey() {
        return this.f24483b;
    }

    public u getStaticPublicKey() {
        return this.f24482a;
    }
}
