package n;

import d1.f;
import d1.h;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static f f33311Suddo;

    public static void Suddo(String str, String str2) {
        if (f33311Suddo == null) {
            return;
        }
        LogUtils.file(6, str, str2);
        if (h.Sudthis) {
            SudLogger.e(str, str2);
        } else {
            SudLogger.e(str, str2);
        }
    }
}
