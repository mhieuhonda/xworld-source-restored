package u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ k0.e f46608Suddo;
    public final /* synthetic */ int Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ o0.g f46609Sudif;

    public b(k0.e eVar, o0.g gVar, int i10) {
        this.f46608Suddo = eVar;
        this.f46609Sudif = gVar;
        this.Sudfor = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46608Suddo.Sudcatch.Suddo(this.f46608Suddo, this.f46609Sudif, this.Sudfor);
    }
}
