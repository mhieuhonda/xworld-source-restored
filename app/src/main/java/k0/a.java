package k0;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public long f29816Suddo;

    public final synchronized void Suddo(long j10) {
        if (this.f29816Suddo == 0) {
            this.f29816Suddo = SystemClock.uptimeMillis();
        }
    }
}
