package b0;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends Thread {
    public n0(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        super.run();
    }
}
