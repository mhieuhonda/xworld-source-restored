package j$.util.stream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H0 implements F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f29268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F0 f29269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29270c;

    @Override // j$.util.stream.F0
    public final int o() {
        return 2;
    }

    public H0(F0 f02, F0 f03) {
        this.f29268a = f02;
        this.f29269b = f03;
        this.f29270c = f03.count() + f02.count();
    }

    @Override // j$.util.stream.F0
    public final F0 a(int i10) {
        if (i10 == 0) {
            return this.f29268a;
        }
        if (i10 == 1) {
            return this.f29269b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.F0
    public final long count() {
        return this.f29270c;
    }

    @Override // j$.util.stream.F0
    public /* bridge */ /* synthetic */ E0 a(int i10) {
        return (E0) a(i10);
    }
}
