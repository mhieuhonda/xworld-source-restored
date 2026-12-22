package eg;

/* JADX INFO: loaded from: classes7.dex */
public class r extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f24497b;

    public r(boolean z10, p pVar) {
        super(z10);
        if (pVar == null) {
            throw new NullPointerException("'parameters' cannot be null");
        }
        this.f24497b = pVar;
    }

    public p getParameters() {
        return this.f24497b;
    }
}
