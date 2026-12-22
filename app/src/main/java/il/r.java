package il;

/* JADX INFO: loaded from: classes7.dex */
public class r extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.spongycastle.math.ec.g f25777c;

    public r(org.spongycastle.math.ec.g gVar, m mVar) {
        super(false, mVar);
        this.f25777c = a(gVar);
    }

    public final org.spongycastle.math.ec.g a(org.spongycastle.math.ec.g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("point has null value");
        }
        if (gVar.isInfinity()) {
            throw new IllegalArgumentException("point at infinity");
        }
        org.spongycastle.math.ec.g gVarNormalize = gVar.normalize();
        if (gVarNormalize.isValid()) {
            return gVarNormalize;
        }
        throw new IllegalArgumentException("point not on curve");
    }

    public org.spongycastle.math.ec.g getQ() {
        return this.f25777c;
    }
}
