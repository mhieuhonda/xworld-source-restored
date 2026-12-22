package dh;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.math.ec.i f24229b;

    public f(org.bouncycastle.math.ec.i iVar, d dVar) {
        super(dVar);
        if (iVar.getCurve() != null) {
            this.f24229b = iVar.normalize();
        } else {
            this.f24229b = iVar;
        }
    }

    public org.bouncycastle.math.ec.i getQ() {
        return this.f24229b;
    }
}
