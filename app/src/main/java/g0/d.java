package g0;

import Sudabstract.Sudfor;
import com.google.common.net.HttpHeaders;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import tech.sud.gip.core.PkgDownloadStatus;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final String Sudshort = "SudGIP ".concat(d.class.getSimpleName());

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public final vo.e f24924Sudbreak;
    public final s.b Sudbyte;
    public long Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public u0.c f24925Sudchar;
    public long Sudclass;
    public long Sudconst;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final k0.e f24926Suddo;
    public final ArrayList Sudelse;
    public int Sudfinal;
    public final int Sudfloat;
    public final long Sudfor;
    public final WeakReference Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final long f24927Sudif;
    public final String Sudint;
    public final ArrayList Sudlong;
    public final String Sudnew;
    public w Sudthis;
    public y Sudvoid;
    public int Sudtry = 1;
    public PkgDownloadStatus Sudcase = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;

    public d(s.b bVar, long j10, String str, String str2, x xVar) {
        ArrayList arrayList = new ArrayList();
        this.Sudelse = arrayList;
        this.Sudlong = new ArrayList();
        this.Sudcatch = 0L;
        this.Sudclass = 0L;
        this.Sudfloat = 3;
        this.Sudbyte = bVar;
        k0.d dVar = new k0.d(bVar.Sudint, str, str2);
        dVar.Sudgoto = 300;
        dVar.Sudnew = 10;
        dVar.Sudtry = 8192;
        dVar.Sudbyte = 32768;
        dVar.Sudcase = 65536;
        dVar.f29819Sudchar = androidx.credentials.o.PRIORITY_DEFAULT;
        dVar.f29818Sudbreak = 1;
        dVar.Sudelse = true;
        dVar.Sudthis = false;
        dVar.Suddo(HttpHeaders.REFERER, d.d.Sudif(t.j.Suddo(UUID.randomUUID().toString())));
        dVar.Suddo("sud-device-brand", t.g.Suddo(t.h.Suddo()));
        dVar.Suddo("sud-os-version", t.h.Sudif());
        dVar.Suddo("sud-device-id", t.h.Sudfor());
        vo.e eVar = new vo.e();
        this.f24924Sudbreak = eVar;
        if (dVar.Sudint == null) {
            dVar.Sudint = new HashMap();
        }
        dVar.Sudint.put(vo.e.class, eVar);
        this.f24926Suddo = new k0.e(dVar.f29820Suddo, dVar.f29821Sudif, dVar.Sudnew, dVar.Sudtry, dVar.Sudbyte, dVar.Sudcase, dVar.f29819Sudchar, dVar.Sudelse, dVar.Sudgoto, dVar.Sudfor, dVar.Sudlong, dVar.Sudthis, dVar.Sudvoid, dVar.f29818Sudbreak, dVar.Sudint);
        arrayList.add(bVar.f45387Sudif);
        this.f24927Sudif = bVar.Sudfor;
        this.Sudfor = j10;
        this.Sudint = str;
        this.Sudnew = str2;
        this.Sudgoto = new WeakReference(xVar);
    }

    public final void Suddo(c cVar) {
        if (cVar == null || this.Sudlong.contains(cVar)) {
            return;
        }
        this.Sudlong.add(cVar);
        this.Sudelse.add(cVar.Sudif());
        PkgDownloadStatus pkgDownloadStatus = this.Sudcase;
        if (pkgDownloadStatus == PkgDownloadStatus.PKG_DOWNLOAD_DOWNLOADING || pkgDownloadStatus == PkgDownloadStatus.PKG_DOWNLOAD_CHECK_FILE) {
            cVar.Suddo();
            cVar.Suddo(this.Sudclass, this.Sudcatch, this.Sudcase);
            cVar.Suddo(this.Sudclass, this.Sudcatch);
        }
    }

    public final void Sudfor() {
        if (Sudnew()) {
            return;
        }
        LogUtils.file("SudDownloadTask", "download:" + this.Sudcase + "  mgId:" + this.f24927Sudif + "  url:" + this.Sudbyte.Sudint + "  parentPath:" + this.Sudint + "  fileName:" + this.Sudnew);
        String str = Sudshort;
        StringBuilder sb2 = new StringBuilder("download:");
        sb2.append(this.Sudcase);
        sb2.append("  mgId:");
        sb2.append(this.f24927Sudif);
        SudLogger.d(str, sb2.toString());
        this.Sudtry = 1;
        PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_STARTED;
        this.Sudcase = pkgDownloadStatus;
        this.Sudconst = System.currentTimeMillis();
        Suddo(pkgDownloadStatus);
        w wVar = this.Sudthis;
        if (wVar != null) {
            wVar.f24961Sudif.clear();
        }
        w wVar2 = new w(this);
        this.Sudthis = wVar2;
        this.f24926Suddo.Suddo(wVar2);
        y yVar = this.Sudvoid;
        if (yVar != null) {
            yVar.f24963Suddo.clear();
            this.Sudvoid.cancel();
            this.Sudvoid = null;
        }
        y yVar2 = new y(this);
        this.Sudvoid = yVar2;
        yVar2.start();
    }

    public final void Sudif() {
        LogUtils.file("SudDownloadTask", "cancelDownload mgId:" + this.f24927Sudif + "  status:" + this.Sudcase);
        SudLogger.d(Sudshort, "cancelDownload mgId:" + this.f24927Sudif + "  status:" + this.Sudcase);
        if (this.Sudcase == PkgDownloadStatus.PKG_DOWNLOAD_CHECK_FILE) {
            this.Sudtry = 2;
            this.f24926Suddo.Sudtry();
            Suddo(PkgDownloadStatus.PKG_DOWNLOAD_CANCELED);
            this.Sudlong.clear();
            return;
        }
        if (Sudnew()) {
            this.Sudtry = 2;
            this.f24926Suddo.Sudtry();
        }
        PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_CANCELED;
        this.Sudcase = pkgDownloadStatus;
        this.Sudconst = System.currentTimeMillis();
        Suddo(pkgDownloadStatus);
        Suddo();
    }

    public final boolean Sudint() {
        ArrayList arrayList = this.Sudelse;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Sudfor sudfor = (Sudfor) obj;
            if (sudfor == Sudfor.LoadMGPackageCore || sudfor == Sudfor.LoadMGPackageGamePackage) {
                return true;
            }
        }
        return false;
    }

    public final boolean Sudnew() {
        PkgDownloadStatus pkgDownloadStatus = this.Sudcase;
        return pkgDownloadStatus == PkgDownloadStatus.PKG_DOWNLOAD_STARTED || pkgDownloadStatus == PkgDownloadStatus.PKG_DOWNLOAD_DOWNLOADING || pkgDownloadStatus == PkgDownloadStatus.PKG_DOWNLOAD_CHECK_FILE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && this.Sudfor == ((d) obj).Sudfor;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.Sudfor));
    }

    public final void Suddo(int i10, String str) {
        LogUtils.file("SudDownloadTask", "onDownloadFailure mgId:" + this.f24927Sudif + " listenerSize:" + this.Sudlong.size());
        SudLogger.d(Sudshort, "onDownloadFailure mgId:" + this.f24927Sudif + " listenerSize:" + this.Sudlong.size());
        ArrayList arrayList = this.Sudlong;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((c) obj).Suddo(i10, str, this.f24924Sudbreak);
        }
        Suddo();
    }

    public final void Suddo(PkgDownloadStatus pkgDownloadStatus) {
        long j10 = this.Sudclass;
        long j11 = this.Sudcatch;
        ArrayList arrayList = this.Sudlong;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((c) arrayList.get(i10)).Suddo(j10, j11, pkgDownloadStatus);
        }
    }

    public final void Suddo() {
        y yVar = this.Sudvoid;
        if (yVar != null) {
            yVar.f24963Suddo.clear();
            this.Sudvoid.cancel();
            this.Sudvoid = null;
        }
        a aVar = (a) this.Sudgoto.get();
        if (aVar != null) {
            x xVar = (x) aVar;
            LogUtils.file("SudDownloadManager", "onTaskEnd:" + this.f24927Sudif);
            SudLogger.d(e.Sudint, "onTaskEnd:" + this.f24927Sudif);
            xVar.f24962Suddo.f24928Suddo.remove(this);
            xVar.f24962Suddo.Suddo();
        }
        this.f24925Sudchar = null;
        this.Sudlong.clear();
    }
}
