package xa;

import android.text.TextUtils;
import java.io.File;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final g1.e f47720Suddo;
    public File Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public File f47721Sudif;

    public f(g1.e eVar) {
        this.f47720Suddo = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa.f.Suddo():void");
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        try {
            g1.e eVar = this.f47720Suddo;
            if (TextUtils.isEmpty(eVar.f24972Suddo) || TextUtils.isEmpty(eVar.Sudfor)) {
                return;
            }
            Suddo();
        } catch (Exception e10) {
            e10.printStackTrace();
            LogUtils.file("ReportSdkLogTask", "ReportConsoleLogTask error:" + LogUtils.getErrorInfo(e10));
        }
    }
}
