package oo;

import tech.sud.gip.core.ISudFSMMG;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34405Suddo;

    public q(u uVar) {
        this.f34405Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        ISudFSMMG iSudFSMMG = (ISudFSMMG) this.f34405Suddo.Sudfor.get();
        if (iSudFSMMG != null) {
            LogUtils.file("SudFSMMGStateHandlerImpl", "onGameStarted");
            SudLogger.i(u.Sudvoid, "onGameStarted");
            iSudFSMMG.onGameStarted();
        }
        aVar.success("{\"ret_code\":0, \"ret_msg\":\"success\"}");
    }
}
