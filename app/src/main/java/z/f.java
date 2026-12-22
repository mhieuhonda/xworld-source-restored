package z;

import g0.o;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import tech.sud.base.utils.Utils;
import tech.sud.gip.core.PkgDownloadStatus;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final j f48047Suddo;
    public String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public String f48048Sudif;
    public String Sudint;
    public g0.m Sudnew;

    public f(String str, j jVar) {
        this.f48047Suddo = jVar;
    }

    public final void Suddo() {
        File file = new File(Utils.getApp().getFilesDir(), "sud/mgp/ai/modelcache");
        String absolutePath = file.getAbsolutePath();
        if (!file.exists()) {
            t.a.Suddo(absolutePath);
        }
        try {
            g0.m mVar = new g0.m(this.f48048Sudif, absolutePath, new File(absolutePath, t.j.Suddo(this.f48048Sudif)).getName());
            this.Sudnew = mVar;
            h hVar = new h(this);
            if (!mVar.Sudnew.contains(hVar)) {
                mVar.Sudnew.add(hVar);
                PkgDownloadStatus pkgDownloadStatus = PkgDownloadStatus.PKG_DOWNLOAD_WAITING;
            }
            g0.m mVar2 = this.Sudnew;
            PkgDownloadStatus pkgDownloadStatus2 = mVar2.Sudint;
            PkgDownloadStatus pkgDownloadStatus3 = PkgDownloadStatus.PKG_DOWNLOAD_STARTED;
            if (pkgDownloadStatus2 == pkgDownloadStatus3 || pkgDownloadStatus2 == PkgDownloadStatus.PKG_DOWNLOAD_DOWNLOADING || pkgDownloadStatus2 == PkgDownloadStatus.PKG_DOWNLOAD_CHECK_FILE) {
                return;
            }
            LogUtils.file("DownloadFileTask", "download:" + mVar2.Sudint + "  url:" + mVar2.Sudlong + "  parentPath:" + mVar2.f24945Sudif + "  fileName:" + mVar2.Sudfor);
            mVar2.Suddo(pkgDownloadStatus3);
            g0.h hVar2 = mVar2.Sudtry;
            if (hVar2 != null) {
                hVar2.f24933Sudif.clear();
            }
            g0.h hVar3 = new g0.h(mVar2);
            mVar2.Sudtry = hVar3;
            mVar2.f24944Suddo.Suddo(hVar3);
            o oVar = mVar2.Sudbyte;
            if (oVar != null) {
                oVar.f24948Suddo.clear();
                mVar2.Sudbyte.cancel();
                mVar2.Sudbyte = null;
            }
            o oVar2 = new o(mVar2);
            mVar2.Sudbyte = oVar2;
            oVar2.start();
        } catch (Exception e10) {
            LogUtils.file("AiLoadModelTask", "create download task error:" + LogUtils.getErrorInfo(e10));
            this.f48047Suddo.onFailure(-1, "create download task error:" + e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0045: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:17:0x0045 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.BufferedInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    public final void Suddo(String str) {
        Closeable closeable;
        Exception e10;
        ?? r82;
        ByteArrayOutputStream byteArrayOutputStream;
        if ("XOR".equals(this.Sudfor)) {
            File file = new File(str);
            String str2 = t.f.f45807Suddo;
            ?? Exists = file.exists();
            byte[] byteArray = null;
            byteArray = null;
            closeable = null;
            Closeable closeable2 = null;
            try {
                if (Exists != 0) {
                    try {
                        Exists = new BufferedInputStream(new FileInputStream(file), 524288);
                    } catch (Exception e11) {
                        e10 = e11;
                        r82 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        Exists = 0;
                    }
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[524288];
                            while (true) {
                                int i10 = Exists.read(bArr, 0, 524288);
                                if (i10 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i10);
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            h0.a.Suddo(Exists);
                            h0.a.Suddo(byteArrayOutputStream);
                        } catch (Exception e12) {
                            e10 = e12;
                            r82 = Exists;
                            LogUtils.file("FileUtils", LogUtils.getErrorInfo(e10));
                            h0.a.Suddo(r82);
                            h0.a.Suddo(byteArrayOutputStream);
                        }
                    } catch (Exception e13) {
                        e10 = e13;
                        byteArrayOutputStream = null;
                        r82 = Exists;
                    } catch (Throwable th3) {
                        th = th3;
                        h0.a.Suddo(Exists);
                        h0.a.Suddo(closeable2);
                        throw th;
                    }
                }
                if (byteArray != null && byteArray.length != 0) {
                    byte[] bArr2 = new byte[byteArray.length];
                    byte[] bytes = this.Sudint.getBytes(StandardCharsets.UTF_8);
                    int length = 0;
                    for (int i11 = 0; i11 < byteArray.length; i11++) {
                        bArr2[i11] = (byte) (byteArray[i11] ^ bytes[length]);
                        length = (length + 1) % bytes.length;
                    }
                    this.f48047Suddo.onCompleted(bArr2);
                    return;
                }
                this.f48047Suddo.onFailure(-1, "the file is empty");
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
            }
        } else {
            this.f48047Suddo.onFailure(-1, "Unsupported algorithm:" + this.Sudfor);
        }
    }
}
