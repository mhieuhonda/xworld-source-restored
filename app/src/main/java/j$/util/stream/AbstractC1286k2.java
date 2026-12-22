package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.DoubleConsumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: renamed from: j$.util.stream.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1286k2 implements InterfaceC1306o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1320r2 f29524a;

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

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }

    @Override // j$.util.stream.InterfaceC1306o2
    public final /* synthetic */ void n(Double d10) {
        AbstractC1354y1.D(this, d10);
    }

    public AbstractC1286k2(InterfaceC1320r2 interfaceC1320r2) {
        this.f29524a = (InterfaceC1320r2) Objects.requireNonNull(interfaceC1320r2);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        this.f29524a.c(j10);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void end() {
        this.f29524a.end();
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public boolean f() {
        return this.f29524a.f();
    }
}
