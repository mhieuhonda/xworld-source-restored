package oo;

import tech.sud.gip.core.ISudFSMMG;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34396Suddo;

    public f(u uVar) {
        this.f34396Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        g1.c cVar = new g1.c();
        cVar.f24968Suddo = "getGameCfg";
        cVar.f24969Sudif = System.currentTimeMillis();
        this.f34396Suddo.Suddo(cVar);
        ISudFSMMG iSudFSMMG = (ISudFSMMG) this.f34396Suddo.Sudfor.get();
        if (iSudFSMMG != null) {
            SudLogger.i(u.Sudvoid, "onGetGameCfg");
            LogUtils.file("SudFSMMGStateHandlerImpl", "onGetGameCfg");
            iSudFSMMG.onGetGameCfg(new s(this.f34396Suddo, aVar, cVar), str4);
        }
    }
}
