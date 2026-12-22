package j$.util.stream;

/* JADX INFO: loaded from: classes2.dex */
public final class M3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29319c;

    public /* synthetic */ M3(int i10, Object obj, Object obj2) {
        this.f29317a = i10;
        this.f29318b = obj;
        this.f29319c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29317a) {
            case 0:
                try {
                    ((Runnable) this.f29318b).run();
                    ((Runnable) this.f29319c).run();
                    return;
                } catch (Throwable th2) {
                    try {
                        ((Runnable) this.f29319c).run();
                        break;
                    } catch (Throwable th3) {
                        try {
                            th2.addSuppressed(th3);
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    throw th2;
                }
            default:
                try {
                    ((BaseStream) this.f29318b).close();
                    ((BaseStream) this.f29319c).close();
                    return;
                } catch (Throwable th4) {
                    try {
                        ((BaseStream) this.f29319c).close();
                        break;
                    } catch (Throwable th5) {
                        try {
                            th4.addSuppressed(th5);
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th4;
                }
        }
    }
}
