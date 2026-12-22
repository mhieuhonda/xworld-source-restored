package eg;

/* JADX INFO: loaded from: classes7.dex */
public class o implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f24480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f24481b;

    public o(u uVar, u uVar2) {
        if (uVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        }
        if (uVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        }
        if (!uVar.getParameters().equals(uVar2.getParameters())) {
            throw new IllegalArgumentException("static and ephemeral public keys have different domain parameters");
        }
        this.f24480a = uVar;
        this.f24481b = uVar2;
    }

    public u getEphemeralPublicKey() {
        return this.f24481b;
    }

    public u getStaticPublicKey() {
        return this.f24480a;
    }
}
