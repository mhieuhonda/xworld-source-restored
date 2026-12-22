package u;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ k0.e f46621Suddo;
    public final /* synthetic */ long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ int f46622Sudif;

    public k(k0.e eVar, int i10, long j10) {
        this.f46621Suddo = eVar;
        this.f46622Sudif = i10;
        this.Sudfor = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46621Suddo.Sudcatch.Sudif(this.f46621Suddo, this.f46622Sudif, this.Sudfor);
    }
}
