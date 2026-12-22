package i0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ String f25581Suddo;

    public b(String str) {
        this.f25581Suddo = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f25581Suddo);
        thread.setDaemon(false);
        return thread;
    }
}
