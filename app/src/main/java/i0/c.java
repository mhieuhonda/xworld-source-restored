package i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final String f25582Suddo;

    public c(String str) {
        this.f25582Suddo = str;
    }

    public abstract void Suddo();

    public abstract void Sudif();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f25582Suddo);
        try {
            Suddo();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } finally {
            Thread.currentThread().setName(name);
            Sudif();
        }
    }
}
