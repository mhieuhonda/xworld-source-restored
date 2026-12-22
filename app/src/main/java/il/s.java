package il;

/* JADX INFO: loaded from: classes7.dex */
public class s extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f25778b;

    public s(boolean z10, t tVar) {
        super(z10);
        this.f25778b = tVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        t tVar = this.f25778b;
        return tVar == null ? sVar.getParameters() == null : tVar.equals(sVar.getParameters());
    }

    public t getParameters() {
        return this.f25778b;
    }

    public int hashCode() {
        t tVar = this.f25778b;
        if (tVar != null) {
            return tVar.hashCode();
        }
        return 0;
    }
}
