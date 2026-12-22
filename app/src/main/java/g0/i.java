package g0;

import java.util.ArrayList;
import tech.sud.gip.core.PkgDownloadStatus;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ Object f24934Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ n f24935Sudif;

    public i(n nVar, Object obj) {
        this.f24935Sudif = nVar;
        this.f24934Suddo = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LogUtils.file("SudDownloadTask", "PKG_DOWNLOAD_COMPLETED onCompleted mgId:" + this.f24935Sudif.f24947Sudif.f24949Suddo.f24927Sudif);
        d dVar = this.f24935Sudif.f24947Sudif.f24949Suddo;
        PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_COMPLETED;
        dVar.Sudcase = pkgDownloadStatus;
        dVar.Sudconst = System.currentTimeMillis();
        dVar.Suddo(pkgDownloadStatus);
        n nVar = this.f24935Sudif;
        d dVar2 = nVar.f24947Sudif.f24949Suddo;
        String str = nVar.f24946Suddo;
        Object obj = this.f24934Suddo;
        ArrayList arrayList = dVar2.Sudlong;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((c) arrayList.get(i10)).Suddo(str, dVar2.Sudcatch, obj, dVar2.f24924Sudbreak);
        }
        dVar2.Suddo();
    }
}
