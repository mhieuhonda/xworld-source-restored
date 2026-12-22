package f;

import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ g f24598Suddo;

    public b(g gVar) {
        this.f24598Suddo = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SudLogger.d(this.f24598Suddo.f24606Suddo, "delayGetGateTokenTask run");
        LogUtils.file("SudGIPWebSocket", "delayGetGateTokenTask run");
        this.f24598Suddo.Suddo();
    }
}
