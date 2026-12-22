package eg;

/* JADX INFO: loaded from: classes7.dex */
public class n0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f24477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f24478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f24479c;

    public n0(t tVar, t tVar2) {
        this(tVar, tVar2, null);
    }

    public t getEphemeralPrivateKey() {
        return this.f24478b;
    }

    public u getEphemeralPublicKey() {
        return this.f24479c;
    }

    public t getStaticPrivateKey() {
        return this.f24477a;
    }

    public n0(t tVar, t tVar2, u uVar) {
        if (tVar == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        }
        if (tVar2 == null) {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
        p parameters = tVar.getParameters();
        if (!parameters.equals(tVar2.getParameters())) {
            throw new IllegalArgumentException("Static and ephemeral private keys have different domain parameters");
        }
        if (uVar == null) {
            uVar = new u(new org.bouncycastle.math.ec.k().multiply(parameters.getG(), tVar2.getD()), parameters);
        } else if (!parameters.equals(uVar.getParameters())) {
            throw new IllegalArgumentException("Ephemeral public key has different domain parameters");
        }
        this.f24477a = tVar;
        this.f24478b = tVar2;
        this.f24479c = uVar;
    }
}
