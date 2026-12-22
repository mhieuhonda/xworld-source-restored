package tech.sud.gip.asr.base;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ d f46092Suddo;

    public b(d dVar) {
        this.f46092Suddo = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46092Suddo.Suddo();
        d dVar = this.f46092Suddo;
        dVar.Sudgoto.removeCallbacks(dVar.Sudelse);
        dVar.Sudgoto.postDelayed(dVar.Sudelse, 10000L);
    }
}
