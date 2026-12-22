package oo;

import tech.sud.gip.core.ISudFSMMG;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34399Suddo;

    public j(u uVar) {
        this.f34399Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        ISudFSMMG iSudFSMMG = (ISudFSMMG) this.f34399Suddo.Sudfor.get();
        if (iSudFSMMG != null) {
            SudLogger.i(u.Sudvoid, "onExpireCode");
            LogUtils.file("SudFSMMGStateHandlerImpl", "onExpireCode");
            iSudFSMMG.onExpireCode(aVar, str4);
        }
    }
}
