package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.stream.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1301n2 implements InterfaceC1320r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1320r2 f29543a;

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void accept(double d10) {
        AbstractC1354y1.C();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void accept(int i10) {
        AbstractC1354y1.J();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2, j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j10) {
        AbstractC1354y1.K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public AbstractC1301n2(InterfaceC1320r2 interfaceC1320r2) {
        this.f29543a = (InterfaceC1320r2) Objects.requireNonNull(interfaceC1320r2);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        this.f29543a.c(j10);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void end() {
        this.f29543a.end();
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public boolean f() {
        return this.f29543a.f();
    }
}
