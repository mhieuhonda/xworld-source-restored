package eg;

/* JADX INFO: loaded from: classes7.dex */
public class n implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f24474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f24475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f24476c;

    public n(t tVar, t tVar2) {
        this(tVar, tVar2, null);
    }

    public t getEphemeralPrivateKey() {
        return this.f24475b;
    }

    public u getEphemeralPublicKey() {
        return this.f24476c;
    }

    public t getStaticPrivateKey() {
        return this.f24474a;
    }

    public n(t tVar, t tVar2, u uVar) {
        if (tVar == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        }
        if (tVar2 == null) {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
        p parameters = tVar.getParameters();
        if (!parameters.equals(tVar2.getParameters())) {
            throw new IllegalArgumentException("static and ephemeral private keys have different domain parameters");
        }
        if (uVar == null) {
            uVar = new u(new org.bouncycastle.math.ec.k().multiply(parameters.getG(), tVar2.getD()), parameters);
        } else if (!parameters.equals(uVar.getParameters())) {
            throw new IllegalArgumentException("ephemeral public key has different domain parameters");
        }
        this.f24474a = tVar;
        this.f24475b = tVar2;
        this.f24476c = uVar;
    }
}
