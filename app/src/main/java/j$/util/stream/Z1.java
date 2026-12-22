package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z1 extends U1 implements T1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29406b;

    public /* synthetic */ void accept(double d10) {
        AbstractC1354y1.C();
        throw null;
    }

    public /* synthetic */ void accept(int i10) {
        AbstractC1354y1.J();
        throw null;
    }

    public /* synthetic */ void accept(long j10) {
        AbstractC1354y1.K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ boolean f() {
        return false;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29406b = 0L;
    }
}
