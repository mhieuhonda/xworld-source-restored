package bb;

import g0.n;
import java.io.File;
import t.f;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements u0.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ c f16171Suddo;

    public b(c cVar) {
        this.f16171Suddo = cVar;
    }

    @Override // u0.c
    public final void Suddo(final File file, final long j10, final Object obj, final n nVar) {
        if (file == null || !this.f16171Suddo.Suddo(obj)) {
            nVar.Suddo(null);
            return;
        }
        final String absolutePath = file.getAbsolutePath();
        LogUtils.file("RealSudGameCoreManager", "processor onDownloadSuccess:" + absolutePath);
        t0.a.f45812Suddo.execute(new Runnable() { // from class: bb.a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f16165a.Suddo(absolutePath, file, j10, obj, nVar);
            }
        });
    }

    public final /* synthetic */ void Suddo(String str, File file, long j10, Object obj, u0.a aVar) throws Throwable {
        LogUtils.file("RealSudGameCoreManager", "processor onDownloadSuccess beginUnzip file:");
        d dVar = new d();
        c.d dVarSuddo = f.Suddo(str, this.f16171Suddo.Sudfor);
        LogUtils.file("RealSudGameCoreManager", "processor onDownloadSuccess unzipResult:" + dVarSuddo + "  path:" + file.getAbsolutePath() + "  _sudPathCache:" + this.f16171Suddo.Sudfor);
        if (dVarSuddo.f16343Suddo == 0) {
            c.d dVarSuddo2 = this.f16171Suddo.Suddo();
            LogUtils.file("RealSudGameCoreManager", "processor onDownloadSuccess copyRuntimeResult:" + dVarSuddo2);
            if (dVarSuddo2.f16343Suddo == 0) {
                this.f16171Suddo.Suddo(j10, obj, dVar);
            }
        }
        t.a.Sudfor(this.f16171Suddo.Sudfor);
        ((n) aVar).Suddo(dVar);
    }
}
