package v0;

import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ e f46932Suddo;

    public c(e eVar) {
        this.f46932Suddo = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LogUtils.file("LoadGameStatsManager", "onResumeMG");
        e eVar = this.f46932Suddo;
        eVar.Sudbyte = false;
        eVar.Suddo(false);
    }
}
