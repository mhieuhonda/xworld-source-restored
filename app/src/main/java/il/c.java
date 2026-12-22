package il;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f25721b;

    public c(boolean z10, d dVar) {
        super(z10);
        this.f25721b = dVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        d dVar = this.f25721b;
        return dVar == null ? cVar.getParameters() == null : dVar.equals(cVar.getParameters());
    }

    public d getParameters() {
        return this.f25721b;
    }

    public int hashCode() {
        int i10 = !isPrivate() ? 1 : 0;
        d dVar = this.f25721b;
        return dVar != null ? i10 ^ dVar.hashCode() : i10;
    }
}
