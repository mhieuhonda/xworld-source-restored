package b0;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ Exception f16051Suddo;

    public m0(Exception exc) {
        this.f16051Suddo = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        throw new RuntimeException(this.f16051Suddo);
    }
}
