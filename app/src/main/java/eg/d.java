package eg;

/* JADX INFO: loaded from: classes7.dex */
public class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f24428b;

    public d(boolean z10, e eVar) {
        super(z10);
        this.f24428b = eVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        e eVar = this.f24428b;
        e parameters = ((d) obj).getParameters();
        return eVar == null ? parameters == null : eVar.equals(parameters);
    }

    public e getParameters() {
        return this.f24428b;
    }

    public int hashCode() {
        int i10 = !isPrivate() ? 1 : 0;
        e eVar = this.f24428b;
        return eVar != null ? i10 ^ eVar.hashCode() : i10;
    }
}
