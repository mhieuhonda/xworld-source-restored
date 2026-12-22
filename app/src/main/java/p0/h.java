package p0;

import tech.sud.gip.core.GameInfo;
import tech.sud.gip.core.ISudListenerGetMGInfo;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ISudListenerGetMGInfo {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ k f37350Suddo;

    public h(k kVar) {
        this.f37350Suddo = kVar;
    }

    public final void Suddo(boolean z10, String str, boolean z11) {
        SudLogger.d(k.Sudbyte, "isGameInstalled isInstalled=" + z10);
        if (z11 && a1.a.f83Suddo && d.c.Sudtry == 4) {
            this.f37350Suddo.Sudint.isInstalled = false;
        } else {
            GameInfo gameInfo = this.f37350Suddo.Sudint;
            gameInfo.gamePath = str;
            gameInfo.isInstalled = z10;
        }
        this.f37350Suddo.f37354Suddo.Suddo(1);
    }

    @Override // tech.sud.gip.core.ISudListenerGetMGInfo
    public final void onFailure(int i10, String str) {
        LogUtils.file("SudGameLoadingStageGetMGInfo", "getMGInfo failure retCode=" + i10 + " retMsg=" + str);
        SudLogger.e(k.Sudbyte, "getMGInfo failure retCode=" + i10 + " retMsg=" + str);
        k kVar = this.f37350Suddo;
        if (kVar.Sudnew) {
            return;
        }
        kVar.f37354Suddo.Suddo(1, i10, str);
    }

    @Override // tech.sud.gip.core.ISudListenerGetMGInfo
    public final void onSuccess(GameInfo gameInfo) {
        SudLogger.d(k.Sudbyte, "getMGInfo success " + gameInfo.toString());
        k kVar = this.f37350Suddo;
        kVar.Sudint = gameInfo;
        if (kVar.Sudnew) {
            return;
        }
        int i10 = gameInfo.engine;
        if (1 != i10) {
            this.f37350Suddo.f37354Suddo.Suddo(1, -10100, String.format("This sdk not support engine=%d unityFrameworkType=%d of game runtime.", Integer.valueOf(i10), Integer.valueOf(this.f37350Suddo.Sudint.unityFrameworkType)));
            return;
        }
        ed.a aVar = kVar.Sudfor;
        long j10 = gameInfo.mgId;
        String str = gameInfo.version;
        lb.b bVar = new lb.b() { // from class: p0.g
            @Override // lb.b
            public final void Suddo(boolean z10, String str2, boolean z11) {
                this.f37349a.Suddo(z10, str2, z11);
            }
        };
        if (1 == i10) {
            aVar.f24415Suddo.Suddo(i10, j10, str, bVar);
        } else if (5 == i10) {
            aVar.f24416Sudif.Suddo(i10, j10, str, bVar);
        } else {
            aVar.getClass();
        }
    }
}
