package u;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ k0.e f46618Suddo;
    public final /* synthetic */ long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ int f46619Sudif;

    public i(k0.e eVar, int i10, long j10) {
        this.f46618Suddo = eVar;
        this.f46619Sudif = i10;
        this.Sudfor = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46618Suddo.Sudcatch.Suddo(this.f46618Suddo, this.f46619Sudif, this.Sudfor);
    }
}
