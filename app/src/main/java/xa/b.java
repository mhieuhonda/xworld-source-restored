package xa;

import java.io.File;
import tech.sud.base.utils.Utils;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            e.Suddo(new File(Utils.getApp().getFilesDir(), "sud/mgp/clog"));
        } catch (Exception e10) {
            e10.printStackTrace();
            LogUtils.file("ReportCacheCLogTask", "ReportCacheCLogTask error:" + LogUtils.getErrorInfo(e10));
        }
    }
}
