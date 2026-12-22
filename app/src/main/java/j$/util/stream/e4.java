package j$.util.stream;

import java.util.function.LongPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class e4 extends AbstractC1296m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29460b;

    public e4(f4 f4Var, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29460b = true;
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29536a.c(-1L);
    }

    @Override // j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        if (this.f29460b) {
            LongPredicate longPredicate = null;
            longPredicate.test(j10);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return !this.f29460b || this.f29536a.f();
    }
}
