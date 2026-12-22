package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f37647a;

    public synchronized void a() {
        while (!this.f37647a) {
            wait();
        }
    }

    public synchronized void b() {
        this.f37647a = false;
    }

    public synchronized void c() {
        boolean z10 = this.f37647a;
        this.f37647a = true;
        if (!z10) {
            notify();
        }
    }

    public synchronized void d(boolean z10) {
        try {
            if (z10) {
                c();
            } else {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
