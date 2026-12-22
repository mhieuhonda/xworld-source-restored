package sl;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.math.ec.g f45661b;

    public f(org.spongycastle.math.ec.g gVar, d dVar) {
        super(dVar);
        if (gVar.getCurve() != null) {
            this.f45661b = gVar.normalize();
        } else {
            this.f45661b = gVar;
        }
    }

    public org.spongycastle.math.ec.g getQ() {
        return this.f45661b;
    }
}
