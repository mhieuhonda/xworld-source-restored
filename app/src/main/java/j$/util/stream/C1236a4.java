package j$.util.stream;

import java.util.function.IntPredicate;

/* JADX INFO: renamed from: j$.util.stream.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1236a4 extends AbstractC1291l2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29428b;

    public C1236a4(C1242b4 c1242b4, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29428b = true;
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29528a.c(-1L);
    }

    @Override // j$.util.stream.InterfaceC1311p2, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        if (this.f29428b) {
            IntPredicate intPredicate = null;
            intPredicate.test(i10);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return !this.f29428b || this.f29528a.f();
    }
}
