package g0;

import Sudabstract.Sudfor;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import tech.sud.gip.core.PkgDownloadStatus;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final String Sudint = "SudGIP ".concat(e.class.getSimpleName());

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final ArrayList f24928Suddo = new ArrayList();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final t.i f24929Sudif = new t.i();
    public final x Sudfor = new x(this);

    public e() {
        k0.f.Suddo().f29827Suddo.f46606Suddo = Math.max(1, 3);
    }

    public final long Suddo(s.b bVar, String str, String str2, c cVar, u0.c cVar2) {
        d dVar;
        String str3;
        d dVar2;
        boolean z10;
        LogUtils.file("SudDownloadManager", "downloadPackage:" + bVar.Sudfor);
        SudLogger.d(Sudint, "downloadPackage:" + bVar.Sudfor);
        ArrayList arrayList = this.f24928Suddo;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            dVar = null;
            if (i11 >= size) {
                str3 = str;
                dVar2 = null;
                break;
            }
            Object obj = arrayList.get(i11);
            i11++;
            dVar2 = (d) obj;
            long j10 = bVar.Sudfor;
            String str4 = bVar.Sudint;
            if (dVar2 != null && dVar2.f24927Sudif == j10 && Objects.equals(dVar2.f24926Suddo.Sudfor, str4)) {
                str3 = str;
                if (Objects.equals(dVar2.Sudint, str3)) {
                    if (Objects.equals(dVar2.Sudnew, str2)) {
                        break;
                    }
                }
            }
        }
        if (dVar2 == null) {
            try {
                t.i iVar = this.f24929Sudif;
                long j11 = iVar.f45809Suddo + 1;
                iVar.f45809Suddo = j11;
                d dVar3 = new d(bVar, j11, str3, str2, this.Sudfor);
                dVar3.Suddo(cVar);
                dVar3.f24925Sudchar = cVar2;
                PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
                dVar3.Sudcase = pkgDownloadStatus;
                dVar3.Sudconst = System.currentTimeMillis();
                dVar3.Suddo(pkgDownloadStatus);
                this.f24928Suddo.add(dVar3);
                dVar2 = dVar3;
            } catch (Exception e10) {
                LogUtils.file("SudDownloadManager", "create download task error:" + LogUtils.getErrorInfo(e10));
                cVar.Suddo(-1, "create download task error:" + e10, (vo.e) null);
                dVar2 = null;
            }
            if (dVar2 == null) {
                return 0L;
            }
            z10 = true;
        } else {
            dVar2.Suddo(cVar);
            z10 = false;
        }
        PkgDownloadStatus pkgDownloadStatus2 = dVar2.Sudcase;
        if (pkgDownloadStatus2 == PkgDownloadStatus.PKG_DOWNLOAD_PAUSE || pkgDownloadStatus2 == PkgDownloadStatus.PKG_DOWNLOAD_COMPLETED || pkgDownloadStatus2 == PkgDownloadStatus.PKG_DOWNLOAD_CANCELED) {
            PkgDownloadStatus pkgDownloadStatus3 = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
            dVar2.Sudcase = pkgDownloadStatus3;
            dVar2.Sudconst = System.currentTimeMillis();
            dVar2.Suddo(pkgDownloadStatus3);
        }
        Sudfor sudfor = bVar.f45387Sudif;
        if ((sudfor == Sudfor.LoadMGPackageCore || sudfor == Sudfor.LoadMGPackageGamePackage) && this.f24928Suddo.remove(dVar2)) {
            this.f24928Suddo.add(0, dVar2);
        }
        Suddo();
        if (z10 && dVar2.Sudint()) {
            ArrayList arrayList2 = dVar2.Sudelse;
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                Sudfor sudfor2 = (Sudfor) obj2;
                if (sudfor2 == Sudfor.LoadMGPackageGamePackage || sudfor2 == Sudfor.PreloadPackageGamePackage) {
                    long j12 = dVar2.f24927Sudif;
                    ArrayList arrayList3 = this.f24928Suddo;
                    int size3 = arrayList3.size();
                    int i13 = 0;
                    loop2: while (i13 < size3) {
                        Object obj3 = arrayList3.get(i13);
                        i13++;
                        d dVar4 = (d) obj3;
                        if (dVar4.f24927Sudif == j12 && !dVar4.Sudint()) {
                            ArrayList arrayList4 = dVar4.Sudelse;
                            int size4 = arrayList4.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj4 = arrayList4.get(i14);
                                i14++;
                                Sudfor sudfor3 = (Sudfor) obj4;
                                if (sudfor3 == Sudfor.LoadMGPackageGamePackage || sudfor3 == Sudfor.PreloadPackageGamePackage) {
                                    dVar = dVar4;
                                    break loop2;
                                }
                            }
                        }
                    }
                    if (dVar != null) {
                        LogUtils.file("SudDownloadManager", "replaceTask:" + dVar2.Sudfor);
                        if (dVar2 != dVar) {
                            ArrayList arrayList5 = dVar.Sudlong;
                            int size5 = arrayList5.size();
                            while (i10 < size5) {
                                Object obj5 = arrayList5.get(i10);
                                i10++;
                                dVar2.Suddo((c) obj5);
                            }
                            dVar.Sudlong.clear();
                        }
                        dVar.Sudif();
                    }
                }
            }
        }
        return dVar2.Sudfor;
    }

    public final void Sudif(long j10) {
        d dVar;
        ArrayList arrayList = this.f24928Suddo;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            dVar = (d) obj;
            if (dVar.Sudfor == j10) {
                break;
            }
        }
        if (dVar != null) {
            Iterator it = dVar.Sudlong.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                Sudfor sudforSudif = cVar.Sudif();
                if (sudforSudif == Sudfor.LoadMGPackageCore || sudforSudif == Sudfor.LoadMGPackageGamePackage) {
                    cVar.Suddo(dVar.Sudclass, dVar.Sudcatch, PkgDownloadStatus.PKG_DOWNLOAD_CANCELED);
                    it.remove();
                }
            }
            Iterator it2 = dVar.Sudelse.iterator();
            while (it2.hasNext()) {
                Sudfor sudfor = (Sudfor) it2.next();
                if (sudfor == Sudfor.LoadMGPackageCore || sudfor == Sudfor.LoadMGPackageGamePackage) {
                    it2.remove();
                }
            }
            if (dVar.Sudlong.size() == 0) {
                dVar.Sudif();
            }
            Suddo();
        }
    }

    public static boolean Suddo(s.c cVar) {
        String str;
        File[] fileArrListFiles;
        String str2 = cVar.f45389Sudif;
        if (str2 != null && !str2.isEmpty() && (str = cVar.Sudfor) != null && str.equals(cVar.f45389Sudif)) {
            Sudfor sudfor = cVar.f45388Suddo;
            if (sudfor != Sudfor.LoadMGPackageGamePackage && sudfor != Sudfor.PreloadPackageGamePackage) {
                if (sudfor == Sudfor.LoadMGPackageCore || sudfor == Sudfor.PreloadPackageCore) {
                    int i10 = cVar.Sudbyte;
                    if (i10 == 1) {
                        boolean zSuddo = t.f.Suddo(cVar.Sudtry, cVar.Sudint, cVar.Sudnew);
                        boolean zSuddo2 = t.f.Suddo(0L, cVar.Sudint, null);
                        LogUtils.file("SudDownloadManager", "isCoreInstalled isOK1=" + zSuddo + "  isOk2=" + zSuddo2);
                        SudLogger.d(Sudint, "isCoreInstalled isOK1=" + zSuddo + "  isOk2=" + zSuddo2);
                        if (zSuddo && zSuddo2) {
                            File file = new File(cVar.Sudint);
                            a0.a aVarSuddo = a0.a.Suddo("TechSudMGPGlobal.sp");
                            if (!aVarSuddo.f82Suddo.getBoolean("key_fix_android14_read_only_cocos", false)) {
                                aVarSuddo.Sudif("key_fix_android14_read_only_cocos");
                                co.b.Suddo(file);
                            }
                            return true;
                        }
                    } else if (i10 == 5) {
                        File file2 = new File(cVar.Sudint);
                        if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length > 0 && fileArrListFiles[0].isFile() && fileArrListFiles[0].length() > 0) {
                            a0.a aVarSuddo2 = a0.a.Suddo("TechSudMGPGlobal.sp");
                            if (!aVarSuddo2.f82Suddo.getBoolean("key_fix_android14_read_only_unity", false)) {
                                aVarSuddo2.Sudif("key_fix_android14_read_only_unity");
                                co.b.Suddo(file2);
                            }
                            return true;
                        }
                    }
                }
            } else {
                boolean zSuddo3 = t.f.Suddo(cVar.Sudtry, cVar.Sudint, cVar.Sudnew);
                LogUtils.file("SudDownloadManager", "isPackageInstalled isOk=" + zSuddo3);
                SudLogger.d(Sudint, "isPackageInstalled isOk=" + zSuddo3);
                return zSuddo3;
            }
        }
        LogUtils.file("SudDownloadManager", "isPackageInstalled not exists:" + cVar.Sudint);
        SudLogger.d(Sudint, "isPackageInstalled not exists:" + cVar.Sudint);
        return false;
    }

    public final void Suddo() {
        d dVar;
        d dVar2;
        ArrayList arrayList = this.f24928Suddo;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((d) obj).Sudint()) {
                ArrayList arrayList2 = this.f24928Suddo;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    d dVar3 = (d) obj2;
                    if (!dVar3.Sudint()) {
                        if (dVar3.Sudnew()) {
                            LogUtils.file("SudDownloadTask", "hangUp:" + dVar3.Sudcase + "  :mgId:" + dVar3.f24927Sudif);
                            SudLogger.d(d.Sudshort, "hangUp:" + dVar3.Sudcase + "  :mgId:" + dVar3.f24927Sudif);
                            y yVar = dVar3.Sudvoid;
                            if (yVar != null) {
                                yVar.f24963Suddo.clear();
                                dVar3.Sudvoid.cancel();
                                dVar3.Sudvoid = null;
                            }
                            if (dVar3.Sudnew()) {
                                dVar3.Sudtry = 4;
                                dVar3.f24926Suddo.Sudtry();
                            } else {
                                PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
                                dVar3.Sudcase = pkgDownloadStatus;
                                dVar3.Sudconst = System.currentTimeMillis();
                                dVar3.Suddo(pkgDownloadStatus);
                            }
                        } else {
                            PkgDownloadStatus pkgDownloadStatus2 = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
                            dVar3.Sudcase = pkgDownloadStatus2;
                            dVar3.Sudconst = System.currentTimeMillis();
                            dVar3.Suddo(pkgDownloadStatus2);
                        }
                    }
                }
                while (true) {
                    ArrayList arrayList3 = this.f24928Suddo;
                    int size3 = arrayList3.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < size3) {
                        Object obj3 = arrayList3.get(i12);
                        i12++;
                        if (((d) obj3).Sudnew()) {
                            i13++;
                        }
                    }
                    if (i13 >= 3) {
                        return;
                    }
                    ArrayList arrayList4 = this.f24928Suddo;
                    int size4 = arrayList4.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size4) {
                            dVar2 = null;
                            break;
                        }
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        dVar2 = (d) obj4;
                        if (dVar2.Sudcase == PkgDownloadStatus.PKG_DOWNLOAD_WAITING && dVar2.Sudint()) {
                            break;
                        }
                    }
                    if (dVar2 == null) {
                        return;
                    } else {
                        dVar2.Sudfor();
                    }
                }
            }
        }
        while (true) {
            ArrayList arrayList5 = this.f24928Suddo;
            int size5 = arrayList5.size();
            int i15 = 0;
            int i16 = 0;
            while (i15 < size5) {
                Object obj5 = arrayList5.get(i15);
                i15++;
                if (((d) obj5).Sudnew()) {
                    i16++;
                }
            }
            if (i16 >= 3) {
                return;
            }
            ArrayList arrayList6 = this.f24928Suddo;
            int size6 = arrayList6.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size6) {
                    dVar = null;
                    break;
                }
                Object obj6 = arrayList6.get(i17);
                i17++;
                dVar = (d) obj6;
                if (dVar.Sudcase == PkgDownloadStatus.PKG_DOWNLOAD_WAITING) {
                    break;
                }
            }
            if (dVar == null) {
                return;
            } else {
                dVar.Sudfor();
            }
        }
    }

    public final d Suddo(long j10) {
        ArrayList arrayList = this.f24928Suddo;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d dVar = (d) obj;
            if (dVar.f24927Sudif == j10) {
                return dVar;
            }
        }
        return null;
    }
}
