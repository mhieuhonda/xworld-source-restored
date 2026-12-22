package g0;

import tech.sud.gip.core.GameInfo;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g implements za.a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ GameInfo f24931Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ l f24932Sudif;

    public g(l lVar, GameInfo gameInfo) {
        this.f24932Sudif = lVar;
        this.f24931Suddo = gameInfo;
    }

    @Override // za.a
    public final void Suddo(String str) {
        this.f24932Sudif.Suddo(-1, str);
    }

    @Override // za.a
    public final void Sudif(String str) {
        if (this.f24932Sudif.Sudfor) {
            LogUtils.file("SudGamePkgPreloadTask", "isCoreInstalled isInstalled=true");
            String str2 = l.f24940Sudchar;
            SudLogger.d(str2, "isCoreInstalled isInstalled=true");
            LogUtils.file("SudGamePkgPreloadTask", "preload core is installed");
            SudLogger.d(str2, "preload core is installed");
            this.f24932Sudif.Suddo(this.f24931Suddo);
        }
    }
}
