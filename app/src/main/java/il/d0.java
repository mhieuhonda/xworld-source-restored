package il;

/* JADX INFO: loaded from: classes7.dex */
public class d0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f25730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f25731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f25732c;

    public d0(q qVar, q qVar2) {
        this(qVar, qVar2, null);
    }

    public q getEphemeralPrivateKey() {
        return this.f25731b;
    }

    public r getEphemeralPublicKey() {
        return this.f25732c;
    }

    public q getStaticPrivateKey() {
        return this.f25730a;
    }

    public d0(q qVar, q qVar2, r rVar) {
        if (qVar == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        }
        if (qVar2 == null) {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
        m parameters = qVar.getParameters();
        if (!parameters.equals(qVar2.getParameters())) {
            throw new IllegalArgumentException("Static and ephemeral private keys have different domain parameters");
        }
        if (rVar == null) {
            rVar = new r(parameters.getG().multiply(qVar2.getD()), parameters);
        } else if (!parameters.equals(rVar.getParameters())) {
            throw new IllegalArgumentException("Ephemeral public key has different domain parameters");
        }
        this.f25730a = qVar;
        this.f25731b = qVar2;
        this.f25732c = rVar;
    }
}
