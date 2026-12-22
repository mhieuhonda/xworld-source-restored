package b0;

import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ Message f16073Suddo;

    public z(Message message) {
        this.f16073Suddo = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        throw new AssertionError("Unhandled stats message." + this.f16073Suddo.what);
    }
}
