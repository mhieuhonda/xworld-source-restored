package b0;

import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ Message f16065Suddo;

    public u(Message message) {
        this.f16065Suddo = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        throw new AssertionError("Unknown handler message received: " + this.f16065Suddo.what);
    }
}
