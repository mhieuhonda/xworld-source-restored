package eg;

/* JADX INFO: loaded from: classes7.dex */
public class u extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.math.ec.i f24512c;

    public u(org.bouncycastle.math.ec.i iVar, p pVar) {
        super(false, pVar);
        this.f24512c = pVar.validatePublicPoint(iVar);
    }

    public org.bouncycastle.math.ec.i getQ() {
        return this.f24512c;
    }
}
