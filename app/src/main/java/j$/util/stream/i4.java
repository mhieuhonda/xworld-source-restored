package j$.util.stream;

import java.util.function.DoublePredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends AbstractC1286k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29512b;

    public i4(j4 j4Var, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29512b = true;
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29524a.c(-1L);
    }

    @Override // j$.util.stream.InterfaceC1306o2, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        if (this.f29512b) {
            DoublePredicate doublePredicate = null;
            doublePredicate.test(d10);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return !this.f29512b || this.f29524a.f();
    }
}
