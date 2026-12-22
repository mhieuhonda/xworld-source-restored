package b0;

import android.os.Handler;
import android.os.Message;
import android.os.Process;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends Thread {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final ReferenceQueue f16056Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Handler f16057Sudif;

    public p0(ReferenceQueue referenceQueue, Handler handler) {
        this.f16056Suddo = referenceQueue;
        this.f16057Sudif = handler;
        setDaemon(true);
        setName("SudPicasso-refQueue");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                l lVar = (l) this.f16056Suddo.remove(1000L);
                Message messageObtainMessage = this.f16057Sudif.obtainMessage();
                if (lVar != null) {
                    messageObtainMessage.what = 3;
                    messageObtainMessage.obj = lVar.f16049Suddo;
                    this.f16057Sudif.sendMessage(messageObtainMessage);
                } else {
                    messageObtainMessage.recycle();
                }
            } catch (InterruptedException unused) {
                return;
            } catch (Exception e10) {
                this.f16057Sudif.post(new m0(e10));
                return;
            }
        }
    }
}
