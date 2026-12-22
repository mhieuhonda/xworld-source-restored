package g0;

import Sudabstract.Sudfor;
import android.content.Context;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.GameInfo;
import tech.sud.gip.core.ISudGamePkgPreload;
import tech.sud.gip.core.ISudListenerPreloadMGPkg;
import tech.sud.gip.core.PkgDownloadStatus;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ISudGamePkgPreload {
    public static volatile v Sudfor;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final HashMap f24959Suddo = new HashMap();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final u f24960Sudif = new u(this);

    public v(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (ya.a.Sudfor == null) {
            ya.a.Sudfor = new ya.a(applicationContext);
        }
    }

    @Override // tech.sud.gip.core.ISudGamePkgPreload
    public final void cancelPreloadMGPkgList(List list) {
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Long l10 = (Long) it.next();
                if (l10 != null) {
                    long jLongValue = l10.longValue();
                    l lVar = (l) this.f24959Suddo.get(l10);
                    if (lVar != null) {
                        long j10 = lVar.Sudtry;
                        long j11 = lVar.Sudbyte;
                        PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_CANCELED;
                        lVar.Sudtry = j10;
                        lVar.Sudbyte = j11;
                        ArrayList arrayList = lVar.f24942Sudif;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((ISudListenerPreloadMGPkg) arrayList.get(i10)).onPreloadStatus(lVar.f24941Suddo, j10, j11, pkgDownloadStatus);
                        }
                        lVar.Sudfor = false;
                        lVar.f24942Sudif.clear();
                        u uVar = lVar.Sudcase;
                        if (uVar != null) {
                            uVar.f24958Suddo.f24959Suddo.remove(Long.valueOf(lVar.f24941Suddo));
                        }
                    }
                    String str = e.Sudint;
                    e eVar = b.f24923Suddo;
                    d dVarSuddo = eVar.Suddo(jLongValue);
                    if (dVarSuddo != null) {
                        Iterator it2 = dVarSuddo.Sudlong.iterator();
                        while (it2.hasNext()) {
                            c cVar = (c) it2.next();
                            Sudfor sudforSudif = cVar.Sudif();
                            if (sudforSudif == Sudfor.PreloadPackageCore || sudforSudif == Sudfor.PreloadPackageGamePackage) {
                                cVar.Suddo(dVarSuddo.Sudclass, dVarSuddo.Sudcatch, PkgDownloadStatus.PKG_DOWNLOAD_CANCELED);
                                it2.remove();
                            }
                        }
                        Iterator it3 = dVarSuddo.Sudelse.iterator();
                        while (it3.hasNext()) {
                            Sudfor sudfor = (Sudfor) it3.next();
                            if (sudfor == Sudfor.PreloadPackageCore || sudfor == Sudfor.PreloadPackageGamePackage) {
                                it3.remove();
                            }
                        }
                        if (dVarSuddo.Sudlong.size() == 0) {
                            dVarSuddo.Sudif();
                        }
                        eVar.Suddo();
                    }
                }
            }
        }
    }

    @Override // tech.sud.gip.core.ISudGamePkgPreload
    public final void pausePreloadMGPkgList(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l10 = (Long) it.next();
            if (l10 != null) {
                long jLongValue = l10.longValue();
                String str = e.Sudint;
                e eVar = b.f24923Suddo;
                d dVarSuddo = eVar.Suddo(jLongValue);
                if (dVarSuddo != null && !dVarSuddo.Sudint()) {
                    LogUtils.file("SudDownloadTask", "pauseDownload mgId:" + dVarSuddo.f24927Sudif + "  status:" + dVarSuddo.Sudcase);
                    SudLogger.d(d.Sudshort, "pauseDownload mgId:" + dVarSuddo.f24927Sudif + "  status:" + dVarSuddo.Sudcase);
                    y yVar = dVarSuddo.Sudvoid;
                    if (yVar != null) {
                        yVar.f24963Suddo.clear();
                        dVarSuddo.Sudvoid.cancel();
                        dVarSuddo.Sudvoid = null;
                    }
                    if (dVarSuddo.Sudnew()) {
                        dVarSuddo.Sudtry = 3;
                        dVarSuddo.f24926Suddo.Sudtry();
                    } else {
                        PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_PAUSE;
                        dVarSuddo.Sudcase = pkgDownloadStatus;
                        dVarSuddo.Sudconst = System.currentTimeMillis();
                        dVarSuddo.Suddo(pkgDownloadStatus);
                    }
                    eVar.Suddo();
                }
            }
        }
    }

    @Override // tech.sud.gip.core.ISudGamePkgPreload
    public final void preloadMGPkgList(Context context, List list, ISudListenerPreloadMGPkg iSudListenerPreloadMGPkg) {
        d dVar;
        if (list == null || list.size() == 0) {
            return;
        }
        String str = e.Sudint;
        e eVar = b.f24923Suddo;
        eVar.getClass();
        if (ThreadUtils.checkUIThread() && list.size() != 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Long l10 = (Long) list.get(size);
                if (l10 != null) {
                    long jLongValue = l10.longValue();
                    ArrayList arrayList = eVar.f24928Suddo;
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            dVar = null;
                            break;
                        }
                        Object obj = arrayList.get(i10);
                        i10++;
                        dVar = (d) obj;
                        if (dVar.f24927Sudif == jLongValue && !dVar.Sudint()) {
                            break;
                        }
                    }
                    if (dVar != null && eVar.f24928Suddo.remove(dVar)) {
                        eVar.f24928Suddo.add(0, dVar);
                    }
                }
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l11 = (Long) it.next();
            if (l11 != null) {
                long jLongValue2 = l11.longValue();
                l lVar = (l) this.f24959Suddo.get(l11);
                if (lVar == null) {
                    lVar = new l(jLongValue2);
                    if (iSudListenerPreloadMGPkg != null && !lVar.f24942Sudif.contains(iSudListenerPreloadMGPkg)) {
                        lVar.f24942Sudif.add(iSudListenerPreloadMGPkg);
                    }
                    lVar.Sudcase = this.f24960Sudif;
                    this.f24959Suddo.put(l11, lVar);
                } else if (iSudListenerPreloadMGPkg != null && !lVar.f24942Sudif.contains(iSudListenerPreloadMGPkg)) {
                    lVar.f24942Sudif.add(iSudListenerPreloadMGPkg);
                }
                if (!lVar.Sudfor) {
                    lVar.Sudfor = true;
                    long j10 = lVar.f24941Suddo;
                    f fVar = new f(lVar);
                    String str2 = d.c.f23803Suddo;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        po.x xVar = d.c.f23804Sudif;
                        if (xVar.f37839Suddo) {
                            GameInfo gameInfo = (GameInfo) xVar.f37837Sudbreak.get(Long.valueOf(j10));
                            if (gameInfo != null) {
                                fVar.onSuccess(gameInfo);
                            } else if (xVar.f37839Suddo) {
                                GameInfo gameInfo2 = (GameInfo) xVar.f37837Sudbreak.get(Long.valueOf(j10));
                                po.i.Sudfor.execute(new po.d(xVar, j10, xVar.f37838Sudchar, gameInfo2 != null ? gameInfo2.clientVersion : 0L, null, fVar));
                            } else {
                                fVar.onFailure(-10103, "Please call initSDK first successfully");
                            }
                        } else {
                            fVar.onFailure(-10103, "Please call initSDK first successfully");
                        }
                    } else {
                        fVar.onFailure(-1, "Please call on UI or Main thread");
                    }
                }
            }
        }
    }

    @Override // tech.sud.gip.core.ISudGamePkgPreload
    public final void resumePreloadMGPkgList(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l10 = (Long) it.next();
            if (l10 != null) {
                long jLongValue = l10.longValue();
                String str = e.Sudint;
                e eVar = b.f24923Suddo;
                d dVarSuddo = eVar.Suddo(jLongValue);
                if (dVarSuddo != null && dVarSuddo.Sudcase == PkgDownloadStatus.PKG_DOWNLOAD_PAUSE) {
                    PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
                    dVarSuddo.Sudcase = pkgDownloadStatus;
                    dVarSuddo.Sudconst = System.currentTimeMillis();
                    dVarSuddo.Suddo(pkgDownloadStatus);
                    eVar.Suddo();
                }
            }
        }
    }
}
