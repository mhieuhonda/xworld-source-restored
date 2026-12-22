package g0;

import Sudabstract.Sudfor;
import java.util.ArrayList;
import tech.sud.gip.core.GameInfo;
import tech.sud.gip.core.ISudListenerPreloadMGPkg;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public static final String f24940Sudchar = "SudGIP ".concat(l.class.getSimpleName());
    public long Sudbyte;
    public u Sudcase;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final long f24941Suddo;
    public final ab.a Sudint;
    public final ed.a Sudnew;
    public long Sudtry;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final ArrayList f24942Sudif = new ArrayList();
    public boolean Sudfor = false;

    public l(long j10) {
        this.f24941Suddo = j10;
        ya.a aVar = ya.a.Sudfor;
        if (aVar == null) {
            throw new IllegalStateException("SudGameRuntime hasn't been initialized");
        }
        this.Sudint = aVar.f47865Sudif;
        this.Sudnew = aVar.f47864Suddo;
    }

    public final void Suddo(final GameInfo gameInfo) {
        ed.a aVar = this.Sudnew;
        int i10 = gameInfo.engine;
        long j10 = gameInfo.mgId;
        String str = gameInfo.version;
        lb.b bVar = new lb.b() { // from class: g0.k
            @Override // lb.b
            public final void Suddo(boolean z10, String str2, boolean z11) {
                this.f24938a.Suddo(gameInfo, z10, str2, z11);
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

    public final void Suddo(int i10, String str) {
        ArrayList arrayList = this.f24942Sudif;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((ISudListenerPreloadMGPkg) obj).onPreloadFailure(this.f24941Suddo, i10, str);
        }
        this.Sudfor = false;
        this.f24942Sudif.clear();
        u uVar = this.Sudcase;
        if (uVar != null) {
            uVar.f24958Suddo.f24959Suddo.remove(Long.valueOf(this.f24941Suddo));
        }
    }

    public final void Suddo(GameInfo gameInfo, boolean z10, String str, boolean z11) {
        String str2;
        if (this.Sudfor) {
            String str3 = f24940Sudchar;
            SudLogger.d(str3, "preload isGameInstalled isInstalled=" + z10);
            if (z10) {
                LogUtils.file("SudGamePkgPreloadTask", "preload gamepackage is installed");
                SudLogger.d(str3, "preload gamepackage is installed");
                ArrayList arrayList = this.f24942Sudif;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((ISudListenerPreloadMGPkg) obj).onPreloadSuccess(this.f24941Suddo);
                }
                this.Sudfor = false;
                this.f24942Sudif.clear();
                u uVar = this.Sudcase;
                if (uVar != null) {
                    uVar.f24958Suddo.f24959Suddo.remove(Long.valueOf(this.f24941Suddo));
                    return;
                }
                return;
            }
            if (1 == gameInfo.engine) {
                str2 = gameInfo.eUrl;
            } else {
                str2 = "";
            }
            if (str2 != null && !str2.isEmpty()) {
                s.b bVar = new s.b();
                bVar.f45386Suddo = gameInfo.engine;
                bVar.f45387Sudif = Sudfor.PreloadPackageGamePackage;
                bVar.Sudfor = gameInfo.mgId;
                bVar.Sudint = str2;
                bVar.Sudnew = gameInfo.version;
                bVar.Sudtry = gameInfo.hash;
                e.a aVar = new e.a("checkoutGamePkg");
                aVar.Sudelse.put("engine", Integer.valueOf(gameInfo.engine));
                aVar.Sudelse.put("package_type", 4);
                aVar.Sudbyte = String.valueOf(gameInfo.mgId);
                ed.a aVar2 = this.Sudnew;
                j jVar = new j(this, aVar);
                aVar2.getClass();
                int i11 = bVar.f45386Suddo;
                if (1 == i11) {
                    aVar2.f24415Suddo.Suddo(bVar, jVar);
                    return;
                } else {
                    if (5 == i11) {
                        aVar2.f24416Sudif.Suddo(bVar, jVar);
                        return;
                    }
                    return;
                }
            }
            Suddo(-1, "null == gameInfo.eUrl || gameInfo.eUrl.isEmpty()");
        }
    }
}
