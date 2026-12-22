package i;

import java.util.Locale;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a implements tech.sud.runtime.a.b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final n.a f25550Suddo;

    public a(n.a aVar) {
        this.f25550Suddo = aVar;
    }

    @Override // tech.sud.runtime.a.b
    public final void a(int i10, int i11, String str, String str2, String str3) {
        ((d1.f) this.f25550Suddo).getClass();
        Locale locale = Locale.US;
        String str4 = i10 + ":" + str2 + ":" + str3;
        LogUtils.file(i11, str, str4);
        if (!d1.h.Sudthis) {
            if (i11 == 6) {
                SudLogger.e(str, str4);
            }
        } else {
            if (i11 == 4) {
                SudLogger.i(str, str4);
                return;
            }
            if (i11 == 5) {
                SudLogger.w(str, str4);
            } else if (i11 != 6) {
                SudLogger.w(str, str4);
            } else {
                SudLogger.e(str, str4);
            }
        }
    }

    @Override // tech.sud.runtime.a.b
    public final void a(int i10, String str, String str2) {
        ((d1.f) this.f25550Suddo).getClass();
        LogUtils.file(i10, str, str2);
        if (!d1.h.Sudthis) {
            if (i10 == 6) {
                SudLogger.e(str, str2);
            }
        } else {
            if (i10 == 4) {
                SudLogger.i(str, str2);
                return;
            }
            if (i10 == 5) {
                SudLogger.w(str, str2);
            } else if (i10 != 6) {
                SudLogger.w(str, str2);
            } else {
                SudLogger.e(str, str2);
            }
        }
    }

    @Override // tech.sud.runtime.a.b
    public final void a(int i10, String str, String str2, Throwable th2) {
        ((d1.f) this.f25550Suddo).getClass();
        Locale locale = Locale.US;
        String str3 = str2 + ":" + LogUtils.getErrorInfo(th2);
        LogUtils.file(i10, str, str3);
        if (!d1.h.Sudthis) {
            if (i10 == 6) {
                SudLogger.e(str, str3);
            }
        } else {
            if (i10 == 4) {
                SudLogger.i(str, str3);
                return;
            }
            if (i10 == 5) {
                SudLogger.w(str, str3);
            } else if (i10 != 6) {
                SudLogger.w(str, str3);
            } else {
                SudLogger.e(str, str3);
            }
        }
    }
}
