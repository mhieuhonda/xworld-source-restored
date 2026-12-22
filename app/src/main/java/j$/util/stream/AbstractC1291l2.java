package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.IntConsumer$CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: j$.util.stream.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1291l2 implements InterfaceC1311p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1320r2 f29528a;

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void accept(double d10) {
        AbstractC1354y1.C();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2, j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j10) {
        AbstractC1354y1.K();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.InterfaceC1311p2
    public final /* synthetic */ void d(Integer num) {
        AbstractC1354y1.F(this, num);
    }

    public AbstractC1291l2(InterfaceC1320r2 interfaceC1320r2) {
        this.f29528a = (InterfaceC1320r2) Objects.requireNonNull(interfaceC1320r2);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        this.f29528a.c(j10);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void end() {
        this.f29528a.end();
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public boolean f() {
        return this.f29528a.f();
    }
}
