package u;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ k0.e f46615Suddo;
    public final /* synthetic */ Exception Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ int f46616Sudif;

    public g(k0.e eVar, int i10, Exception exc) {
        this.f46615Suddo = eVar;
        this.f46616Sudif = i10;
        this.Sudfor = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46615Suddo.Sudcatch.Sudif(this.f46615Suddo, this.f46616Sudif, this.Sudfor);
    }
}
