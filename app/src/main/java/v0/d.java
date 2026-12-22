package v0;

import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ e f46933Suddo;

    public d(e eVar) {
        this.f46933Suddo = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LogUtils.file("LoadGameStatsManager", "onPauseMG");
        e eVar = this.f46933Suddo;
        eVar.Sudbyte = true;
        eVar.Suddo(false);
    }
}
