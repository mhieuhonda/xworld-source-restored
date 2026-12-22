package a;

import android.util.Log;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.ISudLogger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ISudLogger {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f80Suddo = 4;

    @Override // tech.sud.gip.core.ISudLogger
    public final void log(int i10, String str, String str2) {
        ThreadUtils.checkUIThread();
        if (2 != i10 || this.f80Suddo > 2) {
            if (3 != i10 || this.f80Suddo > 3) {
                if (4 == i10 && this.f80Suddo <= 4) {
                    Log.i(str, str2);
                    return;
                }
                if (5 == i10 && this.f80Suddo <= 5) {
                    Log.w(str, str2);
                    return;
                }
                if (6 == i10 && this.f80Suddo <= 6) {
                    Log.e(str, str2);
                } else {
                    if (7 != i10 || this.f80Suddo > 7) {
                        return;
                    }
                    Log.e(str, str2);
                }
            }
        }
    }

    @Override // tech.sud.gip.core.ISudLogger
    public final void setLogLevel(int i10) {
        this.f80Suddo = i10;
    }

    @Override // tech.sud.gip.core.ISudLogger
    public final void log(int i10, String str, String str2, Throwable th2) {
        if (2 != i10 || this.f80Suddo > 2) {
            if (3 != i10 || this.f80Suddo > 3) {
                if (4 == i10 && this.f80Suddo <= 4) {
                    Log.i(str, str2, th2);
                    return;
                }
                if (5 == i10 && this.f80Suddo <= 5) {
                    Log.w(str, str2, th2);
                    return;
                }
                if (6 == i10 && this.f80Suddo <= 6) {
                    Log.e(str, str2, th2);
                } else {
                    if (7 != i10 || this.f80Suddo > 7) {
                        return;
                    }
                    Log.e(str, str2, th2);
                }
            }
        }
    }
}
